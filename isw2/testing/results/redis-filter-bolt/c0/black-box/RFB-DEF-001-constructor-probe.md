# Real configuration experiment

Observed on 2026-11-30 at 10:52 CET.

A - Standalone, valid key : ACCEPTED
B - Standalone, null key : REJECTED - IllegalArgumentException
C - Cluster, valid key : ACCEPTED
D - Cluster, null key : ACCEPTED

Real configuration objects were constructed using
JedisPoolConfig.Builder and JedisClusterConfig.Builder.

The mapper remained mocked.

This was an observational experiment, not an
additional test counted in T_BB.
