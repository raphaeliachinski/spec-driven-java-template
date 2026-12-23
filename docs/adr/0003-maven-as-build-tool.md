# ADR-0003: Use Maven as the build tool

- **Status:** Accepted
- **Date:** 2026-12-23

## Context

People and AI agents need one reliable way to compile, test and check the project.

## Decision

Use Maven. `mvn verify` runs the tests, the ArchUnit rules and the PMD checks.

## Alternatives considered

- **Gradle:** faster on large builds and more flexible. That flexibility also leaves more room for build logic that is hard to review.

## Consequences

- The build is declarative, and changes to it are easy to read in a diff.
- Unusual build steps take more effort than in Gradle.
