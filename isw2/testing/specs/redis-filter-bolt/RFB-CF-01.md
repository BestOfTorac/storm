# RFB-CF-01 - HASH wrong type must fail the tuple

## Generation technique

Control Flow Testing.

## Structural target

RedisFilterBolt.process:
- HASH switch branch, lines 104-105.
- Exceptional control flow, lines 135-137.

## Fault hypothesis

A failed Redis lookup may be incorrectly treated
as a successful filtering operation.

Potential faults include incorrect acknowledgement,
missing error reporting and missing tuple failure.

## Input

Data type: HASH.
Additional key: ordini-monitorati.
Extracted identifier: ordine-12.
Actual Redis structure: STRING.

## Dependency behavior

HEXISTS raises a WRONGTYPE error when applied
to a Redis key holding an incompatible data type.

A JedisDataException models this documented
dependency behavior.

The production exception-handling code executes.

## Expected result

- Report the exception.
- Fail the input tuple exactly once.
- No emission.
- No acknowledgement.

## Selection rationale

This scenario exercises the HASH lookup and
exceptional control flow in the same execution.

Incorrect acknowledgement may compromise
Storm message-processing guarantees.

## Oracle sources

Redis wrong-type error semantics:
https://redis.io/docs/latest/develop/reference/errors/common/wrongtype/

Storm message-processing semantics:
https://storm.apache.org/releases/3.0.0/Guaranteeing-message-processing.html

C0 exception-handling behavior.

## Experimental context

The Redis exception is simulated using Mockito.
No live Redis connection is involved.

The test evaluates the reaction of RedisFilterBolt,
not the correctness of the Redis implementation.
