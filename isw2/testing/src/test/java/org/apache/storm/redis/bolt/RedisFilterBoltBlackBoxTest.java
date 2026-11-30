package org.apache.storm.redis.bolt;

import java.util.List;
import java.util.Collections;
import redis.clients.jedis.GeoCoordinate;

import org.apache.storm.redis.common.config.JedisPoolConfig;
import org.apache.storm.redis.common.container.JedisCommandsContainer;
import org.apache.storm.redis.common.mapper.RedisDataTypeDescription;
import org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType;
import org.apache.storm.redis.common.mapper.RedisFilterMapper;
import org.apache.storm.task.OutputCollector;
import org.apache.storm.tuple.Tuple;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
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


    @Test
    @DisplayName("RFB-BB-03 - Missing geospatial member")
    void nullGeoCoordinateIsDiscarded() {

        // ARRANGE

        Tuple input = mock(Tuple.class);
        JedisCommandsContainer redis = mock(JedisCommandsContainer.class);
        OutputCollector collector = mock(OutputCollector.class);

        RedisFilterBolt bolt = prepareGeoBolt(input, redis, collector);

        // A non-empty list that represents member absence.
        when(redis.geopos("veicoli-monitorati", "camion-12"))
            .thenReturn(Collections.singletonList(null));

        // ACT

        bolt.process(input);

        // ASSERT

        verify(redis).geopos("veicoli-monitorati", "camion-12");
        verify(collector).ack(input);
        verifyNoMoreInteractions(collector);
    }

    @Test
    @DisplayName("RFB-BB-04 - Existing geospatial member")
    void validGeoCoordinateIsForwarded() {

        // ARRANGE

        Tuple input = mock(Tuple.class);
        JedisCommandsContainer redis = mock(JedisCommandsContainer.class);
        OutputCollector collector = mock(OutputCollector.class);

        RedisFilterBolt bolt = prepareGeoBolt(input, redis, collector);

        List<Object> values = List.of("camion-12", 80);
        when(input.getValues()).thenReturn(values);

        // Same list cardinality as BB-03, but valid content.
        when(redis.geopos("veicoli-monitorati", "camion-12"))
            .thenReturn(List.of(new GeoCoordinate(12.49, 41.89)));

        // ACT

        bolt.process(input);

        // ASSERT

        verify(redis).geopos("veicoli-monitorati", "camion-12");
        verify(collector).emit(input, values);
        verify(collector).ack(input);
        verifyNoMoreInteractions(collector);
    }

    // Shared configuration for the two GEO test cases.
    private RedisFilterBolt prepareGeoBolt(
            Tuple input,
            JedisCommandsContainer redis,
            OutputCollector collector) {

        RedisFilterMapper mapper = mock(RedisFilterMapper.class);
        JedisPoolConfig config = mock(JedisPoolConfig.class);

        when(mapper.getDataTypeDescription())
            .thenReturn(new RedisDataTypeDescription(
                RedisDataType.GEO,
                "veicoli-monitorati"
            ));

        when(mapper.getKeyFromTuple(input))
            .thenReturn("camion-12");

        when(input.getValues())
            .thenReturn(List.of("camion-12", 80));

        RedisFilterBolt bolt =
            spy(new RedisFilterBolt(config, mapper));

        doReturn(redis).when(bolt).getInstance();
        bolt.collector = collector;

        return bolt;
    }


    @Test
    @DisplayName("RFB-BB-05 - SET requires additional key")
    void setWithoutAdditionalKeyIsRejected() {

        // ARRANGE

        RedisFilterMapper mapper = mock(RedisFilterMapper.class);
        JedisPoolConfig config = mock(JedisPoolConfig.class);

        when(mapper.getDataTypeDescription())
            .thenReturn(new RedisDataTypeDescription(
                RedisDataType.SET,
                null
            ));

        // ACT + ASSERT

        assertThrows(IllegalArgumentException.class,
            () -> new RedisFilterBolt(config, mapper));
    }


    @Test
    @DisplayName("RFB-BB-06 - Existing key but missing SET member")
    void existingKeyDoesNotImplySetMembership() {

        // ARRANGE
        Tuple input = mock(Tuple.class);
        JedisCommandsContainer redis = mock(JedisCommandsContainer.class);
        OutputCollector collector = mock(OutputCollector.class);

        RedisFilterBolt bolt = prepareSetBolt(input, redis, collector);

        when(redis.exists("ordine-12")).thenReturn(true);

        when(redis.sismember("ordini-monitorati", "ordine-12"))
            .thenReturn(false);

        // ACT
        bolt.process(input);

        // ASSERT
        verify(redis).sismember("ordini-monitorati", "ordine-12");
        verify(collector).ack(input);
        verifyNoMoreInteractions(collector);
    }

    @Test
    @DisplayName("RFB-BB-07 - SET member without independent key")
    void setMemberDoesNotRequireIndependentKey() {

        // ARRANGE
        Tuple input = mock(Tuple.class);
        JedisCommandsContainer redis = mock(JedisCommandsContainer.class);
        OutputCollector collector = mock(OutputCollector.class);

        RedisFilterBolt bolt = prepareSetBolt(input, redis, collector);

        when(redis.exists("ordine-12")).thenReturn(false);

        when(redis.sismember("ordini-monitorati", "ordine-12"))
            .thenReturn(true);

        // ACT
        bolt.process(input);

        // ASSERT
        verify(redis).sismember("ordini-monitorati", "ordine-12");
        verify(collector).emit(input, List.of("ordine-12", 3));
        verify(collector).ack(input);
        verifyNoMoreInteractions(collector);
    }

    private RedisFilterBolt prepareSetBolt(
            Tuple input,
            JedisCommandsContainer redis,
            OutputCollector collector) {

        RedisFilterMapper mapper = mock(RedisFilterMapper.class);
        JedisPoolConfig config = mock(JedisPoolConfig.class);

        when(mapper.getDataTypeDescription())
            .thenReturn(new RedisDataTypeDescription(
                RedisDataType.SET,
                "ordini-monitorati"
            ));

        when(mapper.getKeyFromTuple(input))
            .thenReturn("ordine-12");

        when(input.getValues())
            .thenReturn(List.of("ordine-12", 3));

        RedisFilterBolt bolt =
            spy(new RedisFilterBolt(config, mapper));

        doReturn(redis).when(bolt).getInstance();
        bolt.collector = collector;

        return bolt;
    }

}
