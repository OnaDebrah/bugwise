# Engineering governance

## Authority and status

The complete source requirements are `AVRP_Master_Blueprint_and_Engineering_Governance.md`
and `AVRP_Master_Engineering_Directive.md`. Their requirements apply unless a
recorded ADR explicitly narrows an implementation choice without weakening a
security or scientific-integrity requirement. The repository baseline does not
claim product completion, security certification, or measured performance.

## Change governance

- Every work item has an owner, purpose, acceptance criteria, dependencies,
  risk classification, data requirements, and tests before implementation.
- Use pull requests and review for all changes. Changes to authorization,
  workspace isolation, evidence retention, lab boundaries, and migration policy
  require a threat-model delta and negative tests.
- Record consequential choices and alternatives in numbered ADRs. Supersede
  decisions; do not silently rewrite history.
- Keep approved research artifacts immutable by version/digest. Preserve
  negative and inconclusive results and distinguish observation, hypothesis,
  candidate, reproduced lab result, and reviewed conclusion.
- No report is sent automatically. External activity is outside the product's
  executable workflow.

## Data and authority

Default to synthetic data. Program metadata is administrative only and never an
execution destination. AI output is untrusted advisory data and cannot grant
authority. Future execution must use an independently isolated lab, explicit
reviewed template and fixture references, bounded budgets, revocation, and an
emergency stop. Deny when authority or isolation is unknown.

Private research data and commercial customer data are separate protected
domains. The private and commercial applications use separate databases,
credentials, evidence storage, identities, encryption keys, research records,
and runtime permissions. A shared source repository or release artifact does
not authorize data sharing. No customer data may be used for pooled research,
benchmarks, or model training without explicit rights and review. General
software and methods may be reused only after provenance, licensing, and
classification review. Essential safety controls must not be weakened to
preserve a private competitive advantage.

## Dependencies and releases

Pin toolchains and direct dependencies. Review dependency provenance, license,
known vulnerabilities, and transitive changes. Prefer the smallest technology
set that meets an accepted requirement. CI checks are gates, not substitutes for
human security review. A release record must list the commit/artifact digest,
migrations, checks run, security reviewer, and known limitations.

## Decision owners

The founder is accountable for product scope and release decisions. Maintainers
own build and migration quality. A security reviewer approves future fixtures,
templates, and security-boundary changes. Role separation is required in the
domain even if the private initial operator holds several roles.

The founder owns private-research data and customer relationships under their
respective policies. A commercial customer owns or controls its supplied
application materials and evidence according to contract. Release management
may share code, never runtime credentials or tenant data.
