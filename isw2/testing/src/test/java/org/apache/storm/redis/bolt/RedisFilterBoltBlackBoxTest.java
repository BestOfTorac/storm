package org.apache.storm.redis.bolt;

import java.util.List;
import java.util.Collections;
import redis.clients.jedis.GeoCoordinate;

import org.apache.storm.redis.common.config.JedisClusterConfig;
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
            .thenReturn(List.of(new GeoCoordinate(13.361389338970184, 38.1155563954963)));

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
        JedisPoolConfig config = new JedisPoolConfig.Builder().setHost("127.0.0.1").setPort(6379).build();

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
    @DisplayName("RFB-BB-06 - Member exists outside the configured SET")
    void existingKeyDoesNotImplySetMembership() {

        // ARRANGE
        Tuple input = mock(Tuple.class);
        OutputCollector collector = mock(OutputCollector.class);

        JedisCommandsContainer redis = redisSetState(
            java.util.Map.of(
                "ordini-monitorati", java.util.Set.of("ordine-25"),
                "ordini-completati", java.util.Set.of("ordine-12")
            ),
            java.util.Set.of("ordine-12")
        );

        RedisFilterBolt bolt =
            prepareSetBolt(input, redis, collector);

        // ACT
        bolt.process(input);

        // ASSERT
        verify(collector).ack(input);
        verifyNoMoreInteractions(collector);
    }

    @Test
    @DisplayName("RFB-BB-07 - Member exists only in the configured SET")
    void setMemberDoesNotRequireIndependentKey() {

        // ARRANGE
        Tuple input = mock(Tuple.class);
        OutputCollector collector = mock(OutputCollector.class);

        JedisCommandsContainer redis = redisSetState(
            java.util.Map.of(
                "ordini-monitorati", java.util.Set.of("ordine-12"),
                "ordini-completati", java.util.Set.of("ordine-25")
            ),
            java.util.Set.of()
        );

        RedisFilterBolt bolt =
            prepareSetBolt(input, redis, collector);

        // ACT
        bolt.process(input);

        // ASSERT
        verify(collector).emit(input, List.of("ordine-12", 3));
        verify(collector).ack(input);
        verifyNoMoreInteractions(collector);
    }

    /**
     * Limited state-based Redis test double.
     */
    private JedisCommandsContainer redisSetState(
            java.util.Map<String, java.util.Set<String>> sets,
            java.util.Set<String> stringKeys) {

        return mock(JedisCommandsContainer.class, invocation -> {

            String command = invocation.getMethod().getName();

            if ("exists".equals(command)) {

                String key = invocation.getArgument(0);

                java.util.Objects.requireNonNull(key);

                return sets.containsKey(key)
                    || stringKeys.contains(key);
            }

            if ("sismember".equals(command)) {

                String key = invocation.getArgument(0);
                String member = invocation.getArgument(1);

                java.util.Objects.requireNonNull(key);
                java.util.Objects.requireNonNull(member);

                if (stringKeys.contains(key)) {
                    throw new redis.clients.jedis.exceptions.JedisDataException(
                        "WRONGTYPE Operation against a key holding the wrong kind of value"
                    );
                }

                return sets.getOrDefault(
                    key, java.util.Set.of()
                ).contains(member);
            }

            if (invocation.getMethod().getDeclaringClass()
                    == Object.class) {
                return org.mockito.Answers.RETURNS_DEFAULTS
                    .answer(invocation);
            }

            throw new AssertionError(
                "Unsupported operation in Redis test fixture: "
                + command
            );
        });
    }

    private RedisFilterBolt prepareSetBolt(
            Tuple input,
            JedisCommandsContainer redis,
            OutputCollector collector) {

        RedisFilterMapper mapper = mock(RedisFilterMapper.class);

        JedisPoolConfig config =
            new JedisPoolConfig.Builder()
                .setHost("127.0.0.1")
                .setPort(6379)
                .build();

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

    @Test
    @DisplayName("RFB-BB-08 - Cluster SET requires additional key")
    void clusterSetWithoutAdditionalKeyIsRejected() {

        // ARRANGE

        RedisFilterMapper mapper = mock(RedisFilterMapper.class);
        JedisClusterConfig config = new JedisClusterConfig.Builder().setNodes(java.util.Set.of(new java.net.InetSocketAddress("127.0.0.1", 7000))).build();

        when(mapper.getDataTypeDescription())
            .thenReturn(new RedisDataTypeDescription(
                RedisDataType.SET,
                null
            ));

        // ACT + ASSERT

        assertThrows(IllegalArgumentException.class,
            () -> new RedisFilterBolt(config, mapper));
    }

}
