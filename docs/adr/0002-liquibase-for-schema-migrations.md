# ADR-0002: Use Liquibase for schema migrations

- **Status:** Accepted
- **Date:** 2026-12-23

## Context

Schema changes must be versioned, reviewed and repeatable in every environment.

## Decision

Use Liquibase with changesets in formatted SQL. Every changeset includes a rollback.

## Alternatives considered

- **Flyway:** simpler, and also based on SQL files. Liquibase was preferred for its rollback support, preconditions and contexts.
- **Hibernate schema generation:** changes are not reviewed and cannot be rolled back.

## Consequences

- Reviewers read plain SQL.
- Every change costs a little more to write, because the rollback is mandatory.
