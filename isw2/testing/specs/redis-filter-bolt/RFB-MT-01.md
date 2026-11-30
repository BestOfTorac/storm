# RFB-MT-01 - Nonempty HyperLogLog

## Generation technique

Mutation-based test generation.

## Target mutant

Status before improvement: SURVIVED.

Method: process.
Line: 112.
Instruction index: 90.
Block: 19.

Operator:
RemoveConditionalMutator_ORDER_ELSE.

## Fault hypothesis

A defective cardinality predicate may discard
a tuple despite a positive HyperLogLog count.

## Input

Data type: HYPER_LOG_LOG.
Extracted identifier: visite-utente-12.
Additional key: null.
Payload: ["visite-utente-12", 3].
Redis key exists.
PFCOUNT returns 1.

## Expected result

- Emit the original payload exactly once.
- Anchor the emission to the input tuple.
- Acknowledge the input exactly once.
- No failure or error reporting.

## Selection rationale

CF-02 already exercises cardinality zero.

Cardinality one is the adjacent valid boundary
value with the opposite filtering outcome.

The case investigates a surviving mutation
of the cardinality-based decision.

## Oracle sources

https://redis.io/docs/latest/commands/pfcount/

The filtering predicate is inferred from C0.
No individual-element membership guarantee
is attributed to HyperLogLog.

## Experimental context

Redis responses are simulated through Mockito.
The actual RedisFilterBolt.process method executes.
