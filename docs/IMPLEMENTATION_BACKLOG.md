# Incremental implementation backlog

This backlog is a plan. All items below are **not implemented** unless their
status says otherwise. Work is ordered by dependency and safety gates.

| ID | Priority | Work item | Dependencies | Acceptance evidence | Status |
|---|---|---|---|---|---|
| WP-01 | P0 | Repository/CI/ADRs and initial project smoke checks | None | Lockfiles committed; all project checks pass; governance baseline review | Scaffolded; verification and lockfiles blocked by local tooling/network |
| WP-02 | P0 | Principal, role, workspace and edition ownership domain | WP-01, WP-22 | Typed transitions, negative role, cross-workspace and cross-edition tests | Not started |
| WP-03 | P0 | PostgreSQL schemas, RLS, migrations, outbox | WP-02, WP-22 | Separate deployment DBs, empty DB migrations, isolation and transaction tests | Not started |
| WP-04 | P0 | Administrative program catalog | WP-03 | Provenance, idempotency, quarantine; no execution path | Not started |
| WP-05 | P0 | Policy revision history and review UI | WP-04 | Original terms, revision diff, expiry and review records | Not started |
| WP-06 | P0 | Append-only audit and emergency stop | WP-02, WP-03 | Integrity checks; queued/running cancellation tests | Not started |
| WP-07 | P1 | Versioned model/property registry and independent oracle contracts | WP-03 | Immutable versions, assumptions and reviewer records | Not started |
| WP-08 | P1 | Research study and hypothesis workflow | WP-07 | Falsifiable hypothesis, disconfirmation, negative outcomes | Not started |
| WP-09 | P0 | Isolated lab infrastructure design and boundary proof | WP-01, WP-06 | Independent egress/host isolation test on chosen host | Not started |
| WP-10 | P0 | Fixture/template approval, digest, revocation registry | WP-07, WP-09 | Exact version binding and denial tests | Not started |
| WP-11 | P0 | Permit and bounded durable scheduler | WP-06, WP-09, WP-10 | Fail-closed checks, race and budget tests | Not started |
| WP-12 | P1 | Paired synthetic fixture families | WP-07, WP-09 | Independent oracle, labels, family-separated splits | Not started |
| WP-13 | P1 | Runner and typed measurements | WP-11, WP-12 | Bounded run, cancellation, isolation and recovery tests | Not started |
| WP-14 | P1 | Evidence storage and retention | WP-03, WP-13 | Digest verification, access control, lifecycle tests | Not started |
| WP-15 | P1 | Finding review and report draft export | WP-08, WP-14 | Human review, limitations, no auto-submission | Not started |
| WP-16 | P1 | Evaluation harness and first benchmark | WP-12–15 | Frozen partitions, raw metrics, uncertainty, baselines | Not started |
| WP-17 | P2 | Advisory AI critique | WP-08, WP-14, WP-16 | Schema, grounding, abstention and no-authority tests | Not started |
| WP-18 | P2 | Distributed/AI synthetic lab families | WP-13, WP-16 | Reviewed synthetic controls and reproducible oracle | Not started |
| WP-19 | P2 | Analytics and research dashboard | WP-14–16 | Persisted data, accessibility, honest empty/error states | Not started |
| WP-20 | P1 | Private pilot and release process | P0, selected P1, WP-23 | Release checklist, recovery, security review, limitations | Not started |
| WP-21 | P0 | Commercial discovery and design-partner interviews | None; run alongside WP-01 | Repeated problem statement, decision-maker evidence, data/scope constraints, willingness-to-pay evidence | Not started |
| WP-22 | P0 | Separate private/commercial deployment and data-plane design | WP-01, ADR-007; before WP-02/WP-03 schema work | Distinct databases, identities, credentials, keys, evidence stores, runtime permissions; isolation plan | Not started |
| WP-23 | P1 | Private Research Lab application | WP-04–08, WP-14–16 | Permitted metadata, personal research workflow, manually supplied records; no public-target execution | Not started |
| WP-24 | P1 | Commercial assurance application | WP-07–16, WP-21–22 | Customer-owned/authorized software models, controlled assurance, team review, contract/data boundaries | Not started |
| WP-25 | P2 | Edition-specific access, integrations, and commercial operations | WP-21, WP-22, WP-24 | Validated customer need, isolation/security review, operational readiness | Not started |

## Foundation exit criteria

- Project/tool versions are pinned and dependency resolution is reproducible.
- Scala, Python, and frontend shell checks run in CI.
- Migration runner can apply the schema-only baseline locally.
- Governance documents distinguish implemented foundation from planned product.
- No product workflow, external execution path, credential, or real target data
  exists in the repository.

The source blueprint's 26-week plan and proposed benchmark thresholds are
planning assumptions, not commitments or measured results.

WP-21 product discovery should start before the platform is finished and may
proceed alongside private workflow development. The proposed edition sequence
and market segments are hypotheses in `docs/product/DUAL_PRODUCT_STRATEGY.md`,
not delivery commitments. Bounty rewards and subscription revenue are not
assumed in roadmap funding or acceptance criteria.
