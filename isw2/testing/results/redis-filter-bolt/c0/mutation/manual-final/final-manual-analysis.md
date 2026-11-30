# RedisFilterBolt C0 - Final manual testing analysis

## Experimental baseline

Commit before T_MT implementation:
bc32b8fef7c43b9871dcb37943744506e308ed1a

Production variant: C0.
JaCoCo: 0.8.14.
PIT: 1.25.8.
JUnit mutation plugin: 1.2.3.
Mutators: DEFAULTS.

## Manual test evolution

| Metric | T_BB | T_BB + T_CF | T_BB + T_CF + T_MT |
|---|---:|---:|---:|
| Designed tests | 8 | 10 | 12 |
| Passed | 7 | 9 | 11 |
| Failed | 1 | 1 | 1 |
| Errors | 0 | 0 | 0 |
| Line Coverage | 71.11% | 82.22% | 86.67% |
| Branch Coverage | 61.90% | 71.43% | 76.19% |
| Active PIT tests | 7 | 9 | 11 |
| Generated mutants | 12 | 12 | 12 |
| Killed | 6 | 9 | 11 |
| Survived | 1 | 2 | 1 |
| No Coverage | 5 | 1 | 0 |
| Mutation Score | 50.00% | 75.00% | 91.67% |
| Test Strength | 85.71% | 81.82% | 91.67% |

## Mutation-based improvement

MT-01 checks forwarding of a tuple associated
with a positive HyperLogLog cardinality.

It kills the previously surviving conditional
removal mutant at line 112.

MT-02 verifies the ordered output schema
declared through the configured mapper.

It kills the previously uncovered method-call
removal mutant at line 146.

Both tests pass on the original production class.

Two additional mutants were killed.
No previously killed mutant was lost.

## Final coverage

Line: 39/45, 86.67%.
Branch: 16/21, 76.19%.

The combined manual suite improves both
initial adequacy metrics.

## Remaining mutant

One GEO conditional-removal mutant survives
at line 117.

Mutator: RemoveConditionalMutator_EQUAL_ELSE.
Instruction index: 122.
Block: 26.

The existing tests exercise the documented
single-member GEOPOS presence and absence cases.

The equivalence of the remaining mutant has
not been formally established.

It remains included in the mutation-score
denominator.

## Known anomaly

BB-08 continues to reproduce RFB-DEF-001.

All twelve canonical tests remain enabled.

BB-08 is excluded only from the isolated PIT
experiment because it already fails on C0.

The mutation scores therefore refer to the
passing experimental subsets.

## Conclusion

Manual functional testing revealed a reproduced
configuration-validation anomaly.

Control-flow analysis improved structural
adequacy and detected three additional mutants.

Mutation-based test generation detected two
further mutants.

No additional anomaly was observed on C0.

All generated mutants are now exercised.
Eleven of twelve are killed.

These results do not establish complete
functional correctness.

## Course reference

Lezione2-Panoramica-ST, slide 18, points 4.a-4.b.
