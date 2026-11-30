# RedisFilterBolt - Test design review

## Selection objective

Improve the ability of manual functional tests
to detect plausible software defects.

## Review decisions

| Case | Decision | Rationale |
|---|---|---|
| BB-01 | Retain | Minimum valid rank and off-by-one risk |
| BB-02 | Retain | Missing member and null handling |
| BB-03 | Retain | Semantic absence in a non-empty list |
| BB-04 | Refine input | Documented valid GEOPOS response |
| BB-05 | Retain | Configuration robustness |
| BB-06 | Improve fixture | Incorrect forwarding from unrelated Redis state |
| BB-07 | Improve fixture | Incorrect rejection despite valid membership |
| BB-08 | Retain | Reproduced configuration-validation anomaly |

## Methodology

Equivalence classes are defined from functional
semantics and dependency contracts.

Boundary Value Analysis is applied where meaningful.

Selected combinations are justified by their
ability to distinguish correct behavior from
plausible faulty implementations.

## Oracle review

Collector behavior is the principal functional
oracle for BB-06 and BB-07.

BB-08 retains its inferred consistency oracle,
with its contractual limitations explicitly
documented in RFB-DEF-001.

## Evidence preservation

Previous results remain unchanged.

Revised experimental results are stored separately.

Production source code is unchanged.
