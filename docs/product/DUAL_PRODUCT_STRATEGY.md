# AVRP: one core, two applications

**Status:** Product direction for discovery and architecture. This document is
not an implementation, commercial offer, customer commitment, or revenue forecast.

## Product thesis

AVRP has one reviewed core codebase and two applications in separate operating
environments:

1. **Private research instrument:** internal R&D for the founder's security
   research, including organization of a separately authorized human bug-bounty
   practice.
2. **Commercial assurance product:** software for organizations to model and
   improve the security of their own applications and controlled test systems.

Private research is the internal product-development and methodology function.
Reusable software, general methods, and engineering capability are the
potential commercial product. Bounty rewards and commercial contracts are
distinct, uncertain business models. AVRP is not an autonomous bug-bounty tool.

## Private researcher workflow

| Stage | Activity | Intended AVRP support | Boundary |
|---|---|---|---|
| Program discovery | Review available programs | Organize permitted metadata | A listing is not authorization; no destination enters a runner |
| Eligibility | Read terms and exclusions | Version policy snapshots, provenance, review notes | Preserve original wording; do not infer scope |
| Planning | Choose a question and allocate time | Link hypotheses and research workload | Human decides what to investigate |
| Architecture | Study authorized documentation | Model components and trust assumptions | No automatic external discovery |
| Methodology | Develop research methods | Controlled synthetic laboratory | Approved templates and fictional fixtures only |
| Independent validation | Conduct permitted research separately | Manually record observations and supplied evidence | AVRP does not test public bounty targets |
| Assessment | Assess validity and impact | Organize evidence and critique false positives | Human review; synthetic results are not real-world findings |
| Reporting | Prepare a submission | Create a structured draft for approval | No automatic submission or communication |
| Learning | Review permitted outcomes | Preserve lessons and research provenance | Terms and confidentiality govern retention |

The private application should improve organization, methodology,
reproducibility, and reporting. It does not replace researcher expertise or
move live validation into the platform.

### Dashboard concept

Possible counters include programs monitored, policy changes awaiting review,
research projects, and report drafts. A research board could list multi-tenant
isolation, financial workflow integrity, AI application permissions, and API
authorization. These are proposed screens. Example values such as 124 programs,
12 policy updates, 18 projects, or 4 pending reviews are fictional. Any bounty
chart must use actual permitted records and distinguish received, pending, and
rejected rewards; illustrative euros are not earnings estimates.

## Commercial assurance application

Organizations need confidence and repeatable engineering practice for their own
software. A customer supplies architecture documentation, permission models,
synthetic fixtures, and approved security properties. The product hypothesis is
that it can help engineers document invariants, design controlled assurance
studies, evaluate changes, identify regressions in approved test environments,
review evidence, and maintain reproducible verification records.

| Private research capability | Commercial equivalent |
|---|---|
| Program policy records | Organization security-policy management |
| Architecture notes | Software architecture assurance models |
| Personal research notebook | Collaborative investigation workspace |
| Security invariant library | Versioned enterprise security properties |
| Controlled synthetic laboratory | Internal isolated assurance environment |
| Advisory evidence critique | Evidence review for approved customer studies |
| Research change notes | Regression tracking for owned applications |
| Report drafts | Enterprise assurance and remediation reports |
| Research outcome analysis | Security engineering effectiveness measures |
| Research governance | Organization audit and assurance controls |

These are hypotheses, not current capabilities or automated-assurance claims.
Customer document ingestion, integrations, and regression monitoring need
separate data and authorization designs.

### Shared example: multi-tenant SaaS

The common property is that a tenant cannot access another tenant's private
information without an explicit sharing grant.

- **Private:** study the property with fictional users and resources, an
  independently defined oracle, and reproducible methodology; later apply the
  expertise in separate, explicitly authorized human research.
- **Commercial:** a SaaS team supplies its architecture and access model, creates
  synthetic tenant fixtures, and uses reviewed assurance studies for proposed
  changes and regressions in its own controlled environment.

The property and general verification method may be shared after review.
Private observations and customer evidence cannot be substituted for each other.

## Editions under consideration

| Edition | Intended user | Potential scope | Status |
|---|---|---|---|
| AVRP Private | Founder | Private program records, notebook, permitted outcome tracking | Planned; not implemented |
| AVRP Researcher | Independent researchers/consultants | Research notes, controlled labs, reproducibility, drafts | Commercial hypothesis |
| AVRP Team | Engineering/security teams | Collaboration, application models, properties, assurance | Commercial hypothesis |
| AVRP Enterprise | Fintech, SaaS, AI application organizations | Private deployment, governance, integrations, access control | Later hypothesis |

UX, workflow, integrations, and terms can differ by edition. Do not fork shared
safety controls or weaken an essential assurance feature to preserve private
advantage. A customer product must be valuable on its own merits. No percentage
of shared functionality is estimated before code and customer requirements exist.

## Shared software, separate data

The core is a code/release boundary, not a shared data plane. The private
deployment and each commercial operating environment have separate databases,
credentials, evidence storage, identities, encryption keys, research records,
and runtime permissions. Commercial tenant isolation is an additional boundary
inside the commercial deployment. Do not use a shared mutable database or
cross-edition service identity.

Reviewed software releases and general-purpose methods may cross environments.
Moving an artifact requires owner, rights, license, classification,
confidentiality, purpose, and approval review with an audit record. Customer
data and confidential program information are excluded from pooled analytics,
benchmarks, and model training by default.

| Capability or information | General commercial availability |
|---|---|
| Orchestration and evidence-management software | Yes, after release/security review |
| General security-property library | Yes, with provenance/license review |
| Synthetic laboratory and reference methods | Yes, after safety/license review |
| Architecture modeling and reporting software | Yes |
| Founder notebook and bounty records | No |
| Confidential program information | No by default; rights and terms govern |
| Unpublished findings/proprietary observations | No |
| Program- or customer-specific evidence | No, unless explicitly licensed for a stated purpose |

## Founder-led product learning

For each workflow problem, ask whether it is investigation-specific or a
repeatable engineering problem. General problems become product hypotheses.
Use private workflow evidence and customer discovery separately. Do not put
confidential research into demos or use customer material for private research
without explicit authorization. Customer interviews can begin before the
platform is finished.

## Revenue hypotheses (illustrative arithmetic only)

Bounty rewards depend on human research, program rules, duplication, acceptance,
and payout. Subscription and consulting revenue also require validation.

An example scenario uses 5 submitted reports/month, 20% paid acceptance, and
€1,500 mean reward conditional on payment: `5 × 0.20 × €1,500 = €1,500`
expected rewards/month. This is not a forecast.

For the example subscription assumptions, 50 individuals × €49/month = €2,450
and 10 teams × €499/month = €4,990, for €7,440 scenario MRR. Adding the expected
reward arithmetic gives €8,940 gross monthly revenue-equivalent. Subtracting
€1,800 stated monthly operating expenses gives €7,140 scenario surplus before
taxes and unmodeled costs. Inputs are fictional. The arithmetic excludes churn,
acquisition costs, delays, failed reports, labor, compensation, tax, and other
costs. Do not use it as a financial plan or public claim.

| Dimension | Private bounty activity | Commercial AVRP |
|---|---|---|
| Revenue | Accepted human-submitted reports | Subscriptions and scoped contracts |
| Predictability | Low | Unknown until validated |
| Primary resource | Researcher time | Product development/customer acquisition |
| Scaling limit | Research capacity and outcomes | Delivery, support, retention, sales |
| Long-lived asset | Expertise and permitted knowledge | Reviewed software, IP provenance, relationships |

Optional defensive consulting requires separate scope and data terms. Neither
revenue stream is guaranteed.

## Market discovery and sequencing

Initial segments to test, not claims of demand:

1. Fintechs: transaction integrity, authorization, reconciliation, distributed
   workflow assurance.
2. Multi-tenant SaaS: tenant isolation and security regression concerns.
3. AI application companies: tool permissions, memory isolation, protected data.

Interview prospective customers early about workflow, failure cost, decision
makers, current alternatives, data restrictions, procurement, and willingness
to pay. Do not build enterprise integrations or billing before a repeated
problem and pilot path are evidenced.

| Suggested phase | Private research | Commercial learning/build |
|---|---|---|
| Months 1–3 | Establish and measure founder workflow | Shared core foundation; early interviews |
| Months 4–6 | Evaluate research productivity and quality | Identify reusable needs; test a narrow assurance hypothesis |
| Months 7–9 | Continue separately authorized research | Scoped design-partner/pilot discovery if demand exists |
| Months 10–12 | Improve methods and preserve private records | Consider paid release after security/value gates |
| Year 2 | Maintain private research capability | Expand only if evidence supports retention and delivery |

This is sequencing guidance, not a delivery or revenue forecast. Work can run
in parallel when dependencies allow.

## Other founder projects and decision gates

AVRP and Oraculum Research may share generic engineering lessons only after IP,
license, and data review. Their identities, credentials, data, findings,
investment records, and execution privileges remain separate.

Before a private pilot, decide what program metadata and outcomes may be
retained. Before a commercial pilot, define data ownership, authorized scope,
environment boundaries, retention, support, and incident responsibilities.
Before productizing an edition, test the customer problem and willingness to
pay. Track actual cost, labor, evidence quality, and retention rather than
illustrative projections.
