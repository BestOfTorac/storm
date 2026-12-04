package it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support;

import java.net.InetSocketAddress;
import java.util.Set;

import org.apache.storm.redis.common.config.JedisPoolConfig;
import org.apache.storm.redis.common.config.JedisClusterConfig;
import org.apache.storm.topology.OutputFieldsGetter;

public final class RedisRandoopInputFactory {

    private RedisRandoopInputFactory() {
    }

    public static JedisPoolConfig poolConfig() {
        return new JedisPoolConfig.Builder()
            .setHost("127.0.0.1")
            .setPort(6379)
            .build();
    }

    public static JedisClusterConfig clusterConfig() {
        return new JedisClusterConfig.Builder()
            .setNodes(Set.of(
                new InetSocketAddress("127.0.0.1", 7000)
            ))
            .build();
    }

    public static OutputFieldsGetter declarer() {
        return new OutputFieldsGetter();
    }
}