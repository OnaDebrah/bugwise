# Observability foundation

## Current status

The Python process shell exposes `/health/live`. There is no readiness contract,
structured application logging, metrics endpoint, tracing SDK/exporter, or
production observability backend. Prometheus, Grafana, and OpenTelemetry SDK
deployment are deferred until service behavior and data classifications exist.

## Requirements for implemented services

- Emit structured logs with timestamp, severity, service, environment, request
  correlation ID, and stable event name.
- Define metrics with units and bounded-cardinality labels. Separate queue wait
  from execution time; expose p50/p95/p99 only from an explicitly documented
  histogram configuration.
- Propagate trace/correlation context across API, database, queue, analysis, and
  lab boundaries where those components exist.
- Provide liveness and dependency-aware readiness checks. A failed authorization
  or isolation dependency must not be reported ready for execution.
- Never log credentials, authorization headers, raw evidence, confidential
  records, complete prompts, or user-controlled unbounded label values.
- Keep operational telemetry separate from research evidence and benchmark
  labels. Telemetry must not imply a research finding.

## Initial signal inventory (planned)

API request duration/errors, database pool saturation, queue depth/oldest age,
permit decisions by reason code, revocation propagation, worker resource use,
evidence digest mismatches, AI schema/cost signals, review backlog, and backup
age/restore outcome. No thresholds are operationally active yet.
