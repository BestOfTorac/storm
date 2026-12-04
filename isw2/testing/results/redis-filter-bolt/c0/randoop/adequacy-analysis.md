# RedisFilterBolt C0 - Randoop adequacy analysis

Generator: Randoop 4.3.4.
Seed: 20260820.
Output limit: 16.
Generated tests: 8.

## Results

| Metric | T_RND | T_BB | Manual final |
|---|---:|---:|---:|
| Tests | 8 | 8 | 12 |
| Passed | 8 | 7 | 11 |
| Failed | 0 | 1 | 1 |
| Line Coverage | 48.89% | 71.11% | 86.67% |
| Branch Coverage | 28.57% | 61.90% | 76.19% |
| PIT active tests | 8 | 7 | 11 |
| Killed | 3 | 6 | 11 |
| Survived | 2 | 1 | 1 |
| No Coverage | 7 | 5 | 0 |
| Mutation Score | 25% | 50% | 91.67% |
| Test Strength | 60% | 85.71% | 91.67% |

## Interpretation

The generated suite exercises STRING and SET with
positive simulated Redis responses.

The 26 process calls do not represent 26 distinct
functional scenarios.

The automatically generated oracles detect mutations
affecting forwarding, acknowledgement and output
field declaration.

Two constructor-validation mutants survive.
Seven mutants are not reached.

The fixture supplies a non-null additional key,
restricting constructor-validation exploration.

The manual fixture provides simulated dependencies
and observations, not expected-result assertions.

The original generated tests are unchanged.

The selected population was calibrated by test count
without coverage or mutation feedback.

BB-08 remains active in the canonical manual suite
but was excluded from the manual PIT experiments.

The random suite has lower structural adequacy
and mutation detection than the manual suites.

The uniform-profile success estimate is 8/8.
It is not a production reliability estimate.

Course reference:
Lezione2-Panoramica-ST, slides 17, 18 and 20.