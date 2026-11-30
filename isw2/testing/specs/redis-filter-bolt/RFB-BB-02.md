# RFB-BB-02 - Missing sorted-set member

## Objective

Verify that a tuple associated with a missing sorted-set
member is discarded without reporting a processing failure.

## Testing technique

Black-box testing through Category Partition.

## Category and partitions

Category: sorted-set member existence and rank.

- Member present: non-negative rank.
- Member absent: null rank.

Selected partition: member absent.

Null represents absence, not a numerical boundary.

## Test input

| Parameter | Value |
|---|---|
| Redis data type | SORTED_SET |
| Redis environment | Standalone |
| Additional key | ordini-monitorati |
| Input tuple | ["ordine-12", 3] |
| Extracted member | ordine-12 |
| Redis response | null |

## Selection rationale

All inputs are identical to RFB-BB-01, except for the
Redis response.

This isolates member existence as the condition
determining the filtering decision.

The null response represents the missing-member
partition according to the Redis ZRANK contract.

This case complements the minimum valid rank tested
in RFB-BB-01.

It targets the following potential defects:

- Unconditional tuple forwarding.
- Treating member absence as a processing error.
- Missing acknowledgement after normal filtering.

## Expected outcome and oracle

- No tuple emission.
- Exactly one acknowledgement of the input tuple.
- No failure or error reporting.

## Oracle sources

Redis ZRANK documentation:
https://redis.io/docs/latest/commands/zrank/

RedisFilterBolt public class Javadoc.

Storm message-processing documentation:
https://storm.apache.org/releases/3.0.0/Guaranteeing-message-processing.html

The C0 implementation confirms acknowledgement
after normal filtering.

## Test isolation

Mockito simulates the external dependencies.

The actual RedisFilterBolt.process() method is executed.

The Redis query is explicitly verified because Mockito
returns null by default for unstubbed object-returning
methods. An incorrect query might otherwise satisfy
the filtering oracle accidentally.

## Limitations

This test does not verify real Redis communication,
other Redis data types or the full Storm lifecycle.

## Execution evidence

results/redis-filter-bolt/c0/black-box/T_BB-sorted-set.txt