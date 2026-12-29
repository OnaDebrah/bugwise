# ADR-001: Minimum baseline technology stack

- **Status:** Accepted for foundation; review required before production use
- **Date:** 2026-12-29
- **Context:** The blueprint approves Scala 3/ZIO/Tapir, Python/FastAPI, Next.js,
  PostgreSQL/Flyway, and advises deferring additional systems until measured need.
- **Decision:** Establish Scala 3.9 LTS and ZIO 2 on sbt for the modular control
  plane. Reserve Tapir plus its ZIO HTTP interpreter for the API module. Use
  Python 3.13+ with FastAPI/Pydantic for a bounded analysis service shell. Use
  Next.js 16 and TypeScript for a static frontend shell. Use PostgreSQL and
  Flyway for local migration infrastructure. Use GitHub Actions for CI and
  Docker Compose for local PostgreSQL only.
- **Alternatives:** Scala Next (newer source compatibility risk), multiple
  backend frameworks, separate broker/database/graph services, a Python-only
  control plane, or full dashboard dependencies before screens exist.
- **Consequences:** Project shells can be independently built and checked while
  product dependencies remain small. The selected libraries still need a
  compatibility/build verification in the actual toolchain. Python scientific
  packages and frontend interaction libraries are deferred until workloads
  exist. The local machine's Java 27/Python 3.15/Node 25 are not project pins.
- **Evidence:** Scala release guidance identifies 3.9 as the conservative LTS
  line; Next.js installation guidance requires Node 20.9 or newer. The selected
  project patches were checked against current release pages on 2026-12-29.
  Links: [Scala releases](https://www.scala-lang.org/download/scala3.html),
  [Next.js installation](https://nextjs.org/docs/app/getting-started/installation),
  [sbt downloads](https://www.scala-sbt.org/download/),
  [PostgreSQL version policy](https://www.postgresql.org/support/versioning/),
  [Flyway Open Source](https://documentation.red-gate.com/flyway/reference/usage/flyway-open-source).
- **Follow-up:** Verify all resolved dependency versions, licenses, and
  compatibility in CI. Revisit when the first real API, analysis, or UI workload
  is accepted.
