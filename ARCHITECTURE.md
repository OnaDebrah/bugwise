# Architecture baseline

## Current state

The intended first system is a modular monolith control plane with a narrowly
scoped Python analysis service and a Next.js presentation layer. At baseline,
these are project/build boundaries only. There are no domain modules, API
routes, database-backed workflows, or lab capabilities.

## One core, two applications

AVRP has two intended applications over one reviewed core codebase:

- **Private Research Lab:** the founder's internal research and development
  instrument, including administration of permitted program information,
  personal research planning, manually supplied observations, report drafts,
  and private outcome records. It does not execute tests against public bounty
  targets.
- **Commercial Platform:** software assurance for organizations assessing
  software they own or are explicitly authorized to assess. Customer teams bring
  their architecture documentation, permission models, synthetic fixtures, and
  approved properties. It supports controlled internal assurance, not arbitrary
  external scanning.

Reusable orchestration, security-property, evidence, evaluation, and reporting
capabilities belong in the shared core where the domain contracts are truly
common. Edition-specific identity flows, workflows, data ownership, UX, billing,
and integrations belong at application boundaries. Do not force private
research records or customer records into a shared data model merely to increase
code reuse. No code-sharing percentage is assumed before implementation.

The two applications may use the same reviewed release, but run with separate
databases, credentials, evidence stores, identities, encryption keys, research
records, and runtime permissions. Commercial tenant isolation is an additional
boundary inside the commercial deployment. There is no cross-edition data path.
Only reviewed software and general methods may cross; transferring a research
artifact requires provenance, rights, classification, and an explicit review.

## Intended boundaries

```text
                       one reviewed AVRP core release
                         /                     \
      private researcher application     commercial application
        own identity and DB                own identity and DB
        own keys and evidence              own keys and evidence
        own runtime permissions            own runtime permissions
                         \                     /
                  no shared customer/research data path

each application -> Scala control plane -> its PostgreSQL database
                            |-> bounded Python analysis adapter (later)
                            `-> isolated synthetic lab (later)
```

The program catalog has no edge to execution. AI analysis has no authority to
change policy or start jobs. Database access and HTTP adapters belong outside
pure domain logic. Laboratory isolation is an infrastructure boundary in
addition to application authorization.

Private program-policy records and manually supplied bounty research outcomes
remain in the private environment. Commercial customer architecture and evidence
remain in the customer's commercial environment. Neither is pooled into shared
benchmarks, model training, analytics, or the other edition by default.

## Minimum baseline choices

- Scala 3 LTS, ZIO 2, sbt; Tapir with the ZIO HTTP server interpreter when API
  code is added.
- Python with FastAPI/Pydantic for the future typed analysis boundary.
- Next.js and TypeScript for the future UI.
- PostgreSQL as the only planned authoritative transactional database; Flyway
  for versioned SQL migrations.
- GitHub Actions for CI. Docker Compose is used only for local infrastructure.

No message broker, graph database, cache, object store, Kubernetes, AI SDK,
metrics stack, or UI state/chart/graph library is part of the baseline. Add one
only after a measured need and ADR. See `docs/adr/` for decisions and
`docs/IMPLEMENTATION_BACKLOG.md` for staged work. The proposed edition and
business boundaries are documented in
`docs/product/DUAL_PRODUCT_STRATEGY.md`.
