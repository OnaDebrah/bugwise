# AVRP

Autonomous Vulnerability Research Platform (AVRP) is a proposed research
operating system for reproducible security-property studies in isolated,
authorized synthetic environments. The source blueprint and engineering
directive are the project requirements; they describe a design, not an existing
product.

## Current repository state

This repository establishes the engineering foundation only. It has no login,
workspace model, catalog, authorization service, lab runner, evidence vault,
AI workflow, dashboard workflow, or production deployment. The Scala, Python,
and frontend projects are initial build/test shells. No security research is
performed by these shells.

## Product direction

The intended product has one reviewed core codebase and two applications: a
private founder research instrument and a commercial software-assurance product
for organizations' own software. They are separate deployments and data
domains. Private bounty workflows organize policy records and manually supplied
research; they do not execute tests against public bounty targets. The
commercial application focuses on reproducible internal assurance with customer
supplied models and synthetic fixtures. Both are plans, not implemented product
features. See [`docs/product/DUAL_PRODUCT_STRATEGY.md`](docs/product/DUAL_PRODUCT_STRATEGY.md).

## Structure

```text
backend/       Scala 3 / ZIO shared core build and API boundary
intelligence/  Python FastAPI service shell
frontend/      Next.js and TypeScript shell
editions/      Private and commercial application boundaries (planned)
laboratory/    Governance boundary; no executable templates yet
docs/          ADRs, performance records, runbooks, baseline
tests/         Cross-project acceptance and boundary test locations
benchmarks/    Benchmark methodology and future workloads
infrastructure/Local development and migration tooling
```

## Prerequisites

Use the pinned tool versions in `.tool-versions`, `.nvmrc`, and the project build
files. Java 21 is the supported compile/runtime target. Sbt, Python/uv, Node/npm,
and Docker Compose are needed for their corresponding checks. Direct project
dependencies are pinned, but transitive lockfiles are still outstanding. Local
PostgreSQL is optional unless running the migration check.

## Checks

Commands and CI-equivalent checks are in [`TESTING.md`](TESTING.md). The root
CI workflow runs each project independently. A passing foundation build proves
only that its project shell compiles and its smoke tests execute.

## Governance

Read [`AGENTS.md`](AGENTS.md), [`GOVERNANCE.md`](GOVERNANCE.md),
[`ARCHITECTURE.md`](ARCHITECTURE.md), and [`SECURITY.md`](SECURITY.md) before
making cross-cutting changes. The implementation backlog is in
[`docs/IMPLEMENTATION_BACKLOG.md`](docs/IMPLEMENTATION_BACKLOG.md). Product
features are intentionally deferred. Observability requirements and current
coverage are in [`OBSERVABILITY.md`](OBSERVABILITY.md).
