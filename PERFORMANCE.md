# Performance engineering

Performance is an acceptance requirement, but no AVRP service workload exists
in this baseline. No latency, throughput, memory, or resource measurements have
been claimed.

Proposed targets in the source blueprint are objectives, not verified SLOs.
Before adopting them, define representative hardware, workload mix, data size,
concurrency, warm-up, sample duration, and percentile method. Establish a
baseline first; profile and optimize only an observed bottleneck. Report p50,
p95, p99, maximum, throughput, errors, queue delay, execution time, CPU, memory,
GC, database pool saturation, and cost per completed synthetic study where
applicable.

See `docs/performance/` for methodology and the explicit empty baseline record.
