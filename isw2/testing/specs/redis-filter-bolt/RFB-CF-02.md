# RFB-CF-02 - Existing empty HyperLogLog

## Generation technique

Control Flow Testing with boundary-value selection.

## Structural target

RedisFilterBolt.process, lines 112-113.

Decision:
pfcount(key) > 0

Selected outcome: false at the decision boundary.

## Fault hypothesis

The implementation may confuse Redis key existence
with the presence of elements.

An incorrect comparison such as >= 0 could also
cause an empty structure to pass the filter.

## Input

Data type: HYPER_LOG_LOG.
Additional key: null.
Extracted identifier: visite-utente-12.

The HyperLogLog exists but contains no elements.

EXISTS returns true.
PFCOUNT returns 0.

## Feasibility

Redis supports creating an empty HyperLogLog
through PFADD without any elements.

Example:
PFADD visite-utente-12

The existing empty structure has cardinality zero.

## Expected result

- No emission.
- Exactly one acknowledgement.
- No failure.
- No error reporting.

## Selection rationale

The value zero lies on the boundary of the
cardinality-based decision.

Existence and nonzero cardinality are deliberately
distinguished to detect incorrect predicates.

## Oracle sources

https://redis.io/docs/latest/commands/pfadd/
https://redis.io/docs/latest/commands/pfcount/

The filtering predicate is inferred from C0.

No individual-element membership guarantee
is attributed to HyperLogLog.

## Experimental context

Redis state is simulated using Mockito.

The structural interaction assertion verifies
that the selected PFCOUNT path is exercised.

No live Redis connection is involved.
