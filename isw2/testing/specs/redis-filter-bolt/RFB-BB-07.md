# RFB-BB-07 - Existing SET member without independent key

## Fault hypothesis

The bolt incorrectly requires an independent
Redis key to exist before forwarding a SET member.

## Selected combination

Independent key exists: false.
SET membership: true.

## Selection rationale

SET membership does not require an independent key.

This complementary case detects incorrect dependence
on key existence or unconditional SET filtering.

## Expected outcome

- Emit the original tuple values exactly once.
- Anchor the emission to the input tuple.
- Exactly one acknowledgement.
- No failure or error reporting.
## Testing technique

Category Partition with multidimensional combinations.

## Categories

1. Independent Redis key existence.
2. Membership in the configured SET.

Both categories have true and false choices.

## Combination matrix

| Key exists | Member exists | Expected | Selection |
|---|---|---|---|
| true | true | Forward | Not selected |
| true | false | Discard | BB-06 |
| false | true | Forward | BB-07 |
| false | false | Discard | Not selected |

The selected combinations distinguish membership
from independent key existence.

The other two combinations are feasible but would
not expose a substitution of membership with
independent key existence through the output.

Complete combination coverage is not claimed.

## Fixed input

| Parameter | Value |
|---|---|
| Redis type | SET |
| Environment | Standalone |
| Additional key | ordini-monitorati |
| Member | ordine-12 |
| Tuple | ["ordine-12", 3] |

The set name differs from the member identifier.

The second payload value verifies preservation
of the original tuple during forwarding.

## Boundary Value Analysis

Not applicable to the boolean semantic choices.

## Oracle sources

Redis SISMEMBER:
https://redis.io/docs/latest/commands/sismember/

Redis EXISTS:
https://redis.io/docs/latest/commands/exists/

RedisFilterBolt public Javadoc.

Storm acknowledgement documentation:
https://storm.apache.org/releases/3.0.0/Guaranteeing-message-processing.html

Acknowledgement and anchoring details are
confirmed by the C0 implementation.

## Isolation

Mockito simulates the Redis container, mapper,
tuple and collector.

The real RedisFilterBolt.process method executes.

The membership query is verified explicitly
to prevent false positives caused by default
Mockito return values.

## Limitations

No actual Redis server or Storm topology is tested.

## Execution evidence

results/redis-filter-bolt/c0/black-box/T_BB-07-tests.txt