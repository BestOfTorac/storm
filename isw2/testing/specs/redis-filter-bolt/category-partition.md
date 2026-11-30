# RedisFilterBolt - Category Partition

## Status

Incremental design document.
The analysis is not yet complete.

## Objective

Detect software defects through systematic
selection of meaningful functional scenarios.

Passing tests do not demonstrate correctness.

## Course references

- Lezione2-Panoramica-ST, pages 17-20.
- Lezione20-23-26-TestGeneration-ST, pages 29-35.
- Lezione20-23-26-TestGeneration-ST, pages 44-45.
- Lezione20-23-26-TestGeneration-ST, page 63.

## Categories

| Category | Choices |
|---|---|
| Redis type | STRING, SET, HASH, SORTED_SET, HYPER_LOG_LOG, GEO, LIST |
| Deployment | Standalone, Cluster |
| Additional key | Valid name, null, empty string |
| Extracted identifier | Ordinary value, null, empty string |
| Lookup outcome | Match, no match, dependency failure |
| Tuple payload | Multiple values, other valid or malformed payloads |
| Output schema | Fields supplied by the mapper |

The admissibility of combinations depends on
the configured Redis type and public contracts.

Null data type is an additional robustness candidate.

## Functional partitions and selected cases

| Type | Partitions | Selected cases |
|---|---|---|
| STRING | Existing or missing key | Pending |
| SET | Existing or missing member | BB-06, BB-07 |
| HASH | Existing or missing field | Pending |
| SORTED_SET | Valid or null rank | BB-01, BB-02 |
| HYPER_LOG_LOG | Zero or positive cardinality | Pending |
| GEO | Present or missing coordinate | BB-03, BB-04 |
| LIST | Unsupported type | Pending |

## Configuration

BB-05 investigates a missing additional key
for SET in standalone mode.

Cluster validation remains a fault hypothesis.

## Boundary analysis

- SORTED_SET: rank zero is the minimum valid rank.
- GEO: semantic presence, not coordinate magnitude.
- SET: boolean membership, no numerical boundary.
- HYPER_LOG_LOG: zero and one are candidate boundaries.

## Combination strategy

SORTED_SET and GEO vary the lookup result while
keeping other inputs fixed.

SET combines membership and independent key
existence, selecting opposite truth values
to distinguish their semantics.

Complete Cartesian-product coverage is not claimed.

## Remaining responsibilities

- Configuration consistency.
- Dependency error handling.
- Output field declaration.
- Remaining Redis data types.

## Limitations

The original class is tested with mocked dependencies.

Public contracts are preferred for oracle definition.
Implementation-derived expectations are disclosed
in individual specifications.

The analysis remains open.