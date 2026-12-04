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
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt2 = org.apache.storm.redis.bolt.RedisRandomFixture.create(0, true);
        long long3 = org.apache.storm.redis.bolt.RedisRandomFixture.failed(redisFilterBolt2);
        org.apache.storm.tuple.Tuple tuple4 = org.apache.storm.redis.bolt.RedisRandomFixture.tuple();
        redisFilterBolt2.process(tuple4);
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt8 = org.apache.storm.redis.bolt.RedisRandomFixture.create(0, true);
        long long9 = org.apache.storm.redis.bolt.RedisRandomFixture.failed(redisFilterBolt8);
        long long10 = org.apache.storm.redis.bolt.RedisRandomFixture.failed(redisFilterBolt8);
        org.apache.storm.topology.OutputFieldsGetter outputFieldsGetter11 = org.apache.storm.redis.bolt.RedisRandomFixture.declarer();
        redisFilterBolt8.declareOutputFields((org.apache.storm.topology.OutputFieldsDeclarer) outputFieldsGetter11);
        // The following exception was thrown during execution in test generation
        try {
            redisFilterBolt2.declareOutputFields((org.apache.storm.topology.OutputFieldsDeclarer) outputFieldsGetter11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Fields for default already set");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(redisFilterBolt2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 0L + "'", long3 == 0L);
        org.junit.Assert.assertNotNull(tuple4);
        org.junit.Assert.assertNotNull(redisFilterBolt8);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 0L + "'", long9 == 0L);
        org.junit.Assert.assertTrue("'" + long10 + "' != '" + 0L + "'", long10 == 0L);
        org.junit.Assert.assertNotNull(outputFieldsGetter11);
    }

    @Test
    public void test2() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RedisFilterBoltRandomRegressionTest0.test2");
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt2 = org.apache.storm.redis.bolt.RedisRandomFixture.create(0, true);
        long long3 = org.apache.storm.redis.bolt.RedisRandomFixture.failed(redisFilterBolt2);
        long long4 = org.apache.storm.redis.bolt.RedisRandomFixture.failed(redisFilterBolt2);
        long long5 = org.apache.storm.redis.bolt.RedisRandomFixture.emitted(redisFilterBolt2);
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt8 = org.apache.storm.redis.bolt.RedisRandomFixture.create(0, true);
        long long9 = org.apache.storm.redis.bolt.RedisRandomFixture.failed(redisFilterBolt8);
        org.apache.storm.tuple.Tuple tuple10 = org.apache.storm.redis.bolt.RedisRandomFixture.tuple();
        redisFilterBolt8.process(tuple10);
        redisFilterBolt2.process(tuple10);
        long long13 = org.apache.storm.redis.bolt.RedisRandomFixture.acknowledged(redisFilterBolt2);
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt16 = org.apache.storm.redis.bolt.RedisRandomFixture.create(0, true);
        long long17 = org.apache.storm.redis.bolt.RedisRandomFixture.failed(redisFilterBolt16);
        long long18 = org.apache.storm.redis.bolt.RedisRandomFixture.failed(redisFilterBolt16);
        org.apache.storm.topology.OutputFieldsGetter outputFieldsGetter19 = org.apache.storm.redis.bolt.RedisRandomFixture.declarer();
        redisFilterBolt16.declareOutputFields((org.apache.storm.topology.OutputFieldsDeclarer) outputFieldsGetter19);
        // The following exception was thrown during execution in test generation
        try {
            redisFilterBolt2.declareOutputFields((org.apache.storm.topology.OutputFieldsDeclarer) outputFieldsGetter19);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Fields for default already set");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(redisFilterBolt2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 0L + "'", long3 == 0L);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 0L + "'", long4 == 0L);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 0L + "'", long5 == 0L);
        org.junit.Assert.assertNotNull(redisFilterBolt8);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 0L + "'", long9 == 0L);
        org.junit.Assert.assertNotNull(tuple10);
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + 1L + "'", long13 == 1L);
        org.junit.Assert.assertNotNull(redisFilterBolt16);
        org.junit.Assert.assertTrue("'" + long17 + "' != '" + 0L + "'", long17 == 0L);
        org.junit.Assert.assertTrue("'" + long18 + "' != '" + 0L + "'", long18 == 0L);
        org.junit.Assert.assertNotNull(outputFieldsGetter19);
    }

    @Test
    public void test3() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RedisFilterBoltRandomRegressionTest0.test3");
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt2 = org.apache.storm.redis.bolt.RedisRandomFixture.create((int) (short) 1, true);
        long long3 = org.apache.storm.redis.bolt.RedisRandomFixture.acknowledged(redisFilterBolt2);
        long long4 = org.apache.storm.redis.bolt.RedisRandomFixture.acknowledged(redisFilterBolt2);
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt7 = org.apache.storm.redis.bolt.RedisRandomFixture.create(0, true);
        long long8 = org.apache.storm.redis.bolt.RedisRandomFixture.failed(redisFilterBolt7);
        long long9 = org.apache.storm.redis.bolt.RedisRandomFixture.emitted(redisFilterBolt7);
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt12 = org.apache.storm.redis.bolt.RedisRandomFixture.create(0, true);
        long long13 = org.apache.storm.redis.bolt.RedisRandomFixture.failed(redisFilterBolt12);
        long long14 = org.apache.storm.redis.bolt.RedisRandomFixture.acknowledged(redisFilterBolt12);
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt17 = org.apache.storm.redis.bolt.RedisRandomFixture.create(0, true);
        long long18 = org.apache.storm.redis.bolt.RedisRandomFixture.failed(redisFilterBolt17);
        org.apache.storm.tuple.Tuple tuple19 = org.apache.storm.redis.bolt.RedisRandomFixture.tuple();
        redisFilterBolt17.process(tuple19);
        redisFilterBolt12.process(tuple19);
        redisFilterBolt7.process(tuple19);
        redisFilterBolt2.process(tuple19);
        org.junit.Assert.assertNotNull(redisFilterBolt2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 0L + "'", long3 == 0L);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 0L + "'", long4 == 0L);
        org.junit.Assert.assertNotNull(redisFilterBolt7);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 0L + "'", long8 == 0L);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 0L + "'", long9 == 0L);
        org.junit.Assert.assertNotNull(redisFilterBolt12);
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + 0L + "'", long13 == 0L);
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 0L + "'", long14 == 0L);
        org.junit.Assert.assertNotNull(redisFilterBolt17);
        org.junit.Assert.assertTrue("'" + long18 + "' != '" + 0L + "'", long18 == 0L);
        org.junit.Assert.assertNotNull(tuple19);
    }

    @Test
    public void test4() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RedisFilterBoltRandomRegressionTest0.test4");
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt2 = org.apache.storm.redis.bolt.RedisRandomFixture.create(0, true);
        long long3 = org.apache.storm.redis.bolt.RedisRandomFixture.failed(redisFilterBolt2);
        long long4 = org.apache.storm.redis.bolt.RedisRandomFixture.acknowledged(redisFilterBolt2);
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt7 = org.apache.storm.redis.bolt.RedisRandomFixture.create(0, true);
        long long8 = org.apache.storm.redis.bolt.RedisRandomFixture.failed(redisFilterBolt7);
        org.apache.storm.tuple.Tuple tuple9 = org.apache.storm.redis.bolt.RedisRandomFixture.tuple();
        redisFilterBolt7.process(tuple9);
        redisFilterBolt2.process(tuple9);
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt14 = org.apache.storm.redis.bolt.RedisRandomFixture.create(0, true);
        long long15 = org.apache.storm.redis.bolt.RedisRandomFixture.failed(redisFilterBolt14);
        org.apache.storm.tuple.Tuple tuple16 = org.apache.storm.redis.bolt.RedisRandomFixture.tuple();
        redisFilterBolt14.process(tuple16);
        redisFilterBolt2.process(tuple16);
        org.junit.Assert.assertNotNull(redisFilterBolt2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 0L + "'", long3 == 0L);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 0L + "'", long4 == 0L);
        org.junit.Assert.assertNotNull(redisFilterBolt7);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 0L + "'", long8 == 0L);
        org.junit.Assert.assertNotNull(tuple9);
        org.junit.Assert.assertNotNull(redisFilterBolt14);
        org.junit.Assert.assertTrue("'" + long15 + "' != '" + 0L + "'", long15 == 0L);
        org.junit.Assert.assertNotNull(tuple16);
    }

    @Test
    public void test5() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RedisFilterBoltRandomRegressionTest0.test5");
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt2 = org.apache.storm.redis.bolt.RedisRandomFixture.create((int) (short) 0, true);
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt5 = org.apache.storm.redis.bolt.RedisRandomFixture.create(0, true);
        long long6 = org.apache.storm.redis.bolt.RedisRandomFixture.failed(redisFilterBolt5);
        long long7 = org.apache.storm.redis.bolt.RedisRandomFixture.emitted(redisFilterBolt5);
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt10 = org.apache.storm.redis.bolt.RedisRandomFixture.create(0, true);
        long long11 = org.apache.storm.redis.bolt.RedisRandomFixture.failed(redisFilterBolt10);
        long long12 = org.apache.storm.redis.bolt.RedisRandomFixture.acknowledged(redisFilterBolt10);
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt15 = org.apache.storm.redis.bolt.RedisRandomFixture.create(0, true);
        long long16 = org.apache.storm.redis.bolt.RedisRandomFixture.failed(redisFilterBolt15);
        org.apache.storm.tuple.Tuple tuple17 = org.apache.storm.redis.bolt.RedisRandomFixture.tuple();
        redisFilterBolt15.process(tuple17);
        redisFilterBolt10.process(tuple17);
        redisFilterBolt5.process(tuple17);
        redisFilterBolt2.process(tuple17);
        long long22 = org.apache.storm.redis.bolt.RedisRandomFixture.emitted(redisFilterBolt2);
        org.junit.Assert.assertNotNull(redisFilterBolt2);
        org.junit.Assert.assertNotNull(redisFilterBolt5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 0L + "'", long6 == 0L);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
        org.junit.Assert.assertNotNull(redisFilterBolt10);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 0L + "'", long11 == 0L);
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 0L + "'", long12 == 0L);
        org.junit.Assert.assertNotNull(redisFilterBolt15);
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + 0L + "'", long16 == 0L);
        org.junit.Assert.assertNotNull(tuple17);
        org.junit.Assert.assertTrue("'" + long22 + "' != '" + 1L + "'", long22 == 1L);
    }

    @Test
    public void test6() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RedisFilterBoltRandomRegressionTest0.test6");
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt2 = org.apache.storm.redis.bolt.RedisRandomFixture.create(0, true);
        long long3 = org.apache.storm.redis.bolt.RedisRandomFixture.failed(redisFilterBolt2);
        long long4 = org.apache.storm.redis.bolt.RedisRandomFixture.acknowledged(redisFilterBolt2);
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt7 = org.apache.storm.redis.bolt.RedisRandomFixture.create(0, true);
        long long8 = org.apache.storm.redis.bolt.RedisRandomFixture.failed(redisFilterBolt7);
        org.apache.storm.tuple.Tuple tuple9 = org.apache.storm.redis.bolt.RedisRandomFixture.tuple();
        redisFilterBolt7.process(tuple9);
        redisFilterBolt2.process(tuple9);
        long long12 = org.apache.storm.redis.bolt.RedisRandomFixture.failed(redisFilterBolt2);
        org.junit.Assert.assertNotNull(redisFilterBolt2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 0L + "'", long3 == 0L);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 0L + "'", long4 == 0L);
        org.junit.Assert.assertNotNull(redisFilterBolt7);
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 0L + "'", long8 == 0L);
        org.junit.Assert.assertNotNull(tuple9);
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 0L + "'", long12 == 0L);
    }

    @Test
    public void test7() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RedisFilterBoltRandomRegressionTest0.test7");
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt2 = org.apache.storm.redis.bolt.RedisRandomFixture.create((int) (short) 0, true);
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt5 = org.apache.storm.redis.bolt.RedisRandomFixture.create(0, true);
        long long6 = org.apache.storm.redis.bolt.RedisRandomFixture.failed(redisFilterBolt5);
        long long7 = org.apache.storm.redis.bolt.RedisRandomFixture.emitted(redisFilterBolt5);
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt10 = org.apache.storm.redis.bolt.RedisRandomFixture.create(0, true);
        long long11 = org.apache.storm.redis.bolt.RedisRandomFixture.failed(redisFilterBolt10);
        long long12 = org.apache.storm.redis.bolt.RedisRandomFixture.acknowledged(redisFilterBolt10);
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt15 = org.apache.storm.redis.bolt.RedisRandomFixture.create(0, true);
        long long16 = org.apache.storm.redis.bolt.RedisRandomFixture.failed(redisFilterBolt15);
        org.apache.storm.tuple.Tuple tuple17 = org.apache.storm.redis.bolt.RedisRandomFixture.tuple();
        redisFilterBolt15.process(tuple17);
        redisFilterBolt10.process(tuple17);
        redisFilterBolt5.process(tuple17);
        redisFilterBolt2.process(tuple17);
        long long22 = org.apache.storm.redis.bolt.RedisRandomFixture.failed(redisFilterBolt2);
        org.junit.Assert.assertNotNull(redisFilterBolt2);
        org.junit.Assert.assertNotNull(redisFilterBolt5);
        org.junit.Assert.assertTrue("'" + long6 + "' != '" + 0L + "'", long6 == 0L);
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
        org.junit.Assert.assertNotNull(redisFilterBolt10);
        org.junit.Assert.assertTrue("'" + long11 + "' != '" + 0L + "'", long11 == 0L);
        org.junit.Assert.assertTrue("'" + long12 + "' != '" + 0L + "'", long12 == 0L);
        org.junit.Assert.assertNotNull(redisFilterBolt15);
        org.junit.Assert.assertTrue("'" + long16 + "' != '" + 0L + "'", long16 == 0L);
        org.junit.Assert.assertNotNull(tuple17);
        org.junit.Assert.assertTrue("'" + long22 + "' != '" + 0L + "'", long22 == 0L);
    }

    @Test
    public void test8() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RedisFilterBoltRandomRegressionTest0.test8");
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt2 = org.apache.storm.redis.bolt.RedisRandomFixture.create(0, true);
        long long3 = org.apache.storm.redis.bolt.RedisRandomFixture.failed(redisFilterBolt2);
        long long4 = org.apache.storm.redis.bolt.RedisRandomFixture.failed(redisFilterBolt2);
        long long5 = org.apache.storm.redis.bolt.RedisRandomFixture.emitted(redisFilterBolt2);
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt8 = org.apache.storm.redis.bolt.RedisRandomFixture.create(0, true);
        long long9 = org.apache.storm.redis.bolt.RedisRandomFixture.failed(redisFilterBolt8);
        org.apache.storm.tuple.Tuple tuple10 = org.apache.storm.redis.bolt.RedisRandomFixture.tuple();
        redisFilterBolt8.process(tuple10);
        redisFilterBolt2.process(tuple10);
        long long13 = org.apache.storm.redis.bolt.RedisRandomFixture.failed(redisFilterBolt2);
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt16 = org.apache.storm.redis.bolt.RedisRandomFixture.create(0, true);
        long long17 = org.apache.storm.redis.bolt.RedisRandomFixture.failed(redisFilterBolt16);
        long long18 = org.apache.storm.redis.bolt.RedisRandomFixture.acknowledged(redisFilterBolt16);
        org.apache.storm.redis.bolt.RedisFilterBolt redisFilterBolt21 = org.apache.storm.redis.bolt.RedisRandomFixture.create(0, true);
        long long22 = org.apache.storm.redis.bolt.RedisRandomFixture.failed(redisFilterBolt21);
        org.apache.storm.tuple.Tuple tuple23 = org.apache.storm.redis.bolt.RedisRandomFixture.tuple();
        redisFilterBolt21.process(tuple23);
        redisFilterBolt16.process(tuple23);
        redisFilterBolt2.process(tuple23);
        org.junit.Assert.assertNotNull(redisFilterBolt2);
        org.junit.Assert.assertTrue("'" + long3 + "' != '" + 0L + "'", long3 == 0L);
        org.junit.Assert.assertTrue("'" + long4 + "' != '" + 0L + "'", long4 == 0L);
        org.junit.Assert.assertTrue("'" + long5 + "' != '" + 0L + "'", long5 == 0L);
        org.junit.Assert.assertNotNull(redisFilterBolt8);
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 0L + "'", long9 == 0L);
        org.junit.Assert.assertNotNull(tuple10);
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + 0L + "'", long13 == 0L);
        org.junit.Assert.assertNotNull(redisFilterBolt16);
        org.junit.Assert.assertTrue("'" + long17 + "' != '" + 0L + "'", long17 == 0L);
        org.junit.Assert.assertTrue("'" + long18 + "' != '" + 0L + "'", long18 == 0L);
        org.junit.Assert.assertNotNull(redisFilterBolt21);
        org.junit.Assert.assertTrue("'" + long22 + "' != '" + 0L + "'", long22 == 0L);
        org.junit.Assert.assertNotNull(tuple23);
    }
}

