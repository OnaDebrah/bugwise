# ADR-004: Separate isolated synthetic lab boundary

- **Status:** Accepted as a non-negotiable future constraint
- **Date:** 2026-12-29
- **Context:** Experiments must be restricted to owner-controlled synthetic
  fixtures. Program metadata is administrative, while AI is advisory. Application
  authorization alone cannot establish network isolation.
- **Decision:** No laboratory runner or executable templates are included in
  the foundation. Future lab work must use opaque registered immutable fixture
  and template references, bounded budgets, fresh permit checks, revocation,
  emergency stop, and independently enforced network/runtime isolation.
- **Alternatives:** External-target execution, user-supplied destinations or
  commands, or relying only on application-level policy.
- **Consequences:** The current repository cannot execute experiments. Docker
  Compose is not accepted as proof of production-grade lab isolation. Any
  uncertainty about authority, artifact integrity, or isolation must deny and
  stop.
