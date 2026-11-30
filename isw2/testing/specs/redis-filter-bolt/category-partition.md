# RedisFilterBolt - Category Partition

## Objective

Design meaningful functional test cases capable
of detecting defects in RedisFilterBolt.

The selection is based on functional semantics,
equivalence classes, boundary values where
applicable and explicit fault hypotheses.

Passing tests do not establish software correctness.

## Functional responsibilities

RedisFilterBolt queries Redis using an identifier
extracted from an input tuple.

The filtering decision depends on the configured
Redis data type and the corresponding lookup
semantics.

Configuration validity and tuple-processing
outcomes are also considered.

## Categories and choices

| Category | Choices |
|---|---|
| Redis data type | STRING, SET, HASH, SORTED_SET, HYPER_LOG_LOG, GEO, unsupported type |
| Deployment environment | Standalone, Cluster |
| Additional key | Ordinary string, empty string, null |
| Extracted identifier | Ordinary string, empty string, null |
| Lookup result | Presence, absence, dependency error |
| SORTED_SET rank | Zero, positive, null |
| GEO response | Existing coordinate, null member |
| Membership in configured SET | Present, absent |
| Membership in another SET | Present, absent |
| Independent key existence | Present, absent |

## Semantic constraints

The admissibility of combinations depends on
the Redis data type and public contracts.

For SORTED_SET, rank zero is valid.

For GEO, a non-empty response may contain
a null element representing a missing member.

For SET, membership is independent of the
existence of a separate Redis key.

A null SET name represents a missing mandatory
configuration parameter.

An empty string and null are distinct choices
in Redis command construction.

## Selected test frames

| ID | Selected scenario | Fault hypothesis |
|---|---|---|
| BB-01 | SORTED_SET, rank zero | Off-by-one error |
| BB-02 | SORTED_SET, null rank | Incorrect absence handling |
| BB-03 | GEO, list containing null | Incorrect presence detection |
| BB-04 | GEO, valid coordinate | Incorrect rejection of an existing member |
| BB-05 | Standalone SET, null additional key | Missing configuration validation |
| BB-06 | Target membership absent, unrelated membership and key present | Incorrect forwarding predicate |
| BB-07 | Target membership present, unrelated membership and key absent | Incorrect rejection predicate |
| BB-08 | Cluster SET, null additional key | Inconsistent configuration validation |

## Boundary Value Analysis

BB-01 exercises the minimum valid rank, zero.

BB-02 exercises the distinct absent-member
equivalence class.

BB-03 and BB-04 distinguish semantic presence
from absence without using list length as
the only indicator.

SET membership choices are boolean properties
and do not imply numerical boundary analysis.

## SET combination strategy

BB-06 and BB-07 deliberately oppose target
membership to unrelated membership and key
existence.

The detailed combination matrix and selection
rationale are recorded in the individual
specifications.

Both choices of these three binary categories
are represented.

Complete multidimensional coverage is not claimed.

## Configuration robustness

BB-05 and BB-08 investigate the same missing
mandatory parameter under different deployment
environments.

The exact exception type and rejection timing
are consistency expectations inferred from the
standalone behavior.

RFB-DEF-001 documents the reproduced validation
anomaly and its oracle limitations.

## Experimental evidence

Real configuration objects reproduce the
constructor inconsistency.

Jedis 7.5.2 rejects a null SET name during
command construction.

The full runtime impact remains unverified.

See:
defects/redis-filter-bolt/RFB-DEF-001.md

## Oracle policy

Functional contracts and observable behavior
are preferred.

Implementation-derived expectations are disclosed
when necessary.

Dependency simulation must preserve the relevant
semantics of the selected experimental scenarios.

## Course references

Lezione2-Panoramica-ST:
pages 17-18 and 20.

Lezione20-23-26-TestGeneration-ST:
pages 29-35 and 44-45.
