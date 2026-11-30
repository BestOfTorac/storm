# RFB-DEF-001 - Inconsistent SET configuration validation

## Classification

Reproduced robustness and validation anomaly.

Not counted as a confirmed functional defect
under valid-input preconditions.

## Affected class

Apache Storm 3.0.0 - C0
org.apache.storm.redis.bolt.RedisFilterBolt

## Fault hypothesis

The cluster constructor omits the validation
of the mandatory SET additional key.

## Detection

Category Partition:
deployment environment and additional-key presence.

Related cases: RFB-BB-05 and RFB-BB-08.

The fault hypothesis was informed by source inspection.

## Observed constructor behavior

Standalone, valid key: accepted.
Standalone, null key: rejected.
Cluster, valid key: accepted.
Cluster, null key: accepted.

The inconsistency was reproduced using real
configuration objects.

## Dependency experiment

Actual dependency: Jedis 7.5.2.

Valid key: command created.
Null key: NullPointerException.
Empty key: command created.

Exception origin:
CommandArguments.key, line 134.
CommandObjects.sismember, line 1460.

No exception was simulated.

## Root cause

The standalone constructor validates the
mandatory SET additional key.

The cluster constructor lacks this check.

## Potential operational impact

The invalid configuration can propagate to
RedisFilterBolt.process and subsequently to Jedis.

Source inspection indicates that the processing
exception would be reported and the tuple failed.

The complete runtime path has not been executed
against a live Redis Cluster.

## Oracle limitations

The SET additional key is a documented requirement.

However, immediate rejection and the exact
IllegalArgumentException type are not explicitly
guaranteed by the public contract.

The oracle is based on validation consistency.

## Evidence

Original and revised T_BB-08 reports.

RFB-DEF-001-constructor-probe.md
RFB-DEF-001-jedis-probe.txt
RFB-DEF-001-jedis-probe.java.txt

All located under:
results/redis-filter-bolt/c0/black-box/

## Revised execution

Tests: 8
Passed: 7
Failures: 1
Errors: 0
Skipped: 0

## Policy

C0 remains unchanged.

BB-08 remains active.

The anomaly must be distinguished from confirmed
functional defects in subsequent reporting.
