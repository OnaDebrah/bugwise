# Repository instructions

## Scope and source of truth

Read `AVRP_Master_Blueprint_and_Engineering_Governance.md` and
`AVRP_Master_Engineering_Directive.md` before changing architecture or scope. The
documents are design authority, not evidence that any described capability
exists. `docs/adr/` records implementation decisions and deviations.

This repository is currently an engineering foundation only. Do not implement
product workflows until they are explicitly prioritized in the backlog and have
acceptance criteria. In particular, program intelligence is administrative and
must never feed executable destinations. Execution, when eventually developed,
is restricted to registered isolated synthetic fixtures and must fail closed.

## Engineering rules

- Preserve the modular monolith and the Scala/Python/frontend boundaries.
- Treat the private founder application and commercial assurance application as
  separate product boundaries over a reviewed shared core. Their databases,
  credentials, identities, evidence stores, encryption keys, records, and runtime
  permissions must remain separate; sharing source code does not permit data flow.
- Keep edition-specific user experience and operating concerns outside shared
  domain contracts. Do not invent a shared-core percentage before evidence.
- Keep domain code independent of HTTP, persistence, and AI provider details.
- Do not add infrastructure or libraries without a concrete requirement and an
  ADR when the choice affects architecture, security, or operating cost.
- Pin toolchain and dependency versions; update lockfiles with dependency edits.
- Treat workspace isolation, authorization, evidence integrity, and lab network
  isolation as release-blocking security boundaries.
- Never place secrets, real target details, personal data, or restricted evidence
  in source, tests, fixtures, logs, or benchmarks.
- Synthetic metrics and examples must be labeled as such. Never present planned
  work, illustrative numbers, or empty scaffolding as implemented functionality.
- Add tests for changed behavior and run the relevant checks. Report exact
  commands and outcomes; do not claim checks that were not run.

## Local checks

See `TESTING.md` for the canonical commands. CI is the required baseline for
pull requests. Performance claims require a workload-specific measured baseline
and the methodology in `docs/performance/`.

## Change process

Keep changes small and reviewable. Update governance docs, ADRs, migration notes,
and the changelog when the change affects them. Security-boundary changes need a
threat-model delta and negative tests before merge. No external activity or
automatic report submission is part of this repository's execution model.
