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

import static org.mockito.Mockito.*;

class RedisFilterBoltBlackBoxTest {

    @Test
    @DisplayName("RFB-BB-01 - Rank zero is a valid match")
    void rankZeroIsPresent() {

        // ARRANGE

        Tuple input = mock(Tuple.class);
        RedisFilterMapper mapper = mock(RedisFilterMapper.class);
        JedisCommandsContainer redis = mock(JedisCommandsContainer.class);
        OutputCollector collector = mock(OutputCollector.class);
        JedisPoolConfig config = mock(JedisPoolConfig.class);

        List<Object> values = List.of("ordine-12", 3);

        when(input.getValues()).thenReturn(values);

        when(mapper.getDataTypeDescription())
            .thenReturn(new RedisDataTypeDescription(
                RedisDataType.SORTED_SET,
                "ordini-monitorati"
            ));

        when(mapper.getKeyFromTuple(input))
            .thenReturn("ordine-12");

        // Boundary: the smallest valid rank.
        when(redis.zrank("ordini-monitorati", "ordine-12"))
            .thenReturn(0L);

        RedisFilterBolt bolt =
            spy(new RedisFilterBolt(config, mapper));

        doReturn(redis).when(bolt).getInstance();

        bolt.collector = collector;

        // ACT

        bolt.process(input);

        // ASSERT

        verify(collector).emit(input, values);
        verify(collector).ack(input);

        verifyNoMoreInteractions(collector);
    }

    @Test
    @DisplayName("RFB-BB-02 - Missing member is discarded")
    void missingMemberIsDiscarded() {

        // ARRANGE

        Tuple input = mock(Tuple.class);
        RedisFilterMapper mapper = mock(RedisFilterMapper.class);
        JedisCommandsContainer redis = mock(JedisCommandsContainer.class);
        OutputCollector collector = mock(OutputCollector.class);
        JedisPoolConfig config = mock(JedisPoolConfig.class);

        List<Object> values = List.of("ordine-12", 3);

        when(input.getValues()).thenReturn(values);

        when(mapper.getDataTypeDescription())
            .thenReturn(new RedisDataTypeDescription(
                RedisDataType.SORTED_SET,
                "ordini-monitorati"
            ));

        when(mapper.getKeyFromTuple(input))
            .thenReturn("ordine-12");

        // Missing member partition.
        when(redis.zrank("ordini-monitorati", "ordine-12"))
            .thenReturn(null);

        RedisFilterBolt bolt =
            spy(new RedisFilterBolt(config, mapper));

        doReturn(redis).when(bolt).getInstance();

        bolt.collector = collector;

        // ACT

        bolt.process(input);

        // ASSERT

        verify(redis).zrank("ordini-monitorati", "ordine-12");

        verify(collector).ack(input);

        verifyNoMoreInteractions(collector);
    }

}
