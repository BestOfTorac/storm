# RedisFilterBolt C0 - Randoop generation protocol

Baseline commit: 1056e5ad022ba160202c8a00f67ab4194f00bf9b

Randoop: 4.3.4.
Seed: 20260820.
Time limit: 30 seconds.

Initial generation:
5 tests, predominantly invalid initialization contexts.

Configured generation:
8 tests, but no operational filtering calls.

Operational generation:
6 tests using an initialized test fixture.

Final calibration:
Output limit 16, yielding exactly 8 tests.

The fixture supplies standalone bolt configurations,
simulated Redis responses, tuple objects, output
declarers and collector observation methods.

The production class remains unchanged.

The actual test sequences and regression assertions
are generated automatically by Randoop.

No manual test oracle is supplied.

The final suite was selected by test count,
before measuring coverage or mutation score.

No generated source has been edited.

The generation history is preserved.

The final suite exercises STRING and SET with
positive simulated Redis responses only.

It contains 26 direct process calls and four
declareOutputFields calls.

Several assertions concern initial collector state
rather than the effects of tuple processing.

The fixture bypasses normal Storm preparation
and does not establish a real Redis connection.

Raw generation arguments are archived as evidence
and contain machine-specific paths.

Course reference:
Lezione2-Panoramica-ST, slides 17, 18 and 20.
