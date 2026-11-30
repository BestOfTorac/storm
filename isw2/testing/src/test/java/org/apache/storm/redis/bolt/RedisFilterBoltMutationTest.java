package org.apache.storm.redis.bolt;

import java.util.List;

import org.apache.storm.redis.common.config.JedisPoolConfig;
import org.apache.storm.redis.common.container.JedisCommandsContainer;
import org.apache.storm.redis.common.mapper.RedisDataTypeDescription;
import org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType;
import org.apache.storm.redis.common.mapper.RedisFilterMapper;
import org.apache.storm.task.OutputCollector;
import org.apache.storm.topology.OutputFieldsDeclarer;
import org.apache.storm.tuple.Fields;
import org.apache.storm.tuple.Tuple;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class RedisFilterBoltMutationTest {

    @Test
    @DisplayName("RFB-MT-01 - Nonempty HyperLogLog must forward tuple")
    void nonemptyHyperLogLogMustForwardTuple() {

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

        when(redis.exists("visite-utente-12"))
            .thenReturn(true);

        when(redis.pfcount("visite-utente-12"))
            .thenReturn(1L);

        RedisFilterBolt bolt =
            spy(new RedisFilterBolt(poolConfig(), mapper));

        doReturn(redis).when(bolt).getInstance();
        bolt.collector = collector;

        // ACT
        bolt.process(input);

        // ASSERT
        verify(collector).emit(
            input, List.of("visite-utente-12", 3)
        );

        verify(collector).ack(input);
        verifyNoMoreInteractions(collector);
    }

    @Test
    @DisplayName("RFB-MT-02 - Output schema must be declared")
    void outputSchemaMustBeDeclared() {

        // ARRANGE
        RedisFilterMapper mapper = mock(RedisFilterMapper.class);

        OutputFieldsDeclarer declarer =
            mock(OutputFieldsDeclarer.class);

        when(mapper.getDataTypeDescription())
            .thenReturn(new RedisDataTypeDescription(
                RedisDataType.STRING,
                null
            ));

        doAnswer(invocation -> {

            OutputFieldsDeclarer target =
                invocation.getArgument(0);

            target.declare(new Fields("orderId", "quantity"));

            return null;

        }).when(mapper).declareOutputFields(
            any(OutputFieldsDeclarer.class)
        );

        RedisFilterBolt bolt =
            new RedisFilterBolt(poolConfig(), mapper);

        // ACT
        bolt.declareOutputFields(declarer);

        // ASSERT
        ArgumentCaptor<Fields> schema =
            ArgumentCaptor.forClass(Fields.class);

        verify(declarer).declare(schema.capture());

        assertEquals(
            List.of("orderId", "quantity"),
            schema.getValue().toList()
        );

        verifyNoMoreInteractions(declarer);
    }

    private JedisPoolConfig poolConfig() {

        return new JedisPoolConfig.Builder()
            .setHost("127.0.0.1")
            .setPort(6379)
            .build();
    }
}
