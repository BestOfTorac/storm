# RFB-BB-05 - SET without additional key

## Objective

Verify that a standalone RedisFilterBolt rejects
a SET configuration without an additional key.

## Course methodology

De Angelis:
- Lezione2-Panoramica-ST, page 17.
- Lezione20-23-26-TestGeneration-ST, pages 29-35.
- Lezione20-23-26-TestGeneration-ST, page 63.

Category Partition is applied to the configuration
domain of the constructor.

## Categories and choices

Category: additional key.

- Ordinary valid key.
- Null reference.
- Empty string.
- Other potentially invalid strings.

Category: Redis environment.

- Standalone.
- Cluster.

Selected combination:
Standalone, SET, null additional key.

## Test input

| Parameter | Value |
|---|---|
| Constructor | Standalone |
| Redis data type | SET |
| Additional key | null |
| JedisPoolConfig | Mock instance |
| RedisFilterMapper | Mock instance |

## Selection rationale

The public RedisFilterBolt Javadoc explicitly
requires an additional key when using SET.

Without this parameter, the configuration does
not identify the Redis set to be queried.

Null is selected because it represents the
absence of a required configuration parameter.

The test targets incorrect acceptance of an
incomplete configuration.

## Other combinations

A valid set name will be considered when studying
the functional SET filtering behavior.

The empty string is not automatically classified
as invalid: this requires a documented constraint.

Other invalid strings must be identified from
actual domain restrictions.

The cluster constructor is considered separately.
The C0 implementation does not contain the same
explicit validation in that constructor.

These combinations are not declared equivalent
without further analysis.

## Boundary Value Analysis

Numerical BVA is not applicable.

Null represents a distinct semantic choice,
not a numerical boundary.

## Expected outcome

Construction must be rejected.

Concrete oracle:
IllegalArgumentException.

## Oracle sources

Primary source:

RedisFilterBolt public class Javadoc:
SET requires an additional key.

Secondary source:

RedisFilterBolt C0 standalone constructor:
the missing additional key is rejected through
IllegalArgumentException.

## Classification

Functional robustness test.

The input selection is based on the public
functional constraint.

The concrete exception oracle is inferred from C0
because the public documentation does not specify
the exact exception type.

This inference is disclosed according to
Lezione2-Panoramica-ST, page 17.

## Test isolation

Mockito supplies the configuration and mapper.

The actual RedisDataTypeDescription and the actual
RedisFilterBolt constructor are executed.

No Redis connection, tuple, collector or spy
is needed to verify this configuration constraint.

## Assertion rationale

The test checks the exception type.

It does not check the exact exception message,
because the message is not part of the documented
functional requirement.

## Limitations

This test addresses only the standalone constructor
with SET and a null additional key.

It does not validate other Redis data types,
cluster behavior or Redis communication.

## Execution evidence

results/redis-filter-bolt/c0/black-box/T_BB-05-tests.txt
## Fixture revision

The original configuration mock was replaced
with a real configuration object built through
the public Builder API.

The mapper remains mocked.

This revision removes the configuration mock
as a potential confounding factor.

The original assertion is unchanged.

Revised execution evidence:
results/redis-filter-bolt/c0/black-box/T_BB-08-revised-tests.xml

The exact rejection timing and exception type
are consistency expectations, not explicit
public contractual guarantees.
