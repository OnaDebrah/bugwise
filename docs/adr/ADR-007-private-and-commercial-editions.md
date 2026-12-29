# ADR-007: One reviewed core, private and commercial applications

- **Status:** Accepted product direction; implementation deferred
- **Date:** 2026-12-29
- **Context:** AVRP is intended both as the founder's private research
  instrument and as a commercial software-assurance product. These applications
  have different users, workflows, data owners, UX, and business models.
- **Decision:** Maintain one reviewed core codebase with edition-specific
  application boundaries. The private application organizes permitted program
  metadata, research planning, manually supplied observations/evidence, drafts,
  and permitted outcomes. The commercial application serves organizations
  assuring their own or explicitly authorized software with controlled studies
  and synthetic fixtures. Public bounty target execution is not a platform
  capability.
- **Data boundary:** Deploy the private application and each commercial
  operating environment with separate databases, credentials, identities,
  evidence stores, encryption keys, records, and runtime permissions. Commercial
  tenant isolation remains mandatory inside its environment. Do not share a
  mutable database or default data path. Reusing an artifact requires ownership,
  rights, license, classification, purpose, approval, and audit review.
- **Safety:** Shared core safety controls cannot be weakened for a private or
  commercial edition. Customer data and confidential program information are
  excluded from pooled analytics, benchmarks, and model training by default.
- **Alternatives:** One undifferentiated app/data plane; independent product
  codebases; or an edition flag as the only isolation mechanism.
- **Consequences:** Code and reviewed releases may be shared while data and
  runtime authority remain separate. The actual shareable core and edition
  interfaces must be learned from implementation and customer discovery; no
  reuse percentage is claimed. Billing, SSO, integrations, customer onboarding,
  and edition-specific workflows remain unimplemented.
- **References:** `docs/product/DUAL_PRODUCT_STRATEGY.md`, `SECURITY.md`, and
  `RESEARCH_GOVERNANCE.md`.
