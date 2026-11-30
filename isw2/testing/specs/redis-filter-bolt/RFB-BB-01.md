# RFB-BB-01 - Minimum valid sorted-set rank

## Objective

Verify that a tuple associated with the first member
of a Redis sorted set is forwarded correctly.

## Testing technique

Black-box testing through Category Partition
and Boundary Value Analysis.

## Category and partitions

Category: sorted-set member existence and rank.

- Member absent: null rank.
- Member present: non-negative rank.

Selected partition: member present.
Selected boundary: rank 0.

## Test input

| Parameter | Value |
|---|---|
| Redis data type | SORTED_SET |
| Redis environment | Standalone |
| Additional key | ordini-monitorati |
| Input tuple | ["ordine-12", 3] |
| Extracted member | ordine-12 |
| Redis response | 0L |

## Selection rationale

Rank 0 is the smallest valid rank.

A defective implementation could incorrectly
interpret zero as an absent member.

An ordinary positive rank, such as 5,
would not necessarily expose this defect.

Negative ranks are outside the valid result domain.

The null-rank partition will be addressed separately.

The tuple contains two values to verify that
the original payload is preserved during forwarding,
rather than forwarding only the extracted key.

The order identifier and quantity are ordinary
representative values, not boundary values.

## Expected outcome and oracle

- Emit the original tuple values exactly once.
- Anchor the emission to the input tuple.
- Acknowledge the input tuple exactly once.
- No additional collector interactions.

## Oracle sources

Redis ZRANK documentation:
https://redis.io/docs/latest/commands/zrank/

RedisFilterBolt public class Javadoc:
A matching input tuple is forwarded to the default stream.

Storm message-processing documentation:
https://storm.apache.org/releases/3.0.0/Guaranteeing-message-processing.html

The C0 implementation confirms the anchoring
and acknowledgement behavior.

## Test isolation

Mockito simulates the tuple, mapper, Redis container
and output collector.

A spy supplies the simulated Redis container
through getInstance().

The inherited collector is initialized directly.

The actual RedisFilterBolt.process() method is executed.
No Redis server or Storm topology is required.

The test does not inspect private fields or local variables.

## Limitations

This test does not verify network communication,
Redis itself, the complete Storm lifecycle,
or other Redis data types.

The internal dependency-injection seam is used
for isolation, not to derive the filtering oracle.

## Status

Designed and implemented.
Execution evidence is stored separately.