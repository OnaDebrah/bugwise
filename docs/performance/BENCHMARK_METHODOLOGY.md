# Benchmark methodology

## Status

Infrastructure and methodology are established; there is no benchmark workload
or baseline result yet. Framework startup and compiler time are not application
performance claims.

## Required record

1. State the question and workload (CPU, memory, DB, network, or mixed).
2. Record code commit, dependency lock, hardware/OS, database fixture size, and
   configuration.
3. Use representative synthetic inputs and fixed seeds. Keep held-out research
   labels separate from tuning.
4. Define warm-up, repetition count, concurrency, duration, and percentiles
   before measuring. Capture errors and resource use alongside latency.
5. Run a baseline and repeatable candidate with the same environment. Profile
   before optimization and explain trade-offs.
6. Publish raw sample/summary artifacts, command, uncertainty, and limitations.
7. Never present synthetic workload results as real-world system effectiveness.

Performance changes must preserve authorization, isolation, and evidence
integrity. Proposed SLOs are in `LATENCY_BUDGETS.md` and are not yet verified.
