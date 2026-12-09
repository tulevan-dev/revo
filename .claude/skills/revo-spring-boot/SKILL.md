---
name: revo-spring-boot
description: Implement, review, or troubleshoot Revo backend changes involving Spring Boot, module boundaries, REST APIs, PostgreSQL migrations, transactions, or integration tests.
---

# Revo Spring Boot

Work from the Revo repository root. Read `CLAUDE.md` for project rules and `backend/pom.xml` for the resolved stack before choosing Spring APIs. Check the official documentation for the Spring Boot, Spring Framework, Spring Security, or Jackson version in use when changing framework integration.

## Find the contract

- For a roadmap task, find its acceptance criteria in `docs/Revo_Implementation_Roadmap.md` and the linked product requirements in `docs/Revo_Product_Requirements.md`.
- For REST changes, read the relevant section of `docs/Revo_API_Contracts.md` and inspect `contracts/` for applicable shared schemas. For Telegram authentication or webhooks, also consult `docs/Revo_Telegram_Integration_Guide.md`.
- For persistence changes, use `docs/Revo_Database_Design.md` and inspect applied Flyway migrations. Consult `docs/Revo_ADR_Catalog.md` for the transaction or architectural decision involved.

## Work within the owning module

- Find the owning `com.revo.<module>` package and use its `api` boundary for cross-module calls. Check `ArchitectureTest` when choosing dependencies. Read and write the owning module's tables through that module. Publish asynchronous cross-module events after commit and keep handlers idempotent.
- Apply schema changes in a new Flyway migration. For retried or concurrent writes, enforce required uniqueness in PostgreSQL and cover the documented commit, rollback, and duplicate behavior. Use the injected `Clock` for time-dependent decisions.
- Resolve the caller from the authenticated session. Keep resource lookups scoped to the caller and verify the documented 404 behavior for resources owned by a different user. Follow existing DTO and error handling conventions under `backend/src/main/java`.

## Verify the affected path

- Reuse backend test fixtures and `AbstractIT` where a real database or transaction boundary matters. Use a fixed `Clock` for time-based tests and latches or barriers for concurrency tests.
- From `backend/`, run `.\mvnw.cmd verify` on Windows or `./mvnw verify` on Unix. The full check needs Docker for Testcontainers and includes ArchUnit. Report the commands and checks that ran and any environmental blockers.
