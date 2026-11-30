# RFB-BB-04 - Existing geospatial member

## Objective

Verify that a singleton list containing a valid
coordinate causes the original tuple to be forwarded.

## Selected partition

Member present.

## Selected Redis response

Longitude: 13.361389338970184
Latitude: 38.1155563954963

A singleton list containing this coordinate.

## Selection rationale

The selected coordinate is an ordinary valid value.
Its numerical components do not affect the filtering
decision according to the functional contract.

This test complements RFB-BB-03.

BB-03 alone cannot detect an implementation
that always discards geospatial tuples.

Keeping the same list cardinality isolates
the presence of a valid coordinate.

The test also checks preservation of the original
tuple payload rather than emission of the coordinate.

## Expected outcome

- Emit all original tuple values exactly once.
- Anchor the emission to the input tuple.
- Acknowledge the input exactly once.
- No additional collector interactions.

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

## Design revision

The selected coordinate corresponds to a
documented Redis GEOPOS response.

This case represents the equivalence class
of existing geographical members.

Its complement is BB-03, where the returned
list contains a null element.

The fault hypothesis concerns incorrect
identification of member presence.

Coordinate magnitude is not part of the
filtering decision.

Reference:
https://redis.io/docs/latest/commands/geopos/

Revised evidence:
results/redis-filter-bolt/c0/black-box/T_BB-design-revision.xml
