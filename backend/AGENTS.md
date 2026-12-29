# Backend instructions

The Scala control plane is a modular monolith. Current subprojects establish
build boundaries only; no AVRP domain behavior is implemented yet. It is the
planned shared core for two applications, with edition-specific modules at the
application edge.

- Keep domain and application modules free of HTTP and database dependencies.
- Use Scala 3 and ZIO 2 for effectful application work; keep pure logic pure.
- Use Tapir with the selected ZIO HTTP interpreter when an API is implemented.
- Use typed failures, bounded concurrency, structured interruption, and
  resource-safe scopes. Do not introduce unstructured `Future` or blocking work
  on compute executors.
- PostgreSQL is the planned transactional authority. Migrations are forward-only
  reviewed SQL; workspace and deployment ownership must be explicit in every
  data path. Private research and commercial customer data never share a
  database, identity, credential, or default data path.
- Permit decisions must be deterministic and fail closed. AI and catalog data
  cannot grant execution authority.
- Run `sbt scalafmtCheckAll`, `sbt compile`, and `sbt test` before backend changes.

See root `AGENTS.md`, `SECURITY.md`, and the ADRs for cross-cutting rules.
