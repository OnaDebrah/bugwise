# Testing and quality gates

## Local checks

Run checks from the repository root:

```sh
(cd backend && sbt scalafmtCheckAll)
(cd backend && sbt compile)
(cd backend && sbt test)
(cd intelligence && uv sync && uv run ruff check . && uv run ruff format --check . && uv run pytest)
(cd frontend && npm install && npm run lint && npm run typecheck && npm test && npm run build)
```

When a relevant project changes, run its complete set. CI runs all project
checks. The Python and Scala baseline tests exercise only framework/runtime
smoke behavior. They do not prove product behavior or security boundaries.

## Test layers to add with features

Unit and property tests; API/event contract checks; PostgreSQL integration and
migration tests; authorization and workspace isolation tests; cancellation,
revocation, duplicate delivery, and recovery tests; controlled synthetic lab
tests; UI journey/accessibility checks; and workload-specific benchmarks.
Security-boundary tests are release gates. Never weaken a failing test to pass
CI.

## Database migration check

With Docker available and `AVRP_LOCAL_DB_PASSWORD` set, start local PostgreSQL
using `docker compose -f infrastructure/compose/compose.yaml up -d db`, then run
`docker compose -f infrastructure/compose/compose.yaml --profile migration run --rm migrate`.
This baseline migration creates only the `avrp` schema; there are no application
tables. Migration changes must be reviewed, tested from an empty database, and
have a documented recovery strategy before release.

## Performance checks

No application benchmark exists yet because there is no representative workload.
Use `docs/performance/BENCHMARK_METHODOLOGY.md` when the first workload is
implemented. Do not treat compiler time or framework smoke tests as service
performance evidence.
