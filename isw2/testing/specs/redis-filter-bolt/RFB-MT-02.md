# RFB-MT-02 - Output schema declaration

## Generation technique

Mutation-based test generation.

## Target mutant

Status before improvement: NO_COVERAGE.

Method: declareOutputFields.
Line: 146.
Instruction index: 6.
Block: 0.

Operator: VoidMethodCallMutator.

Description:
Removal of the mapper output declaration call.

## Fault hypothesis

The bolt may omit the output schema required
by the Storm topology.

## Input

Valid STRING configuration.

The configured mapper declares the ordered
fields orderId and quantity.

## Expected result

Exactly one output declaration containing:

1. orderId
2. quantity

## Oracle

The observable interaction with the supplied
OutputFieldsDeclarer is evaluated.

The declared field names and order are verified.

## Selection rationale

Removing the delegation prevents the mapper
from exposing its configured output schema.

The test checks the resulting declaration
rather than only the internal mapper invocation.

## Experimental context

The mapper is a test double implementing a
known schema declaration.

This unit test does not validate a complete
running Storm topology.

Reference:
https://storm.apache.org/releases/3.0.0/Structure-of-the-codebase.html
