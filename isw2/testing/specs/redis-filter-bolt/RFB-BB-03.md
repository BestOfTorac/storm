# RFB-BB-03 - Missing geospatial member

## Objective

Verify that a non-empty list containing only a null
element does not cause a tuple to be forwarded.

## Selected partition

Member absent.

## Selected Redis response

A singleton list containing null.

## Selection rationale

Redis represents a missing geospatial member
using a null element in the returned array.

This case targets a potential implementation defect
that incorrectly equates a non-empty list with
a successful match.

An empty list would not expose that specific defect.

The test complements RFB-BB-04, which uses a valid
coordinate while preserving the same list cardinality.

## Expected outcome

- No tuple emission.
- Exactly one acknowledgement.
- No failure or error reporting.

The Redis query is verified explicitly to ensure
that the intended member and index were queried.

## Testing technique

Black-box functional testing through Category Partition.

## Category and choices

Category: existence of a member in a geospatial index.

- Member absent: singleton list containing null.
- Member present: singleton list containing a coordinate.

The two choices have the same list cardinality.
The semantic content, not the list size,
determines the filtering decision.

## Fixed input parameters

| Parameter | Value |
|---|---|
| Redis type | GEO |
| Environment | Standalone |
| Additional key | veicoli-monitorati |
| Input tuple | ["camion-12", 80] |
| Extracted member | camion-12 |

The identifier is an ordinary representative string.
The second value represents vehicle speed and is
included to verify preservation of the original payload.

## Excluded or deferred combinations

- Empty list: deferred to control-flow analysis.
- Null list reference: deferred to robustness analysis.
- Multiple coordinates: outside the nominal domain
  because the bolt queries one member.
- Extreme or invalid coordinates: not selected because
  coordinate validation is a Redis responsibility.

Numerical Boundary Value Analysis is not applied:
the filtering contract does not depend on a numerical
threshold for longitude or latitude.

## Oracle sources

Redis GEOPOS documentation:
https://redis.io/docs/latest/commands/geopos/

RedisFilterBolt public class Javadoc:
matching tuples are forwarded to the default stream.

Storm message-processing documentation:
https://storm.apache.org/releases/3.0.0/Guaranteeing-message-processing.html

The C0 implementation confirms the acknowledgement
and anchoring details.

## Test isolation

Mockito simulates the mapper, Redis container,
input tuple and output collector.

A spy replaces the protected getInstance() method
to supply the simulated Redis dependency.

The inherited collector is initialized directly.

The real RedisFilterBolt.process() method is executed.

The expected filtering decision is derived from
the public contracts, not from branch coverage.

## Limitations

The tests do not verify real Redis communication,
geospatial calculations or the complete Storm lifecycle.

## Execution evidence

results/redis-filter-bolt/c0/black-box/T_BB-04-tests.txt
