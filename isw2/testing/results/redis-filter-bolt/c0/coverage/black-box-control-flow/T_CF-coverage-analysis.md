# RedisFilterBolt C0 - Control Flow adequacy improvement

## Objective

Improve the adequacy of the manual functional
test suite through structural analysis.

The selected scenarios target plausible faults
in previously unexercised execution paths.

## Methodology

The initial T_BB suite was evaluated using
JaCoCo 0.8.14.

The structural evidence and original source
guided the design of two additional manual tests.

This activity is manual coverage-guided test
improvement, not automatic test generation.

The operational metrics are JaCoCo Line Coverage
and Branch Coverage.

Line Coverage is not strictly equivalent to
Statement Coverage.

JaCoCo counts individual covered branches.
This differs from criteria based on fully
covered decision points.

Exception handling is not counted as an
additional branch by JaCoCo.

## Selected structural scenarios

### RFB-CF-01

HASH lookup with a WRONGTYPE dependency error.

Structural objective:
exercise the HASH lookup and exceptional flow.

Fault hypothesis:
incorrect acknowledgement or missing failure
and error reporting after an unsuccessful lookup.

Oracle:
Storm message-processing semantics and the
exception-handling behavior of C0.

Result: PASS.

The hypothesized fault was not observed.

### RFB-CF-02

Existing HyperLogLog with zero cardinality.

Structural objective:
exercise the false outcome of the cardinality
decision at a meaningful boundary value.

Fault hypothesis:
confusion between key existence and nonzero
cardinality, or an incorrect comparison operator.

Oracle:
Redis command semantics and the filtering
predicate inferred from C0.

Result: PASS.

The hypothesized fault was not observed.

No complete boundary-value or condition
coverage claim is made.

## Experimental configuration

Production variant: C0.
JaCoCo version: 0.8.14.
Execution date: 2026-11-30.

T_BB baseline commit:
60b7c8331772481f9418247cd320744e18c9a9d0

The original T_BB suite remains unchanged.

Redis dependency behavior is simulated.
No live Redis deployment is involved.

## Test outcomes

| Suite | Tests | Passed | Failed | Errors | Skipped |
|---|---:|---:|---:|---:|---:|
| T_BB | 8 | 7 | 1 | 0 | 0 |
| T_CF | 2 | 2 | 0 | 0 | 0 |
| Combined | 10 | 9 | 1 | 0 | 0 |

BB-08 reproduces RFB-DEF-001.

No additional anomaly was observed.

The known failing test remained enabled.

The Maven test-failure-ignore property allowed
coverage report generation.

## Adequacy comparison

| Metric | Before | After | Delta percentage points |
|---|---:|---:|---:|
| Line | 32/45 (71.11%) | 37/45 (82.22%) | +11.11 |
| Branch | 13/21 (61.90%) | 15/21 (71.43%) | +9.52 |

Differences are calculated from the unrounded
coverage ratios.

## Interpretation

Both selected adequacy metrics improved.

Five additional executable lines and two
additional branches were covered.

The improvement is associated with meaningful
fault hypotheses concerning exceptional
processing and boundary decisions.

Coverage improvement does not establish
software correctness or fault-detection
effectiveness on its own.

Mutation testing will provide additional
experimental evidence of test effectiveness.

## Course reference

Lezione2-Panoramica-ST, slides 17-18:
manual test adequacy and improvement.
