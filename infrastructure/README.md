# Local infrastructure baseline

`compose/compose.yaml` currently starts a local PostgreSQL instance and an
optional Flyway migration one-shot. It does not start the AVRP backend or a lab.
The database port is bound to loopback. `AVRP_LOCAL_DB_PASSWORD` must be set in
the shell; no credential is committed.

```sh
export AVRP_LOCAL_DB_PASSWORD='use-a-local-development-only-value'
docker compose -f infrastructure/compose/compose.yaml up -d db
docker compose -f infrastructure/compose/compose.yaml --profile migration run --rm migrate
```

The first migration creates only an empty `avrp` schema. It adds no product
tables. Compose networking is local development infrastructure, not a lab
isolation guarantee.
