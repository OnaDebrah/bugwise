# Benchmark infrastructure

The directory and methodology are established; no benchmark workload, runner,
or performance result exists yet because no AVRP service workload has been
implemented. Add a workload-specific harness with the service that owns that
workload. Do not use project startup/compile time as a substitute.

Every benchmark must follow `docs/performance/BENCHMARK_METHODOLOGY.md`, use
synthetic data, preserve authorization/isolation, and state what the result does
and does not demonstrate.
