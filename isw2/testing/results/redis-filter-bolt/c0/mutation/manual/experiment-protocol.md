# RedisFilterBolt C0 - Manual mutation analysis

Baseline commit: cafc777569c1dc23803e70c01ecdb3dbadb66bdf

PIT: 1.25.8
JUnit plugin: 1.2.3
Mutators: DEFAULTS
Threads: 1
Target class: org.apache.storm.redis.bolt.RedisFilterBolt

Experiment A: seven passing T_BB tests.
Experiment B: nine passing T_BB and T_CF tests.

BB-08 is excluded only from an isolated test copy
because it already fails on C0.

The canonical test suite remains unchanged.

Preflight: nine passing tests, one intentional skip.

Mutation identities are compared between experiments.

MS = KILLED / TOTAL.
TS = KILLED / (TOTAL - NO_COVERAGE).

Other mutation statuses are reported separately.
No equivalent-mutant adjustment is applied.
