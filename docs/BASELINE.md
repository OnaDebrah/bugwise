# Engineering baseline record

- **Date:** 2026-12-29
- **Source inputs:** `AVRP_Master_Blueprint_and_Engineering_Governance.md`,
  `AVRP_Master_Engineering_Directive.md`
- **Repository starting state:** two source documents only; no Git metadata,
  code, dependency lockfiles, or existing tests were present. Git initialization
  was attempted but denied because `.git` is read-only in this workspace.
- **Scope:** establish governance, architecture, project/configuration,
  migration, CI, test, and performance-method foundations. No product workflows.

## Decisions

- Scala 3.9 LTS / ZIO 2 / sbt modular build; API dependencies are declared but
  no endpoint is implemented.
- Python FastAPI/Pydantic service shell with a process liveness check only.
- Next.js/TypeScript/Tailwind project shell with a static baseline notice only.
- PostgreSQL plus Flyway local migration tooling; the baseline migration creates
  only the `avrp` schema.
- GitHub Actions performs per-project lint, type, compile, and smoke-test checks.
- Observability data, naming, and no-sensitive-logging requirements are documented;
  only Python liveness exists in code.
- Private research and commercial assurance are documented as separate
  applications over a reviewed core, with independent deployment/data planes.
- Broker, graph store, cache, object storage, metrics backend, tracing SDK,
  AI provider, and nonessential UI/scientific packages are deferred.

## Verification state

| Check | Result | Evidence / limitation |
|---|---|---|
| Python syntax compile | Passed | `python3 -m compileall -q src tests` |
| Compose configuration parse | Passed | `docker compose ... config --quiet`; no daemon access needed |
| Scala format/compile/test | Not run | `sbt` is not installed; network DNS prevented bootstrap |
| Python lint/test | Not run | `uv` and Python test packages are absent; network DNS prevented bootstrap |
| Frontend lint/type/test/build | Not run | npm packages absent; registry DNS unavailable, so no lock/install |
| PostgreSQL migration | Not run | Docker daemon socket permission denied |
| Git metadata | Not created | Workspace marks `.git` read-only |

Direct dependencies are pinned, but transitive lockfiles are not present. CI
currently resolves them during install; dependency resolution is therefore not
yet fully reproducible. WP-01 remains incomplete until lockfiles are committed
and actual project checks pass in an environment with the required toolchains
and registry/database access.

## Not implemented

Identity, workspace ownership/isolation, business domain, database tables,
authorization, audit log, catalog, research studies, lab runner, evidence, AI,
dashboard workflows, production deployment, real observability pipeline, and
representative performance benchmark.
