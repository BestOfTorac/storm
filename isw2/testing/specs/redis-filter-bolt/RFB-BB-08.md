# RFB-BB-08 - Cluster SET without additional key

## Objective

Investigate a potential defect in configuration
validation across Redis deployment environments.

## Course methodology

- Lezione2-Panoramica-ST, pages 17-18 and 20.
- Lezione20-23-26-TestGeneration-ST, pages 30-35.
- Lezione20-23-26-TestGeneration-ST, page 63.

## Technique

Functional robustness and consistency testing
through Category Partition.

The selection is also informed by source inspection.

## Categories and combinations

| Environment | Additional key | Selection |
|---|---|---|
| Standalone | Valid | BB-06/07 |
| Standalone | Null | BB-05 |
| Cluster | Valid | Deferred |
| Cluster | Null | BB-08 |

## Selected input

| Parameter | Value |
|---|---|
| Environment | Cluster |
| Redis type | SET |
| Additional key | null |
| Configuration | Mock JedisClusterConfig |
| Mapper | Mock RedisFilterMapper |

## Selection rationale

The public RedisFilterBolt Javadoc requires an
additional key for SET without distinguishing
between deployment environments.

Without that parameter, the configuration does
not identify the set to query.

BB-05 establishes that the standalone constructor
rejects this configuration.

BB-08 changes only the deployment environment
and investigates validation consistency.

Source inspection reveals that the cluster
constructor does not perform the same explicit
validation.

## Fault hypothesis

The cluster constructor may accept a configuration
that cannot identify the required Redis set.

This could postpone detection of the invalid
configuration until tuple processing.

## Oracle

Expected under the consistency hypothesis:
IllegalArgumentException during construction.

The mandatory additional key is documented
in the public class Javadoc.

The precise rejection timing and exception type
are inferred from standalone behavior.

They are not explicitly guaranteed by the Javadoc.

A failure demonstrates inconsistency with the
hypothesis. Downstream analysis is required
before confirming a functional defect.

## Boundary analysis

Null represents a missing mandatory parameter,
not a numerical boundary.

## Isolation

Mockito supplies the configuration and mapper.

The real RedisDataTypeDescription and the real
RedisFilterBolt constructor are executed.

No Redis server is required.

## Result policy

Preserve failures and investigate their causes.

Do not change C0 or weaken the oracle merely
to obtain a passing test.

## Execution evidence

results/redis-filter-bolt/c0/black-box/T_BB-08-tests.txt
results/redis-filter-bolt/c0/black-box/T_BB-08-tests.xml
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
