# ADR-003: PostgreSQL as the transactional authority

- **Status:** Accepted for the planned control plane
- **Date:** 2026-12-29
- **Context:** The blueprint calls for PostgreSQL, explicit constraints,
  workspace-scoped ownership, versioned migrations, and a transactional outbox.
- **Decision:** PostgreSQL is the only planned authoritative transactional
  database technology. Use Flyway versioned SQL migrations. The private
  deployment and each separately operated commercial environment have separate
  databases and credentials; the baseline local migration creates an `avrp`
  schema and no domain tables. Commercial workspace isolation is also required
  inside each environment.
- **Alternatives:** SQLite, multiple databases, a graph database, or an external
  broker as initial authority.
- **Consequences:** Domain tables, RLS policy, composite ownership constraints,
  connection management, backups, and outbox behavior remain future work. No
  environment or workspace isolation claim is made by the current schema-only
  migration.
