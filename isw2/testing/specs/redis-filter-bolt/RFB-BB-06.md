# RFB-BB-06 - Member exists outside the configured SET

## Fault hypothesis

The bolt may incorrectly forward tuples based on
independent key existence or membership in an
unrelated Redis SET.

## Redis state

ordini-monitorati = {ordine-25}

ordini-completati = {ordine-12}

Independent string key ordine-12 exists.

## Selected combination

A = No, B = Yes, C = Yes.

## Expected result

- No emission.
- Exactly one acknowledgement.
- No failure.
- No error reporting.

## Defect-detection rationale

The selected input distinguishes membership in
the configured SET from unrelated Redis state.

## Functional requirement

Forward a tuple when its extracted identifier
belongs to the SET identified by additionalKey.

Independent key existence and membership in
another SET must not determine the outcome.

## Category Partition

| Category | Choices |
|---|---|
| A: Membership in configured SET | Present, absent |
| B: Membership in another SET | Present, absent |
| C: Independent string key existence | Present, absent |

## Combination matrix

| A | B | C | Expected | Selected case |
|---|---|---|---|---|
| No | No | No | Discard | - |
| No | No | Yes | Discard | - |
| No | Yes | No | Discard | - |
| No | Yes | Yes | Discard | BB-06 |
| Yes | No | No | Forward | BB-07 |
| Yes | No | Yes | Forward | - |
| Yes | Yes | No | Forward | - |
| Yes | Yes | Yes | Forward | - |

## Selection rationale

The selected combinations deliberately oppose
membership in the configured SET to the other
two properties.

This makes incorrect filtering predicates
observable through the collector.

Both choices of each of the three categories
are represented.

Complete multidimensional combination coverage
is not claimed.

## Fixed inputs

- Redis type: SET.
- Deployment: standalone.
- Configured SET: ordini-monitorati.
- Other SET: ordini-completati.
- Extracted identifier: ordine-12.
- Tuple payload: ["ordine-12", 3].
- Real JedisPoolConfig object.

## Boundary Value Analysis

Not applicable to the boolean semantic choices.

## Test fixture

The Redis test double models a coherent state
containing sets and independent string keys.

EXISTS checks independent key existence.

SISMEMBER evaluates membership in the requested
SET and models WRONGTYPE for string keys.

Operations outside the modeled interface produce
an explicit fixture error instead of silently
returning a Mockito default value.

Such an error requires fixture analysis before
being classified as a production defect.

The actual RedisFilterBolt.process method executes.

## Oracle

The primary oracle observes collector behavior,
including emission, acknowledgement, failure
and error reporting.

The exact internal Redis call sequence is not
part of the oracle.

Acknowledgement and anchoring expectations are
supported by Storm semantics and C0 inspection.

## References

RedisFilterBolt public Javadoc.

https://redis.io/docs/latest/commands/sismember/
https://redis.io/docs/latest/commands/exists/

## Experimental context

Redis operations are simulated by a limited
state-based test double.

No Redis network connection is involved.

## Execution evidence

Original:
results/redis-filter-bolt/c0/black-box/T_BB-07-tests.xml

Revised:
results/redis-filter-bolt/c0/black-box/T_BB-design-revision.xml
