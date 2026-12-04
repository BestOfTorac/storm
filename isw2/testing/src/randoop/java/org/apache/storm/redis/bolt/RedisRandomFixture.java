package org.apache.storm.redis.bolt;

import java.util.List;
import java.util.Collections;

import org.apache.storm.redis.common.config.JedisPoolConfig;
import org.apache.storm.redis.common.container.JedisCommandsContainer;
import org.apache.storm.redis.common.mapper.RedisDataTypeDescription;
import org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType;
import org.apache.storm.redis.common.mapper.RedisFilterMapper;
import org.apache.storm.task.OutputCollector;
import org.apache.storm.topology.OutputFieldsGetter;
import org.apache.storm.topology.OutputFieldsDeclarer;
import org.apache.storm.tuple.Fields;
import org.apache.storm.tuple.Tuple;

import redis.clients.jedis.GeoCoordinate;

import static org.mockito.Mockito.*;

public final class RedisRandomFixture {

    private RedisRandomFixture() {}

    public static RedisFilterBolt create(
            int typeIndex, boolean present) {

        RedisDataType[] types = {
            RedisDataType.STRING,
            RedisDataType.SET,
            RedisDataType.HASH,
            RedisDataType.SORTED_SET,
            RedisDataType.HYPER_LOG_LOG,
            RedisDataType.GEO
        };

        RedisDataType type =
            types[Math.floorMod(typeIndex, types.length)];

        RedisFilterMapper mapper =
            mock(RedisFilterMapper.class);

        when(mapper.getDataTypeDescription())
            .thenReturn(new RedisDataTypeDescription(
                type, "collection"));

        when(mapper.getKeyFromTuple(any(Tuple.class)))
            .thenReturn("member");

        doAnswer(invocation -> {
            OutputFieldsDeclarer d =
                invocation.getArgument(0);
            d.declare(new Fields("key"));
            return null;
        }).when(mapper).declareOutputFields(
            any(OutputFieldsDeclarer.class));

        JedisCommandsContainer redis =
            mock(JedisCommandsContainer.class);

        when(redis.exists("member"))
            .thenReturn(present);

        when(redis.sismember("collection", "member"))
            .thenReturn(present);

        when(redis.hexists("collection", "member"))
            .thenReturn(present);

        when(redis.zrank("collection", "member"))
            .thenReturn(present ? Long.valueOf(0) : null);

        when(redis.pfcount("member"))
            .thenReturn(present ? 1L : 0L);

        List<GeoCoordinate> coordinates = present
            ? List.of(new GeoCoordinate(12.5, 41.9))
            : Collections.singletonList(null);

        when(redis.geopos("collection", "member"))
            .thenReturn(coordinates);

        JedisPoolConfig config =
            new JedisPoolConfig.Builder()
                .setHost("127.0.0.1")
                .setPort(6379)
                .build();

        RedisFilterBolt bolt =
            spy(new RedisFilterBolt(config, mapper));

        doReturn(redis).when(bolt).getInstance();

        bolt.collector = mock(OutputCollector.class);

        return bolt;
    }

    public static Tuple tuple() {

        Tuple t = mock(Tuple.class);

        when(t.getValues())
            .thenReturn(List.of("member"));

        return t;
    }

    public static OutputFieldsGetter declarer() {
        return new OutputFieldsGetter();
    }

    public static long emitted(RedisFilterBolt bolt) {
        return count(bolt, "emit");
    }

    public static long acknowledged(RedisFilterBolt bolt) {
        return count(bolt, "ack");
    }

    public static long failed(RedisFilterBolt bolt) {
        return count(bolt, "fail");
    }

    private static long count(
            RedisFilterBolt bolt, String method) {

        return mockingDetails(bolt.collector)
            .getInvocations()
            .stream()
            .filter(i -> i.getMethod().getName()
                .equals(method))
            .count();
    }
}