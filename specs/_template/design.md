# Design: <feature name>

- **Issue:** #
- **Status:** Draft | Approved

## Summary

The approach in three or four sentences.

## Bounded contexts and ports

Which contexts change, and which ports or adapters are new.

## API contract

Link to the OpenAPI change.

## Data model

New or changed tables and indexes, and the changesets needed.

## Failure handling

What happens on a retry, a crash halfway, a duplicate message and invalid input.

## Cost

| Resource | Monthly estimate today | Monthly estimate after | What drives it |
|---|---|---|---|
| | | | |

Assumptions behind the numbers, and the cheaper option considered.

## Security

Input validation, access control and secrets involved.

## Test plan

| Criterion | Test | Level |
|---|---|---|
| AC-1 | | unit / integration |

## Trade-offs

What we gave up, and the ADRs written.
