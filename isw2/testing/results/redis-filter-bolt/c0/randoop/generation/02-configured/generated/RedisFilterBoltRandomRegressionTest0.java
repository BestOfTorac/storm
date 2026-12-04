import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RedisFilterBoltRandomRegressionTest0 {

    public static boolean debug = false;

    public void assertBooleanArrayEquals(boolean[] expectedArray, boolean[] actualArray) {
        if (expectedArray.length != actualArray.length) {
            throw new AssertionError("Array lengths differ: " + expectedArray.length + " != " + actualArray.length);
        }
        for (int i = 0; i < expectedArray.length; i++) {
            if (expectedArray[i] != actualArray[i]) {
                throw new AssertionError("Arrays differ at index " + i + ": " + expectedArray[i] + " != " + actualArray[i]);
            }
        }
    }

    @Test
    public void test1() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RedisFilterBoltRandomRegressionTest0.test1");
        java.net.InetSocketAddress[] inetSocketAddressArray0 = new java.net.InetSocketAddress[] {};
        java.util.LinkedHashSet<java.net.InetSocketAddress> inetSocketAddressSet1 = new java.util.LinkedHashSet<java.net.InetSocketAddress>();
        boolean boolean2 = java.util.Collections.addAll((java.util.Collection<java.net.InetSocketAddress>) inetSocketAddressSet1, inetSocketAddressArray0);
        org.apache.storm.redis.common.config.JedisClusterConfig jedisClusterConfig6 = new org.apache.storm.redis.common.config.JedisClusterConfig((java.util.Set<java.net.InetSocketAddress>) inetSocketAddressSet1, (int) (short) 100, (int) (short) 100, "");
        java.util.Set<redis.clients.jedis.HostAndPort> hostAndPortSet7 = jedisClusterConfig6.getNodes();
        int int8 = jedisClusterConfig6.getTimeout();
        org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType redisDataType9 = org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH;
        it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport redisFilterMapperRandoopSupport11 = new it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport(redisDataType9, "hi!");
        it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport redisFilterMapperRandoopSupport13 = new it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport(redisDataType9, "JedisPoolConfig{host='127.0.0.1', port=6379, timeout=2000, database=0, password='null'}");
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt14 = new org.apache.storm.redis.bolt.RedisFilterBolt(jedisClusterConfig6, (org.apache.storm.redis.common.mapper.RedisFilterMapper) redisFilterMapperRandoopSupport13);
        org.junit.Assert.assertNotNull(inetSocketAddressArray0);
        org.junit.Assert.assertArrayEquals(inetSocketAddressArray0, new java.net.InetSocketAddress[] {});
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(hostAndPortSet7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 100 + "'", int8 == 100);
        org.junit.Assert.assertTrue("'" + redisDataType9 + "' != '" + org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH + "'", redisDataType9.equals(org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH));
    }

    @Test
    public void test2() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RedisFilterBoltRandomRegressionTest0.test2");
        java.net.InetSocketAddress[] inetSocketAddressArray0 = new java.net.InetSocketAddress[] {};
        java.util.LinkedHashSet<java.net.InetSocketAddress> inetSocketAddressSet1 = new java.util.LinkedHashSet<java.net.InetSocketAddress>();
        boolean boolean2 = java.util.Collections.addAll((java.util.Collection<java.net.InetSocketAddress>) inetSocketAddressSet1, inetSocketAddressArray0);
        org.apache.storm.redis.common.config.JedisClusterConfig jedisClusterConfig5 = new org.apache.storm.redis.common.config.JedisClusterConfig((java.util.Set<java.net.InetSocketAddress>) inetSocketAddressSet1, 1, (int) 'a');
        org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType redisDataType6 = org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH;
        it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport redisFilterMapperRandoopSupport8 = new it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport(redisDataType6, "hi!");
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt9 = new org.apache.storm.redis.bolt.RedisFilterBolt(jedisClusterConfig5, (org.apache.storm.redis.common.mapper.RedisFilterMapper) redisFilterMapperRandoopSupport8);
        org.apache.storm.redis.common.mapper.RedisDataTypeDescription redisDataTypeDescription10 = redisFilterMapperRandoopSupport8.getDataTypeDescription();
        org.junit.Assert.assertNotNull(inetSocketAddressArray0);
        org.junit.Assert.assertArrayEquals(inetSocketAddressArray0, new java.net.InetSocketAddress[] {});
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + redisDataType6 + "' != '" + org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH + "'", redisDataType6.equals(org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH));
        org.junit.Assert.assertNotNull(redisDataTypeDescription10);
    }

    @Test
    public void test3() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RedisFilterBoltRandomRegressionTest0.test3");
        java.net.InetSocketAddress[] inetSocketAddressArray0 = new java.net.InetSocketAddress[] {};
        java.util.LinkedHashSet<java.net.InetSocketAddress> inetSocketAddressSet1 = new java.util.LinkedHashSet<java.net.InetSocketAddress>();
        boolean boolean2 = java.util.Collections.addAll((java.util.Collection<java.net.InetSocketAddress>) inetSocketAddressSet1, inetSocketAddressArray0);
        org.apache.storm.redis.common.config.JedisClusterConfig jedisClusterConfig5 = new org.apache.storm.redis.common.config.JedisClusterConfig((java.util.Set<java.net.InetSocketAddress>) inetSocketAddressSet1, 1, (int) 'a');
        org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType redisDataType6 = org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH;
        it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport redisFilterMapperRandoopSupport8 = new it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport(redisDataType6, "hi!");
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt9 = new org.apache.storm.redis.bolt.RedisFilterBolt(jedisClusterConfig5, (org.apache.storm.redis.common.mapper.RedisFilterMapper) redisFilterMapperRandoopSupport8);
        int int10 = jedisClusterConfig5.getTimeout();
        org.junit.Assert.assertNotNull(inetSocketAddressArray0);
        org.junit.Assert.assertArrayEquals(inetSocketAddressArray0, new java.net.InetSocketAddress[] {});
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + redisDataType6 + "' != '" + org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH + "'", redisDataType6.equals(org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH));
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 1 + "'", int10 == 1);
    }

    @Test
    public void test4() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RedisFilterBoltRandomRegressionTest0.test4");
        java.net.InetSocketAddress[] inetSocketAddressArray0 = new java.net.InetSocketAddress[] {};
        java.util.LinkedHashSet<java.net.InetSocketAddress> inetSocketAddressSet1 = new java.util.LinkedHashSet<java.net.InetSocketAddress>();
        boolean boolean2 = java.util.Collections.addAll((java.util.Collection<java.net.InetSocketAddress>) inetSocketAddressSet1, inetSocketAddressArray0);
        org.apache.storm.redis.common.config.JedisClusterConfig jedisClusterConfig5 = new org.apache.storm.redis.common.config.JedisClusterConfig((java.util.Set<java.net.InetSocketAddress>) inetSocketAddressSet1, 1, (int) 'a');
        org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType redisDataType6 = org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH;
        it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport redisFilterMapperRandoopSupport8 = new it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport(redisDataType6, "hi!");
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt9 = new org.apache.storm.redis.bolt.RedisFilterBolt(jedisClusterConfig5, (org.apache.storm.redis.common.mapper.RedisFilterMapper) redisFilterMapperRandoopSupport8);
        java.util.Map<java.lang.String, java.lang.Object> strMap10 = redisFilterBolt9.getComponentConfiguration();
        org.junit.Assert.assertNotNull(inetSocketAddressArray0);
        org.junit.Assert.assertArrayEquals(inetSocketAddressArray0, new java.net.InetSocketAddress[] {});
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + redisDataType6 + "' != '" + org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH + "'", redisDataType6.equals(org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH));
        org.junit.Assert.assertNull(strMap10);
    }

    @Test
    public void test5() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RedisFilterBoltRandomRegressionTest0.test5");
        java.net.InetSocketAddress[] inetSocketAddressArray0 = new java.net.InetSocketAddress[] {};
        java.util.LinkedHashSet<java.net.InetSocketAddress> inetSocketAddressSet1 = new java.util.LinkedHashSet<java.net.InetSocketAddress>();
        boolean boolean2 = java.util.Collections.addAll((java.util.Collection<java.net.InetSocketAddress>) inetSocketAddressSet1, inetSocketAddressArray0);
        org.apache.storm.redis.common.config.JedisClusterConfig jedisClusterConfig5 = new org.apache.storm.redis.common.config.JedisClusterConfig((java.util.Set<java.net.InetSocketAddress>) inetSocketAddressSet1, 1, (int) 'a');
        org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType redisDataType6 = org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH;
        it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport redisFilterMapperRandoopSupport8 = new it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport(redisDataType6, "hi!");
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt9 = new org.apache.storm.redis.bolt.RedisFilterBolt(jedisClusterConfig5, (org.apache.storm.redis.common.mapper.RedisFilterMapper) redisFilterMapperRandoopSupport8);
        org.apache.storm.topology.OutputFieldsGetter outputFieldsGetter10 = it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisRandoopInputFactory.declarer();
        redisFilterBolt9.declareOutputFields((org.apache.storm.topology.OutputFieldsDeclarer) outputFieldsGetter10);
        java.util.Map<java.lang.String, java.lang.Object> strMap12 = redisFilterBolt9.getComponentConfiguration();
        java.util.Map<java.lang.String, java.lang.Object> strMap13 = redisFilterBolt9.getComponentConfiguration();
        org.junit.Assert.assertNotNull(inetSocketAddressArray0);
        org.junit.Assert.assertArrayEquals(inetSocketAddressArray0, new java.net.InetSocketAddress[] {});
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + redisDataType6 + "' != '" + org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH + "'", redisDataType6.equals(org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH));
        org.junit.Assert.assertNotNull(outputFieldsGetter10);
        org.junit.Assert.assertNull(strMap12);
        org.junit.Assert.assertNull(strMap13);
    }

    @Test
    public void test6() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RedisFilterBoltRandomRegressionTest0.test6");
        java.net.InetSocketAddress[] inetSocketAddressArray0 = new java.net.InetSocketAddress[] {};
        java.util.LinkedHashSet<java.net.InetSocketAddress> inetSocketAddressSet1 = new java.util.LinkedHashSet<java.net.InetSocketAddress>();
        boolean boolean2 = java.util.Collections.addAll((java.util.Collection<java.net.InetSocketAddress>) inetSocketAddressSet1, inetSocketAddressArray0);
        org.apache.storm.redis.common.config.JedisClusterConfig jedisClusterConfig5 = new org.apache.storm.redis.common.config.JedisClusterConfig((java.util.Set<java.net.InetSocketAddress>) inetSocketAddressSet1, 1, (int) 'a');
        org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType redisDataType6 = org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH;
        it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport redisFilterMapperRandoopSupport8 = new it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport(redisDataType6, "hi!");
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt9 = new org.apache.storm.redis.bolt.RedisFilterBolt(jedisClusterConfig5, (org.apache.storm.redis.common.mapper.RedisFilterMapper) redisFilterMapperRandoopSupport8);
        java.net.InetSocketAddress[] inetSocketAddressArray10 = new java.net.InetSocketAddress[] {};
        java.util.LinkedHashSet<java.net.InetSocketAddress> inetSocketAddressSet11 = new java.util.LinkedHashSet<java.net.InetSocketAddress>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<java.net.InetSocketAddress>) inetSocketAddressSet11, inetSocketAddressArray10);
        org.apache.storm.redis.common.config.JedisClusterConfig jedisClusterConfig15 = new org.apache.storm.redis.common.config.JedisClusterConfig((java.util.Set<java.net.InetSocketAddress>) inetSocketAddressSet11, 1, (int) 'a');
        org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType redisDataType16 = org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH;
        it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport redisFilterMapperRandoopSupport18 = new it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport(redisDataType16, "hi!");
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt19 = new org.apache.storm.redis.bolt.RedisFilterBolt(jedisClusterConfig15, (org.apache.storm.redis.common.mapper.RedisFilterMapper) redisFilterMapperRandoopSupport18);
        org.apache.storm.topology.OutputFieldsGetter outputFieldsGetter20 = it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisRandoopInputFactory.declarer();
        redisFilterBolt19.declareOutputFields((org.apache.storm.topology.OutputFieldsDeclarer) outputFieldsGetter20);
        java.net.InetSocketAddress[] inetSocketAddressArray22 = new java.net.InetSocketAddress[] {};
        java.util.LinkedHashSet<java.net.InetSocketAddress> inetSocketAddressSet23 = new java.util.LinkedHashSet<java.net.InetSocketAddress>();
        boolean boolean24 = java.util.Collections.addAll((java.util.Collection<java.net.InetSocketAddress>) inetSocketAddressSet23, inetSocketAddressArray22);
        org.apache.storm.redis.common.config.JedisClusterConfig jedisClusterConfig27 = new org.apache.storm.redis.common.config.JedisClusterConfig((java.util.Set<java.net.InetSocketAddress>) inetSocketAddressSet23, 1, (int) 'a');
        org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType redisDataType28 = org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH;
        it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport redisFilterMapperRandoopSupport30 = new it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport(redisDataType28, "hi!");
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt31 = new org.apache.storm.redis.bolt.RedisFilterBolt(jedisClusterConfig27, (org.apache.storm.redis.common.mapper.RedisFilterMapper) redisFilterMapperRandoopSupport30);
        org.apache.storm.topology.OutputFieldsGetter outputFieldsGetter32 = it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisRandoopInputFactory.declarer();
        redisFilterBolt31.declareOutputFields((org.apache.storm.topology.OutputFieldsDeclarer) outputFieldsGetter32);
        redisFilterBolt19.declareOutputFields((org.apache.storm.topology.OutputFieldsDeclarer) outputFieldsGetter32);
        redisFilterMapperRandoopSupport8.declareOutputFields((org.apache.storm.topology.OutputFieldsDeclarer) outputFieldsGetter32);
        org.junit.Assert.assertNotNull(inetSocketAddressArray0);
        org.junit.Assert.assertArrayEquals(inetSocketAddressArray0, new java.net.InetSocketAddress[] {});
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + redisDataType6 + "' != '" + org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH + "'", redisDataType6.equals(org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH));
        org.junit.Assert.assertNotNull(inetSocketAddressArray10);
        org.junit.Assert.assertArrayEquals(inetSocketAddressArray10, new java.net.InetSocketAddress[] {});
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + redisDataType16 + "' != '" + org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH + "'", redisDataType16.equals(org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH));
        org.junit.Assert.assertNotNull(outputFieldsGetter20);
        org.junit.Assert.assertNotNull(inetSocketAddressArray22);
        org.junit.Assert.assertArrayEquals(inetSocketAddressArray22, new java.net.InetSocketAddress[] {});
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + redisDataType28 + "' != '" + org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH + "'", redisDataType28.equals(org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH));
        org.junit.Assert.assertNotNull(outputFieldsGetter32);
    }

    @Test
    public void test7() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RedisFilterBoltRandomRegressionTest0.test7");
        org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType redisDataType0 = org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH;
        it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport redisFilterMapperRandoopSupport2 = new it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport(redisDataType0, "hi!");
        org.apache.storm.topology.OutputFieldsGetter outputFieldsGetter3 = it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisRandoopInputFactory.declarer();
        redisFilterMapperRandoopSupport2.declareOutputFields((org.apache.storm.topology.OutputFieldsDeclarer) outputFieldsGetter3);
        java.net.InetSocketAddress[] inetSocketAddressArray5 = new java.net.InetSocketAddress[] {};
        java.util.LinkedHashSet<java.net.InetSocketAddress> inetSocketAddressSet6 = new java.util.LinkedHashSet<java.net.InetSocketAddress>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.net.InetSocketAddress>) inetSocketAddressSet6, inetSocketAddressArray5);
        org.apache.storm.redis.common.config.JedisClusterConfig jedisClusterConfig10 = new org.apache.storm.redis.common.config.JedisClusterConfig((java.util.Set<java.net.InetSocketAddress>) inetSocketAddressSet6, 1, (int) 'a');
        org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType redisDataType11 = org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH;
        it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport redisFilterMapperRandoopSupport13 = new it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport(redisDataType11, "hi!");
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt14 = new org.apache.storm.redis.bolt.RedisFilterBolt(jedisClusterConfig10, (org.apache.storm.redis.common.mapper.RedisFilterMapper) redisFilterMapperRandoopSupport13);
        org.apache.storm.topology.OutputFieldsGetter outputFieldsGetter15 = it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisRandoopInputFactory.declarer();
        redisFilterBolt14.declareOutputFields((org.apache.storm.topology.OutputFieldsDeclarer) outputFieldsGetter15);
        java.net.InetSocketAddress[] inetSocketAddressArray17 = new java.net.InetSocketAddress[] {};
        java.util.LinkedHashSet<java.net.InetSocketAddress> inetSocketAddressSet18 = new java.util.LinkedHashSet<java.net.InetSocketAddress>();
        boolean boolean19 = java.util.Collections.addAll((java.util.Collection<java.net.InetSocketAddress>) inetSocketAddressSet18, inetSocketAddressArray17);
        org.apache.storm.redis.common.config.JedisClusterConfig jedisClusterConfig22 = new org.apache.storm.redis.common.config.JedisClusterConfig((java.util.Set<java.net.InetSocketAddress>) inetSocketAddressSet18, 1, (int) 'a');
        org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType redisDataType23 = org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH;
        it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport redisFilterMapperRandoopSupport25 = new it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport(redisDataType23, "hi!");
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt26 = new org.apache.storm.redis.bolt.RedisFilterBolt(jedisClusterConfig22, (org.apache.storm.redis.common.mapper.RedisFilterMapper) redisFilterMapperRandoopSupport25);
        org.apache.storm.topology.OutputFieldsGetter outputFieldsGetter27 = it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisRandoopInputFactory.declarer();
        redisFilterBolt26.declareOutputFields((org.apache.storm.topology.OutputFieldsDeclarer) outputFieldsGetter27);
        redisFilterBolt14.declareOutputFields((org.apache.storm.topology.OutputFieldsDeclarer) outputFieldsGetter27);
        redisFilterMapperRandoopSupport2.declareOutputFields((org.apache.storm.topology.OutputFieldsDeclarer) outputFieldsGetter27);
        org.junit.Assert.assertTrue("'" + redisDataType0 + "' != '" + org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH + "'", redisDataType0.equals(org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH));
        org.junit.Assert.assertNotNull(outputFieldsGetter3);
        org.junit.Assert.assertNotNull(inetSocketAddressArray5);
        org.junit.Assert.assertArrayEquals(inetSocketAddressArray5, new java.net.InetSocketAddress[] {});
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + redisDataType11 + "' != '" + org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH + "'", redisDataType11.equals(org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH));
        org.junit.Assert.assertNotNull(outputFieldsGetter15);
        org.junit.Assert.assertNotNull(inetSocketAddressArray17);
        org.junit.Assert.assertArrayEquals(inetSocketAddressArray17, new java.net.InetSocketAddress[] {});
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + redisDataType23 + "' != '" + org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH + "'", redisDataType23.equals(org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH));
        org.junit.Assert.assertNotNull(outputFieldsGetter27);
    }

    @Test
    public void test8() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RedisFilterBoltRandomRegressionTest0.test8");
        java.net.InetSocketAddress[] inetSocketAddressArray0 = new java.net.InetSocketAddress[] {};
        java.util.LinkedHashSet<java.net.InetSocketAddress> inetSocketAddressSet1 = new java.util.LinkedHashSet<java.net.InetSocketAddress>();
        boolean boolean2 = java.util.Collections.addAll((java.util.Collection<java.net.InetSocketAddress>) inetSocketAddressSet1, inetSocketAddressArray0);
        org.apache.storm.redis.common.config.JedisClusterConfig jedisClusterConfig6 = new org.apache.storm.redis.common.config.JedisClusterConfig((java.util.Set<java.net.InetSocketAddress>) inetSocketAddressSet1, (int) (short) 100, (int) (short) 100, "");
        java.util.Set<redis.clients.jedis.HostAndPort> hostAndPortSet7 = jedisClusterConfig6.getNodes();
        int int8 = jedisClusterConfig6.getTimeout();
        org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType redisDataType9 = org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH;
        it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport redisFilterMapperRandoopSupport11 = new it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport(redisDataType9, "hi!");
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt12 = new org.apache.storm.redis.bolt.RedisFilterBolt(jedisClusterConfig6, (org.apache.storm.redis.common.mapper.RedisFilterMapper) redisFilterMapperRandoopSupport11);
        java.util.Set<redis.clients.jedis.HostAndPort> hostAndPortSet13 = jedisClusterConfig6.getNodes();
        org.junit.Assert.assertNotNull(inetSocketAddressArray0);
        org.junit.Assert.assertArrayEquals(inetSocketAddressArray0, new java.net.InetSocketAddress[] {});
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(hostAndPortSet7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 100 + "'", int8 == 100);
        org.junit.Assert.assertTrue("'" + redisDataType9 + "' != '" + org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH + "'", redisDataType9.equals(org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType.HASH));
        org.junit.Assert.assertNotNull(hostAndPortSet13);
    }
}

