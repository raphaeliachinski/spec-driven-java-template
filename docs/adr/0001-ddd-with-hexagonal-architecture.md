# ADR-0001: Combine DDD with hexagonal architecture

- **Status:** Accepted
- **Date:** 2026-12-23

## Context

Projects depend on external services such as databases, queues, file stores and other APIs. The business rules must stay readable and testable without them, also when AI agents write much of the code.

## Decision

Use Domain-Driven Design to split the code into bounded contexts, one per business area. Use hexagonal architecture inside each one: a domain free of frameworks, use cases with ports, and adapters for external services.

## Alternatives considered

- **Layers at the top level** (`controller`, `service`, `repository`): familiar, but it scatters one feature across the whole project.
- **Hexagonal architecture without DDD:** isolates external services, but says nothing about where one business area ends and the next begins.

## Consequences

- An external service can be replaced by changing one adapter.
- Domain rules are tested quickly, without Spring or containers.
- There is more mapping between layers. To limit it, ports exist only for external dependencies (ARCH-4).
