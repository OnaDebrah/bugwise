# ADR-004: Structured concurrency and bounded work

- **Status:** Accepted for future effectful workflows
- **Date:** 2026-12-29
- **Context:** The directive requires structured interruption, resource-safe
  execution, bounded concurrency, cancellation, timeout, cleanup, and a failure
  strategy for concurrent work.
- **Decision:** Use ZIO 2 fibers and scopes for backend concurrency. Any future
  worker pool or queue consumer must have explicit concurrency and queue bounds,
  deadlines, interruption behavior, cleanup, idempotency, and revocation handling.
  Python async work uses its service runtime's structured request/task lifecycle
  and must not become a second general-purpose orchestrator.
- **Alternatives:** Unbounded fibers/queues, unstructured futures, blocking
  compute executors, or a broker before measured requirements.
- **Consequences:** No concurrent workflow is implemented in this foundation.
  Durable scheduling, leases, retries, outbox, and cancellation races remain
  later work. Authorization denial, revocation, and permanent boundary failures
  must never be retried.
