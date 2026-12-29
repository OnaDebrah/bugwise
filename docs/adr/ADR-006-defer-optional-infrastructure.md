# ADR-005: Defer optional infrastructure and libraries

- **Status:** Accepted
- **Date:** 2026-12-29
- **Context:** The source blueprint explicitly defers Kafka, Redis, graph
  databases, ClickHouse, Temporal, Kubernetes, and other infrastructure until
  justified by measurements. There are no workloads yet.
- **Decision:** Keep the foundation to PostgreSQL, the three project toolchains,
  CI, and documented boundaries. Defer brokers, caches, object storage,
  Prometheus/Grafana, OpenTelemetry SDK/exporters, AI SDKs, UI state/chart/graph
  libraries, and Python scientific packages.
- **Alternatives:** Install the full eventual stack at repository creation.
- **Consequences:** Some requirements are documented but not operationally
  instrumented yet. Introduce each dependency with a workload, compatibility
  evidence, security review, and an ADR where architectural impact is material.
