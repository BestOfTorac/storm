# RedisFilterBolt C0 - Initial T_BB adequacy

## Experimental configuration

Baseline commit:
60b7c8331772481f9418247cd320744e18c9a9d0

Execution date: 2026-11-30.

Tool: JaCoCo 0.8.14.
Suite: T_BB.
Target: RedisFilterBolt.
Production source unchanged.

## Test execution

Tests: 8
Passed: 7
Failed: 1
Errors: 0
Skipped: 0

BB-08 reproduces RFB-DEF-001.

The failing test remained enabled.

The temporary Maven property
maven.test.failure.ignore=true
allowed coverage report generation.

Build completion does not imply test success.

## Primary adequacy metrics

| Metric | Covered | Missed | Total | Percentage |
|---|---:|---:|---:|---:|
| Line | 32 | 13 | 45 | 71.11% |
| Branch | 13 | 8 | 21 | 61.90% |

## Supplementary metrics

| Metric | Covered | Total | Percentage |
|---|---:|---:|---:|
| Instruction | 120 | 170 | 70.59% |
| Method | 3 | 4 | 75.00% |
| Complexity | 9 | 17 | 52.94% |

## Interpretation

Both constructors achieve full line coverage.

Nevertheless, the configuration-validation
inconsistency remains observable.

Coverage does not establish correctness.

The process method achieves 62.07% line
coverage and 52.94% branch coverage.

The recorded structural evidence will guide
subsequent Control Flow test design.

## Comparison protocol

The subsequent augmented manual suite will
be evaluated against the same production
baseline using the same coverage tool.

Absolute counters and percentage-point
differences will be reported.
