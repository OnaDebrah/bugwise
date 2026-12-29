# Latency budgets

No AVRP service workload has been implemented, so this file records no measured
latency budget. The blueprint's initial p95 values (simple API <100 ms,
database-backed <250 ms, analytical <500 ms, submission <200 ms) are proposed
objectives only. Do not treat them as SLOs until workload and environment are
specified and a baseline is collected.

For each future endpoint/workflow, record: workload mix, payload/data sizes,
concurrency, hardware, software versions, warm-up, sample duration, p50/p95/p99,
maximum, errors, throughput, queue and execution time, CPU, memory, GC, and
database pool saturation. Long-running analysis should be asynchronous with
progress reporting.
