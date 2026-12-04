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
        org.apache.storm.redis.common.config.JedisPoolConfig jedisPoolConfig0 = null;
        org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType redisDataType1 = null;
        it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport redisFilterMapperRandoopSupport2 = new it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport(redisDataType1);
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt3 = new org.apache.storm.redis.bolt.RedisFilterBolt(jedisPoolConfig0, (org.apache.storm.redis.common.mapper.RedisFilterMapper) redisFilterMapperRandoopSupport2);
        org.apache.storm.redis.common.mapper.RedisDataTypeDescription redisDataTypeDescription4 = redisFilterMapperRandoopSupport2.getDataTypeDescription();
        org.junit.Assert.assertNotNull(redisDataTypeDescription4);
    }

    @Test
    public void test2() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RedisFilterBoltRandomRegressionTest0.test2");
        org.apache.storm.redis.common.config.JedisPoolConfig jedisPoolConfig0 = null;
        org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType redisDataType1 = null;
        it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport redisFilterMapperRandoopSupport2 = new it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport(redisDataType1);
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt3 = new org.apache.storm.redis.bolt.RedisFilterBolt(jedisPoolConfig0, (org.apache.storm.redis.common.mapper.RedisFilterMapper) redisFilterMapperRandoopSupport2);
        org.apache.storm.tuple.Tuple tuple4 = null;
        // The following exception was thrown during execution in test generation
        try {
            redisFilterBolt3.process(tuple4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.storm.task.OutputCollector.reportError(java.lang.Throwable)\" because \"this.collector\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test3() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RedisFilterBoltRandomRegressionTest0.test3");
        org.apache.storm.redis.common.config.JedisPoolConfig jedisPoolConfig0 = null;
        org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType redisDataType1 = null;
        it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport redisFilterMapperRandoopSupport2 = new it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport(redisDataType1);
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt3 = new org.apache.storm.redis.bolt.RedisFilterBolt(jedisPoolConfig0, (org.apache.storm.redis.common.mapper.RedisFilterMapper) redisFilterMapperRandoopSupport2);
        org.apache.storm.topology.OutputFieldsDeclarer outputFieldsDeclarer4 = null;
        redisFilterBolt3.declareOutputFields(outputFieldsDeclarer4);
        org.apache.storm.tuple.Tuple tuple6 = null;
        // The following exception was thrown during execution in test generation
        try {
            redisFilterBolt3.process(tuple6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.storm.task.OutputCollector.reportError(java.lang.Throwable)\" because \"this.collector\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test4() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RedisFilterBoltRandomRegressionTest0.test4");
        org.apache.storm.redis.common.config.JedisPoolConfig jedisPoolConfig0 = null;
        org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType redisDataType1 = null;
        it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport redisFilterMapperRandoopSupport2 = new it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport(redisDataType1);
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt3 = new org.apache.storm.redis.bolt.RedisFilterBolt(jedisPoolConfig0, (org.apache.storm.redis.common.mapper.RedisFilterMapper) redisFilterMapperRandoopSupport2);
        org.apache.storm.topology.OutputFieldsDeclarer outputFieldsDeclarer4 = null;
        redisFilterBolt3.declareOutputFields(outputFieldsDeclarer4);
        org.apache.storm.tuple.Tuple tuple6 = null;
        // The following exception was thrown during execution in test generation
        try {
            redisFilterBolt3.execute(tuple6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.storm.task.OutputCollector.reportError(java.lang.Throwable)\" because \"this.collector\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test5() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RedisFilterBoltRandomRegressionTest0.test5");
        org.apache.storm.redis.common.config.JedisPoolConfig jedisPoolConfig0 = null;
        org.apache.storm.redis.common.mapper.RedisDataTypeDescription.RedisDataType redisDataType1 = null;
        it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport redisFilterMapperRandoopSupport2 = new it.uniroma2.isw2.storm.testing.redisfilterbolt.rnd.support.RedisFilterMapperRandoopSupport(redisDataType1);
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt3 = new org.apache.storm.redis.bolt.RedisFilterBolt(jedisPoolConfig0, (org.apache.storm.redis.common.mapper.RedisFilterMapper) redisFilterMapperRandoopSupport2);
        org.apache.storm.topology.OutputFieldsDeclarer outputFieldsDeclarer4 = null;
        redisFilterBolt3.declareOutputFields(outputFieldsDeclarer4);
        java.util.Map<java.lang.String, java.lang.Object> strMap6 = redisFilterBolt3.getComponentConfiguration();
        org.apache.storm.topology.OutputFieldsDeclarer outputFieldsDeclarer7 = null;
        redisFilterBolt3.declareOutputFields(outputFieldsDeclarer7);
        org.junit.Assert.assertNull(strMap6);
    }
}

