# RedisFilterBolt C0 - Manual reliability estimate

## Baseline

Commit: eae0969933f513fe1c83f022d74206d190bc915c

Evidence: canonical final manual test reports.

No additional test execution was necessary.

## Operational profile

The uniform operational profile assigns
probability 1/12 to each designed test.

The evaluated suite includes:

- T_BB: 8 tests.
- T_CF: 2 tests.
- T_MT: 2 tests.

All twelve canonical tests are considered.

BB-08 is included despite its known failure.

The isolated PIT subset is not used.

## Results

Total tests: 12.
Passed: 11.
Failed: 1.
Errors: 0.
Skipped: 0.

R_hat = sum(p_i * success_i)
      = 11/12
      = 0.9166666667

Q_hat = 1 - R_hat
      = 1/12
      = 0.0833333333

Reliability: 91.67%.
Unreliability: 8.33%.

## Failure interpretation

BB-08 reproduces RFB-DEF-001.

The observed anomaly concerns inconsistent
validation between standalone and cluster
configurations.

The failing configuration violates a
documented precondition.

## Interpretation and limitations

The estimate is conditional on the selected
test scenarios and their uniform probabilities.

The operational profile is experimental,
not derived from production usage.

The estimate includes robustness scenarios
and simulated dependency behavior.

It must not be interpreted as a production
failure probability or field reliability.

This is the estimate for the final manual
suite. Automatically generated test suites
will be evaluated separately and the scope
of the final course-level estimate reviewed.

## Course reference

Lezione2-Panoramica-ST, slide 18, point 4.c.
