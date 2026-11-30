package org.apache.storm.redis.bolt;

import java.util.List;

import org.apache.storm.redis.common.config.JedisPoolConfig;
import org.apache.storm.redis.common.container.JedisCommandsContainer;
import org.apache.storm.redis.common.mapper.RedisDataTypeDescription;
import org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType;
import org.apache.storm.redis.common.mapper.RedisFilterMapper;
import org.apache.storm.task.OutputCollector;
import org.apache.storm.tuple.Tuple;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import redis.clients.jedis.exceptions.JedisDataException;

import static org.mockito.Mockito.*;

class RedisFilterBoltControlFlowTest {

    @Test
    @DisplayName("RFB-CF-01 - HASH wrong type must fail the tuple")
    void hashWrongTypeMustFailTuple() {

        // ARRANGE
        Tuple input = mock(Tuple.class);
        OutputCollector collector = mock(OutputCollector.class);
        RedisFilterMapper mapper = mock(RedisFilterMapper.class);
        JedisCommandsContainer redis =
            mock(JedisCommandsContainer.class);

        when(mapper.getDataTypeDescription())
            .thenReturn(new RedisDataTypeDescription(
                RedisDataType.HASH,
                "ordini-monitorati"
            ));

        when(mapper.getKeyFromTuple(input))
            .thenReturn("ordine-12");

        when(input.getValues())
            .thenReturn(List.of("ordine-12", 3));

        JedisDataException error = new JedisDataException(
            "WRONGTYPE Operation against a key holding the wrong kind of value"
        );

        when(redis.hexists("ordini-monitorati", "ordine-12"))
            .thenThrow(error);

        RedisFilterBolt bolt =
            prepareBolt(mapper, redis, collector);

        // ACT
        bolt.process(input);

        // ASSERT
        verify(redis).hexists("ordini-monitorati", "ordine-12");

        verify(collector).reportError(error);
        verify(collector).fail(input);
        verifyNoMoreInteractions(collector);
    }

    @Test
    @DisplayName("RFB-CF-02 - Existing empty HyperLogLog must be discarded")
    void existingEmptyHyperLogLogMustBeDiscarded() {

        // ARRANGE
        Tuple input = mock(Tuple.class);
        OutputCollector collector = mock(OutputCollector.class);
        RedisFilterMapper mapper = mock(RedisFilterMapper.class);
        JedisCommandsContainer redis =
            mock(JedisCommandsContainer.class);

        when(mapper.getDataTypeDescription())
            .thenReturn(new RedisDataTypeDescription(
                RedisDataType.HYPER_LOG_LOG,
                null
            ));

        when(mapper.getKeyFromTuple(input))
            .thenReturn("visite-utente-12");

        when(input.getValues())
            .thenReturn(List.of("visite-utente-12", 3));

        // Existing structure with no observed elements.
        when(redis.exists("visite-utente-12"))
            .thenReturn(true);

        when(redis.pfcount("visite-utente-12"))
            .thenReturn(0L);

        RedisFilterBolt bolt =
            prepareBolt(mapper, redis, collector);

        // ACT
        bolt.process(input);

        // ASSERT
        verify(redis).pfcount("visite-utente-12");

        verify(collector).ack(input);
        verifyNoMoreInteractions(collector);
    }

    private RedisFilterBolt prepareBolt(
            RedisFilterMapper mapper,
            JedisCommandsContainer redis,
            OutputCollector collector) {

        JedisPoolConfig config =
            new JedisPoolConfig.Builder()
                .setHost("127.0.0.1")
                .setPort(6379)
                .build();

        RedisFilterBolt bolt =
            spy(new RedisFilterBolt(config, mapper));

        doReturn(redis).when(bolt).getInstance();
        bolt.collector = collector;

        return bolt;
    }
}
