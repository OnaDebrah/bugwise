# Autonomous Vulnerability Research Platform (AVRP)

## Master Blueprint and Engineering Governance

**Version:** 1.0.0 — proposed baseline  
**Date:** 27 December 2026  
**Prepared for:** Onassis Debrah  
**Status:** Design specification; not an implemented product or certification  
**Classification:** Internal development blueprint  
**Recommended initial deployment:** Private, single-operator research workspace with an isolated synthetic laboratory

---

## Contents

1. [Executive mandate](#1-executive-mandate)
2. [Product and research scope](#2-product-and-research-scope)
3. [Non-negotiable engineering governance](#3-non-negotiable-engineering-governance)
4. [System architecture](#4-system-architecture)
5. [Domain model and module contracts](#5-domain-model-and-module-contracts)
6. [Database and storage design](#6-database-and-storage-design)
7. [Authorization, security and privacy](#7-authorization-security-and-privacy)
8. [Research taxonomy and methodology](#8-research-taxonomy-and-methodology)
9. [Mathematical foundations](#9-mathematical-foundations)
10. [Controlled research laboratory](#10-controlled-research-laboratory)
11. [AI-assisted research orchestration](#11-ai-assisted-research-orchestration)
12. [Evidence, reporting and learning](#12-evidence-reporting-and-learning)
13. [Dashboard and user experience](#13-dashboard-and-user-experience)
14. [Technology and repository strategy](#14-technology-and-repository-strategy)
15. [API, events and reliability contracts](#15-api-events-and-reliability-contracts)
16. [Testing, evaluation and quality gates](#16-testing-evaluation-and-quality-gates)
17. [Deployment, observability and operations](#17-deployment-observability-and-operations)
18. [Implementation roadmap and backlog](#18-implementation-roadmap-and-backlog)
19. [Commercial strategy and economics](#19-commercial-strategy-and-economics)
20. [Research agenda and intellectual property](#20-research-agenda-and-intellectual-property)
21. [Governance registers and release checklist](#21-governance-registers-and-release-checklist)
22. [Reference reading and decision log](#22-reference-reading-and-decision-log)

---

## 1. Executive mandate

### 1.1 Vision

Build a research operating system that helps a software-security researcher understand application architecture, articulate security properties, perform reproducible experiments in isolated authorized environments, assess evidence and communicate findings responsibly. The platform should improve the quality of research decisions rather than maximize the number of alerts.

The central research question is:

> How can a computational system efficiently identify and evaluate violations of software security properties, given incomplete information, bounded resources, and explicit limits on authority?

AVRP combines deterministic workflow software, formal models, controlled experimentation, evidence management, and carefully bounded AI assistance. Its initial value proposition is **research quality, reproducibility, and security assurance**, not unattended penetration testing.

### 1.2 Strategic fit

The founder's Scala, ZIO, Kafka, Python, backend architecture, quantitative modelling and computational engineering experience suggests an initial focus on:

- API contracts, authorization and business-process correctness.
- Distributed state machines, event processing, idempotency and consistency.
- AI application permissions, document access, and tool governance.
- Financial-domain invariants in synthetic applications.

Oraculum Research and AVRP can share general-purpose experiment records, provenance, resource accounting and statistical evaluation concepts. They must not share live credentials, datasets, security findings or execution privileges. AVRP should have its own domain model, identity boundaries and infrastructure.

### 1.3 Outcomes and non-goals

| Outcome | Acceptance signal |
|---|---|
| Program policy intelligence | The operator can review dated program information and differences between revisions. |
| Research organization | Every hypothesis links to a model, property, supporting observation and review history. |
| Controlled experimentation | Every executable experiment is restricted to a registered isolated lab and synthetic fixtures. |
| Reliable assurance | Independent ground truth and held-out benchmark cases measure precision and coverage. |
| Evidence quality | A qualified reviewer can understand the conclusion and reproduce the lab result. |
| Commercial optionality | Product value can be evaluated without assuming bounty income. |

Non-goals for version 1: Internet-scale scanning; automated probing or validation against public websites; mass enumeration of third-party assets; automated exploit generation; credential acquisition; evasion; persistence; production-data collection; automatic report submission; claims of general autonomous vulnerability discovery. Program listings are an administrative intelligence source, not a target execution queue. External research, if pursued independently, is subject to the applicable program's rules and remains outside this platform's executable workflow.

## 2. Product and research scope

### 2.1 Capability levels

| Level | Capability | Initial decision |
|---|---|---|
| 0 | Manual research notebook and documents | Implement first |
| 1 | Deterministic program records, reviews, job coordination | Implement |
| 2 | Automated synthetic experiments using reviewed test templates | Implement after lab isolation passes |
| 3 | AI-assisted interpretation and evidence critique | Implement after deterministic controls |
| 4 | Adaptive allocation among approved synthetic experiments | Research-only; gated |
| 5 | Autonomous activity against external systems | Not a product capability |

Autonomy is an explicit vector, not a marketing label: scheduling autonomy, analytical autonomy, experiment autonomy and reporting autonomy are independent. Increasing one must never increase another implicitly.

### 2.2 User personas

- **Researcher:** curates programs, defines properties, creates a lab study, reviews results.
- **Lab engineer:** builds and signs fixtures, defines expected behavior and independent labels.
- **Security reviewer:** approves templates, verifies evidence and challenges claims.
- **Compliance administrator:** maintains permissions, retention, access and stop controls.
- **Product administrator:** manages deployment and billing metadata, without access to confidential research by default.

One operator may initially hold multiple roles. The application must preserve role separation logically. A second independent reviewer is required before external commercialization claims and any enterprise assurance deliverable that requires independence.

### 2.3 Product boundaries

Three separate workspaces:

1. **Program intelligence:** public or manually authorized metadata, policy revision review, administrative research notes. No credentials or executable target entries.
2. **Research laboratory:** exclusively owner-controlled synthetic applications, reviewed experiments, versioned test fixtures, ground truth.
3. **Evidence workspace:** controlled lab evidence, manually authored research notes and report drafts. No automatic external submission.

Import of customer-provided documentation for defensive analysis requires a separate engagement, documented rights, classification and data handling agreement. It does not activate network testing.

### 2.4 Lifecycle and definitions

An observation is a factual recorded measurement. A hypothesis is a falsifiable statement. A candidate is a conclusion supported by initial evidence. A validated lab finding has reproducible evidence, established impact in the model and independent review. A report draft is a reviewed communication artifact; it is not proof of a real-world vulnerability or a guarantee of bounty eligibility.

## 3. Non-negotiable engineering governance

### 3.1 Principles

| ID | Rule |
|---|---|
| G-01 | Deny by default. Missing or ambiguous authority blocks execution. |
| G-02 | Network execution is restricted to isolated registered lab services. |
| G-03 | Program listings never become executable destinations. |
| G-04 | Policy checks occur before scheduling, at worker start and at each mediated lab operation. |
| G-05 | AI suggestions have no authority to alter scope, credentials, permissions or execution controls. |
| G-06 | Synthetic data is the default; real-world secrets and personal data are prohibited in fixtures. |
| G-07 | Experiments are versioned, reproducible, resource-bounded and stoppable. |
| G-08 | Every finding must distinguish observation, hypothesis, evidence, uncertainty and review outcome. |
| G-09 | Audit records are tamper-evident and protected from ordinary application modification. |
| G-10 | No automatic external disclosure or submission. |
| G-11 | Security boundary regressions stop releases. |
| G-12 | Tenant/workspace isolation takes precedence over convenience or performance. |
| G-13 | Operator-facing financial projections are illustrative, not income guarantees. |
| G-14 | Training and evaluation partitions remain independent; retrospective tuning is disclosed. |

### 3.2 Roles and approvals

| Decision | Responsible | Accountable | Consulted |
|---|---|---|---|
| Product baseline and roadmap | Founder | Founder | Reviewer |
| Lab fixture change | Lab engineer | Security reviewer | Researcher |
| Experiment template approval | Lab engineer | Security reviewer | Policy administrator |
| Retention and classifications | Policy administrator | Founder | Privacy adviser if needed |
| Evidence verdict | Researcher | Security reviewer | Lab engineer |
| Release go/no-go | Maintainer | Founder | Security reviewer |
| Incident response | Operator | Founder | Security reviewer |

Approval artifacts include actor identity, declared role, decision, rationale, timestamp, artifact digest and review expiry. No self-approval of high-impact scope or boundary changes in multi-user deployments.

### 3.3 Change management

Use architecture decision records (ADRs), semantic versioning, pull requests, reviewed migrations and release notes. The authorization boundary, evidence retention, model permission model and job-runner interface are protected modules. Changes to them require a threat-model delta, tests and documented approval. Block merging on failing boundary tests. Never ship unreviewed execution templates.

### 3.4 Risk register (initial)

| Risk | Likelihood | Impact | Control | Owner |
|---|---|---|---|---|
| Lab workload escapes to public network | Medium | Critical | Network isolation, egress denial, immutable execution environment, boundary tests | Lab engineer |
| Scope interpretation is stale | High | High | Revision history, review expiry, no execution mapping | Policy administrator |
| Model produces false claims | High | High | Structured evidence, independent reviewer, abstention | Researcher |
| Confidential records leak across workspaces | Medium | Critical | RLS, object isolation, dedicated credentials, tests | Maintainer |
| Fixture ground truth is flawed | Medium | High | Independent oracle and paired controls | Reviewer |
| Bounty returns disappoint | High | Medium | Stage investment, track actual outcomes, alternative product validation | Founder |
| Dependency compromise | Medium | High | Pinning, provenance, vulnerability review and least privilege | Maintainer |
| Unbounded compute consumption | Medium | Medium | Quotas, per-run budgets, deadlines, cancellation | Operator |

Review monthly and before every major release. These are qualitative planning assessments, not measured incident probabilities.

## 4. System architecture

### 4.1 Logical topology

```mermaid
flowchart TD
  U[Researcher and reviewer] --> UI[Next.js dashboard]
  UI --> API[Scala API and identity]
  API --> PG[(PostgreSQL)]
  API --> CAT[Program policy catalog]
  API --> MODEL[Model and invariant registry]
  API --> ORCH[Study orchestration]
  CAT --> PG
  MODEL --> PG
  ORCH --> POLICY[Deterministic policy decision service]
  POLICY --> Q[Durable lab job queue]
  Q --> WORKER[Isolated lab runner]
  WORKER --> LAB[Owner-controlled synthetic fixtures]
  WORKER --> STORE[(Evidence object store)]
  WORKER --> EVENTS[Audit and outbox]
  ORCH --> AI[AI analysis adapter]
  AI --> ORCH
  STORE --> REVIEW[Evidence and report review]
  REVIEW --> UI
  EVENTS --> PG
```

Arrows represent logical data flow, not network permissions. The AI adapter cannot contact the lab runner or policy administration interface. Program intelligence has no route into the experiment destination registry. The lab worker receives only approved template IDs, fixture IDs, immutable digests and bounded parameters.

### 4.2 Trust zones

| Zone | Components | Network and authority |
|---|---|---|
| A: UI | Browser, reverse proxy | Authenticated API only |
| B: Control plane | API, catalog, policy, orchestrator | Database and mediated services |
| C: Analysis | AI adapter | Approved redacted inputs; narrowly permitted inference endpoint |
| D: Lab plane | Runner, synthetic application and fixtures | Isolated internal network; no public egress |
| E: Data plane | PostgreSQL, object storage, audit archive | Service-specific identities |
| F: Administrative ingestion | Manual import or approved metadata feed adapter | Approved data provider only; not connected to lab execution |

Production policy enforcement is deterministic. The lab boundary is independently enforced by infrastructure; a successful application-level permission check cannot open an external network route. Isolate fixture images and artifact builds from runtime execution.

### 4.3 Control-plane design

Start as a modular Scala service with PostgreSQL transactions, an outbox and a bounded worker pool. Python is a separate narrow analysis/test-support service rather than a second general-purpose orchestrator. External brokers and graph stores are later scale decisions, not MVP preconditions.

Each durable state transition writes the domain record and outbox event in one transaction. Workers are at-least-once consumers, so experiment result publication must be idempotent. A crash during a lab job does not imply the job completed; mark it interrupted and reevaluate the current permit before repeating a synthetic experiment.

### 4.4 Execution safety lifecycle

Draft study → reviewed template → registered fixture version → resource budget → governance check → queued → permission recheck → isolated execution → result assessment → independent review → closed.

Transitions to failed, cancelled, expired or quarantined are allowed from appropriate nonterminal states. Cancelling a job revokes its active permit and stops further lab operations. A completion arriving after revocation is quarantined pending review.

## 5. Domain model and module contracts

### 5.1 Core domain entities

| Entity | Meaning |
|---|---|
| Workspace | Isolation and ownership unit |
| Program / PolicyRevision | Administrative listing and reviewed terms snapshot |
| Model / ModelVersion | Description of a synthetic application's components and trust assumptions |
| Property | Expected security or correctness invariant |
| FixtureVersion | Signed, immutable lab configuration and ground-truth version |
| TemplateVersion | Reviewed executable synthetic test contract |
| Study / Hypothesis | Research objective and falsifiable question |
| Permit | Time-limited approval for a particular synthetic run |
| Run / Measurement | Execution record and typed observation |
| Evidence | Immutable content record with provenance and classification |
| Finding / Review | Research conclusion and reviewer verdict |
| LedgerEvent | Auditable record of policy and domain transitions |

### 5.2 Module specifications

| Module | Inputs | Outputs | Acceptance criteria |
|---|---|---|---|
| Catalog | Manually imported or permitted program metadata | Normalized program records | Idempotent import; source and timestamp preserved; invalid records quarantined |
| Policy revisions | Terms snapshot and reviewer notes | Versioned administrative history | Original scope syntax retained; no inferred permission from wildcard or redirect |
| Opportunity notebook | Research themes, capacity, subjective estimates | Administrative backlog | No automatic probing, destination selection or execution link |
| Model registry | Owner-authored diagrams, schemas, fixture manifests | Versioned component and relationship graph | Model provenance and uncertainty visible; schema validated |
| Property registry | Property definition, scope, oracle specification | Immutable property version | Positive and negative controls; owner and reviewer recorded |
| Fixture registry | Signed lab build and synthetic data manifest | Approved immutable fixture reference | Denied if external dependency or personal data found; network boundary verified |
| Study manager | Research question and approved catalog of lab models | Hypotheses, acceptance criteria | Hypotheses must state expected result and disconfirming evidence |
| Permit service | Workspace, template, fixture, budget, approvals | Allow/deny record and expiring run permit | Deny on mismatch, expiry, revocation or service uncertainty |
| Scheduler | Valid permit and opaque references | Durable job | Quota-aware; no arbitrary commands, hosts or URL inputs |
| Lab runner | Verified permit and immutable artifacts | Typed measurements and run outcome | Sandboxed, no arbitrary code or external access; timeout enforced |
| AI analysis | Redacted model snapshots and structured notes | Proposed interpretation or critique | No execution privileges; schema validation; grounded citations or abstention |
| Evidence store | Lab artifacts and metadata | Content digest, access-controlled reference | Hash verified, retention applied, secrets screened |
| Review and reporting | Evidence, property, hypothesis and verdict | Approved report draft | Reviewer identity, limitations, reproduction metadata; no automatic sending |
| Learning analytics | Labeled synthetic benchmark results and cost | Metrics, calibration and resource summaries | Split integrity, confidence intervals, no confidential pooling |

### 5.3 Typed interfaces

Illustrative domain contracts; actual Scala types will be finalized in implementation.

```scala
final case class Budget(maxSeconds: Int, maxMemoryMiB: Int,
                        maxOperations: Int)
final case class LabReference(fixtureVersionId: java.util.UUID,
                              digest: String)
final case class RunProposal(workspaceId: java.util.UUID,
                             studyId: java.util.UUID,
                             templateVersionId: java.util.UUID,
                             fixture: LabReference,
                             budget: Budget)
enum Decision:
  case Deny(reasonCode: String)
  case Permit(permitId: java.util.UUID, expiresAt: java.time.Instant)
```

A proposal cannot express a hostname, URL, shell command, runtime image name, proxy or credential. Resolve approved references inside the trusted controller. Template parameters are schema-validated values specific to synthetic fixtures, never arbitrary executable text.

### 5.4 Configuration and extension contract

A plugin is not implicitly trusted. Extensions are registered with a digest, compatibility version, data classifications, resource requirements, owner, reviewed capabilities and an expiry. In MVP, extensions may add administrative import formats or analytical schemas; executable templates require a separately reviewed, immutable lab release. No dynamically loaded external code at runtime.

## 6. Database and storage design

### 6.1 Relational schema

Use PostgreSQL, UUID primary keys, UTC timestamps, typed states, explicit workspace ownership and immutable version tables. The following is a logical schema; it is not an executed migration. Every workspace-owned foreign key must include the workspace ID. A deployment migration must test constraints and row-level isolation before use.

| Table | Principal columns (besides workspace_id where applicable) | Relations / constraints |
|---|---|---|
| workspaces | id, name, status, created_at | Unique id |
| principals | id, subject, status, created_at | Unique identity-provider subject |
| memberships | workspace_id, principal_id, role | Unique workspace/principal/role |
| programs | id, provider, external_key, display_name, status | Unique workspace/provider/external_key |
| policy_revisions | id, program_id, version, source_uri, content_digest, observed_at, review_state, reviewed_by, review_until | Unique workspace/program/version |
| policy_clauses | id, revision_id, clause_type, original_text, interpretation, confidence | Original clause immutable |
| application_models | id, name, description | Owner-controlled models only |
| model_versions | id, model_id, version, digest, manifest, created_at | Unique model/version |
| model_nodes | id, model_version_id, node_type, label, metadata | Version scoped |
| model_edges | id, model_version_id, from_node, to_node, relation | Both endpoints within same model version |
| properties | id, key, family, title | Unique workspace/key |
| property_versions | id, property_id, version, assertion, assumptions, oracle_spec, digest, review_state | Approved versions immutable |
| fixtures | id, name, classification | Synthetic-only |
| fixture_versions | id, fixture_id, model_version_id, version, image_digest, data_digest, manifest, approved_at, revoked_at | Immutable approved manifest |
| templates | id, key, title | Reviewed lab test definitions |
| template_versions | id, template_id, property_version_id, version, code_digest, parameter_schema, max_budget, approval_state | No dynamic external code |
| studies | id, title, model_version_id, owner_id, status, created_at | State machine |
| hypotheses | id, study_id, property_version_id, statement, assumptions, prediction, disconfirmation, confidence, status | Confidence bounded 0–1 |
| approvals | id, artifact_type, artifact_id, artifact_digest, reviewer_id, decision, rationale, expires_at | Append-only; artifact type and existence checked |
| permits | id, study_id, template_version_id, fixture_version_id, budget, state, issued_at, expires_at, revoked_at | Permit must bind exact versions |
| jobs | id, permit_id, idempotency_key, status, leased_until, attempts | Unique workspace/idempotency_key |
| runs | id, job_id, attempt, seed, runtime_digest, state, started_at, ended_at, cost_units | Unique job/attempt |
| measurements | id, run_id, metric_key, value_json, unit, validity, measured_at | Typed metric schema validated |
| evidence | id, run_id, object_key, sha256, media_type, size_bytes, classification, retention_until | Content integrity and workspace isolation |
| findings | id, study_id, hypothesis_id, conclusion, impact, limitations, state | Human-reviewed conclusions |
| finding_evidence | finding_id, evidence_id | Composite workspace-scoped key |
| reviews | id, finding_id, reviewer_id, verdict, rationale, created_at | Append-only |
| report_drafts | id, finding_id, revision, body_digest, object_key, state | Immutable revisions; no send state |
| benchmark_labels | id, fixture_version_id, property_version_id, expected_label, partition, label_source | Unique fixture/property/label version |
| model_invocations | id, study_id, model_identifier, prompt_digest, input_classification, output_digest, tokens, status | Never store raw secrets |
| audit_events | id, actor_id, action, resource_type, resource_id, outcome, reason_code, occurred_at, prev_hash, event_hash | Append-only; archived and checkpointed |
| outbox | id, event_type, schema_version, aggregate_id, payload, occurred_at, published_at | Transactional event dispatch |
| provider_imports | id, provider, source_ref, digest, status, observed_at | No execution destinations |

Do not use polymorphic foreign keys without enforcing their referenced objects: approvals and audit references may be immutable snapshots, but application validation must check the actual object type and workspace before creating an approval.

### 6.2 Illustrative DDL fragment

```sql
CREATE TABLE workspaces (
  id uuid PRIMARY KEY,
  name text NOT NULL,
  created_at timestamptz NOT NULL DEFAULT now()
);

CREATE TABLE lab_fixture_versions (
  workspace_id uuid NOT NULL REFERENCES workspaces(id),
  id uuid NOT NULL,
  name text NOT NULL,
  version int NOT NULL CHECK (version > 0),
  artifact_digest text NOT NULL CHECK (artifact_digest ~ '^[a-f0-9]{64}$'),
  classification text NOT NULL CHECK (classification = 'synthetic'),
  approved_at timestamptz,
  revoked_at timestamptz,
  PRIMARY KEY (workspace_id, id),
  UNIQUE (workspace_id, name, version)
);

CREATE TABLE lab_template_versions (
  workspace_id uuid NOT NULL REFERENCES workspaces(id),
  id uuid NOT NULL,
  digest text NOT NULL CHECK (digest ~ '^[a-f0-9]{64}$'),
  parameter_schema jsonb NOT NULL,
  approved_at timestamptz,
  revoked_at timestamptz,
  PRIMARY KEY (workspace_id, id)
);

CREATE TABLE lab_permits (
  workspace_id uuid NOT NULL REFERENCES workspaces(id),
  id uuid NOT NULL,
  fixture_version_id uuid NOT NULL,
  template_version_id uuid NOT NULL,
  issued_at timestamptz NOT NULL,
  expires_at timestamptz NOT NULL,
  revoked_at timestamptz,
  max_seconds int NOT NULL CHECK (max_seconds > 0),
  max_operations int NOT NULL CHECK (max_operations > 0),
  PRIMARY KEY (workspace_id, id),
  FOREIGN KEY (workspace_id, fixture_version_id)
    REFERENCES lab_fixture_versions(workspace_id, id),
  FOREIGN KEY (workspace_id, template_version_id)
    REFERENCES lab_template_versions(workspace_id, id),
  CHECK (expires_at > issued_at)
);

CREATE TABLE lab_jobs (
  workspace_id uuid NOT NULL REFERENCES workspaces(id),
  id uuid NOT NULL,
  permit_id uuid NOT NULL,
  idempotency_key text NOT NULL,
  state text NOT NULL CHECK (state IN
    ('queued','running','completed','failed','cancelled','expired','quarantined')),
  PRIMARY KEY (workspace_id, id),
  UNIQUE (workspace_id, idempotency_key),
  FOREIGN KEY (workspace_id, permit_id)
    REFERENCES lab_permits(workspace_id,id)
);
CREATE INDEX lab_jobs_queue_idx ON lab_jobs(workspace_id,state);

ALTER TABLE lab_jobs ENABLE ROW LEVEL SECURITY;
ALTER TABLE lab_jobs FORCE ROW LEVEL SECURITY;
CREATE POLICY lab_jobs_workspace ON lab_jobs
  USING (workspace_id = nullif(current_setting('app.workspace_id', true),'')::uuid)
  WITH CHECK (workspace_id = nullif(current_setting('app.workspace_id', true),'')::uuid);
```

This fragment demonstrates ownership and referential integrity; it does not by itself enforce approval freshness, role authorization, state transitions or infrastructure isolation. Use a non-owner, non-superuser application identity without BYPASSRLS. Set workspace context only in an authenticated, transaction-scoped trusted API path and reset pooled connections. Add equivalent RLS to every workspace-owned table. The complete migration will require identities, studies, approved artifact versions, permit budgets, audit records and transaction-safe revocation checks.

### 6.3 Indexes and lifecycle

Index policy revisions by program and observed_at; studies by workspace/status; jobs by state/lease expiry; runs by job and time; evidence by run and retention; audit by workspace/time. Do not index confidential raw evidence into a shared search service. Store binary artifacts in isolated object-store namespaces with encryption, deny public access and use short-lived authorized reads. Keep checksums in PostgreSQL.

Illustrative retention defaults: synthetic job artifacts 90 days; reviewed synthetic evidence 365 days; administrative policy records while useful; audit checkpoints 365 days. Configure shorter retention where required. Retention for customer data is contract-specific. Implement deletion, backup expiry, and legal-hold exceptions as governed lifecycle operations, not unrestricted admin queries.

### 6.4 Knowledge graph

Represent components, principals, actions, resources and policies in relational nodes and edges. Example relations: OWNS, ROUTES_TO, DEPENDS_ON, CAN_READ, PRODUCES, CONSUMES, TRUSTS. Annotate edges with provenance, confidence and model version. A graph is a model of documented relationships, not a proof of runtime enforcement. For MVP, use recursive SQL and an application graph renderer; adopt a graph database only after measured demand.

## 7. Authorization, security and privacy

### 7.1 Program information handling

Adapters may import terms and metadata only through permitted channels or manual import. Maintain the source, retrieval date, original wording and reviewer interpretation. Scope entries remain opaque administrative records. Preserve explicit exclusions and uncertainty. A program's availability or a company's public documentation is not permission. Do not convert wildcards, redirected hosts, discovered assets or identifiers into authorization.

### 7.2 Permit decision matrix

| Check | Deny condition |
|---|---|
| Actor | Missing membership or required role |
| Workspace | Inactive, suspended or mismatched context |
| Destination | Not a registered isolated synthetic fixture |
| Artifact | Digest mismatch, unreviewed, revoked or expired version |
| Study | Closed, suspended or mismatched ownership |
| Template | Not explicitly approved for that fixture and property |
| Approval | Missing, stale, inconsistent digest |
| Budget | Absent, invalid, exhausted or exceeds configured maximum |
| Infrastructure | Isolation or mediation health unknown |
| System | Global or workspace stop enabled |
| Data | Prohibited classification or external side effect requested |

The decision service returns a structured reason code and audit ID. It fails closed if the database, policy service or registry is unavailable. Revoke permits when relevant template/fixture approvals change. No user-editable flag can switch an isolated lab runner into an external tester.

### 7.3 Enforcement layers

- Identity: authenticated session, role checks and MFA for privileged accounts where supported.
- Control plane: explicit policy decision, composite ownership, typed requests, secure defaults.
- Runtime: immutable approved containers, non-root worker, read-only filesystem where practical, no host socket or host credential mount, bounded CPU/memory/time.
- Network: independent default-deny egress; isolated internal service namespace; deny host network and cloud metadata; no unrestricted resolver or proxy.
- Evidence: credentials scoped per workspace, encryption and redaction, audit of reads and exports.
- Human: review and change control; clear stop button and incident escalation.

Lab image acquisition/build is separate from execution. Enforce artifact digests and approved registry sources at deployment time. Local Docker networks alone should not be assumed sufficient for production-grade isolation; test enforceability on the chosen host.

### 7.4 Threat model

Protect credentials, policy state, model outputs, fixture integrity, benchmark labels, evidence and audit logs. Relevant adversaries include a compromised plugin, malicious imported text, compromised fixture, tenant attempting cross-workspace access, malicious insider and unintended AI instruction execution.

| Trust boundary | Threat | Mitigation |
|---|---|---|
| Import → catalog | Untrusted content posing as instructions | Parse as data; no execution; sanitize rendering |
| UI → API | Confused deputy or privilege escalation | User/workspace binding, request validation, authorization |
| AI → orchestrator | Untrusted proposal mistaken for permission | Typed output, provenance, independent policy decision |
| Control → lab | Arbitrary destination or command | Opaque registered references only; network isolation |
| Lab → evidence | Poisoned or oversized artifacts | Content limits, schema checks, quarantine, safe viewer |
| Evidence → AI | Secret disclosure | Classification gate, redaction and deny-by-default export |
| Benchmark → learning | Ground truth contamination | Frozen partitions, independent label custody |

Evidence hashes establish integrity relative to captured bytes, not truthfulness. Use signed or externally archived checkpoints to detect unauthorized audit history changes; protect signing keys separately.

### 7.5 Incident playbook

1. Stop affected workspace and revoke active permits; invoke emergency stop for systemic incidents.
2. Isolate runner and preserve minimal necessary audit and affected artifact references.
3. Identify boundary, affected workspaces and data classifications; avoid collecting unrelated data.
4. Escalate to accountable owner and designated privacy/security adviser where relevant.
5. Rotate affected credentials, repair controls, verify regression tests.
6. Resume only after documented security review and approval.
7. Record lessons and update threat model. Applicable external notification duties must be assessed separately with qualified advice.

## 8. Research taxonomy and methodology

### 8.1 Initial property library

| Family | Security property | Synthetic fixture and oracle |
|---|---|---|
| Authentication | Only correctly verified identities become authenticated | Mock identity provider with expected decisions |
| Authorization | Each operation satisfies declared role/object policy | Synthetic roles and objects with independent policy matrix |
| Tenant isolation | Private resources remain within their tenant | Two fictional tenants and explicit sharing control |
| Data minimization | Outputs contain only declared fields | Schema-based output oracle on synthetic records |
| Business logic | Workflow states and transitions remain valid | Toy approval and ledger state machines |
| Concurrency | Idempotency and conservation hold under modeled interleavings | Local deterministic event simulator |
| Distributed consistency | Reconciled state satisfies stated invariants | Mock producer and consumer with synthetic events |
| API contracts | Operations respect declared schemas and policy | Owner-written API fixtures and typed contract checks |
| Cryptographic design | Required lifecycle and integrity properties are present | Test-only keys and independently reviewed configuration |
| Deployment configuration | Runtime permissions match approved baseline | Local manifest validation |
| Dependency provenance | Artifacts match reviewed version and digest | Synthetic dependency registry or offline manifest |
| AI retrieval access | Retrieval results respect fictional resource permissions | Synthetic corpus with explicit access labels |
| AI tool authority | Tools act only under delegated policy | Mock tools with no side effects |
| AI memory isolation | Session/workspace records remain appropriately isolated | Deterministic dummy conversation store |
| Privacy | Collection and retention follow declared policy | Fake records and controlled simulated clock |

The library uses stable internal identifiers (e.g., PROP-TENANT-001) and optional mapping to CWE, OWASP, ASVS and relevant verification requirements. These mappings are interpretative; do not claim a taxonomy item alone establishes a vulnerability or a compliance certification.

### 8.2 Scientific study protocol

1. Define the research question and explicit model boundaries.
2. Specify property, assumptions, prediction and disconfirming condition.
3. Select approved synthetic fixture and oracle before observing results.
4. Define controls, trial count, seed handling and metric.
5. Obtain approval for the reviewed template version.
6. Execute the bounded study in the lab.
7. Classify measurements, examine confounders and document uncertainty.
8. Require reproduction and independent review before a validated label.
9. Record negative and null results to counter selective reporting.

Detection is not diagnosis; diagnosis is not real-world impact. A counterexample in a simplified model applies only to that model unless independent evidence justifies a broader claim.

### 8.3 Property specification example

```yaml
id: PROP-LEDGER-001
version: 1
environment: isolated_synthetic_lab
title: Balance conservation
assumptions:
  - closed toy ledger
  - no fees, deposits, or withdrawals
  - integer minor units
property: sum_of_balances_after_equals_sum_before
oracle:
  source: independent_reference_ledger
  controls:
    - conservation_preserving_fixture
    - deliberately_inconsistent_synthetic_fixture
evidence:
  - fixture_digest
  - input_seed
  - expected_total
  - observed_total
  - trial_result
constraints:
  production_data: prohibited
  external_side_effects: prohibited
  human_review: required
```

No production endpoint or executable payload belongs in a property definition. Use separate reviewed lab templates to implement the abstract property.

## 9. Mathematical foundations

### 9.1 Transition-system semantics

Define a model M = (S, A, T, I, P), where S is states, A is abstract actions, T is a transition relation, I is a set of invariants and P is the modeled authorization predicate. Distinguish application authorization P from platform execution permission Q; Q is independently enforced and cannot be inferred from P.

A safety property is preserved when, for all reachable states s and modeled authorized transitions a to s', I(s) and P(s,a) imply I(s'). This expression alone does not capture all authorization violations: separately require that every successful protected operation has P(s,a) = true. Model checking may show a counterexample or bounded absence of one; it does not prove correctness outside the specified model.

Examples:

- Closed toy ledger conservation: Σᵢ Bᵢ(t+1) = Σᵢ Bᵢ(t), given no deposits, fees or withdrawals.
- Authorization decision consistency: every protected operation reported as successful must be permitted by the independently defined policy.
- Isolation: a private unshared object is readable only by authorized principals in its owner tenant.
- AI tool authority: effective actions are a subset of the intersection of delegated actions and governing application policy.
- Idempotency: repeating the same abstract operation identifier has the same final modeled state as applying it once, subject to declared preconditions.

### 9.2 Ground-truth classification

For known positive and negative synthetic examples, compute TP, FP, TN and FN. Report precision = TP/(TP+FP), recall = TP/(TP+FN), specificity = TN/(TN+FP), and balanced accuracy = (recall+specificity)/2. Treat undefined denominators as N/A. Report raw counts and uncertainty, not just percentages.

Example: 27 TP, 3 FP, 6 FN, 64 TN yields precision 90%, recall 81.8%, specificity 95.5%, balanced accuracy 88.7%. This is illustrative arithmetic, not measured AVRP performance.

Track separate abstentions. Report coverage = non-abstained decisions / total cases; show conditional accuracy and pessimistic/optimistic performance bounds for abstained cases if relevant. Use Wilson confidence intervals for binomial proportions (with the assumptions stated) or resampling by fixture family when observations are correlated.

### 9.3 Bayesian interpretation of synthetic research hypotheses

Let H denote a violated property in a known benchmark distribution and E the observed evidence. Posterior odds = prior odds × likelihood ratio, where likelihood ratio = Pr(E|H)/Pr(E|not H). Avoid treating dependent observations as independent. Estimate probabilities only from appropriate labeled lab data, and mark priors subjective when not empirically calibrated.

For illustrative independent evidence with prior 0.1 and likelihood ratio 5, posterior probability is 0.357. The model remains uncertain; a posterior is not a finding verdict.

Assess forecast calibration using the Brier score: mean((pᵢ − yᵢ)²), where y is binary ground truth. Report reliability bins, class balance, calibration split and confidence intervals. No claim of transfer to public systems without separately justified validation.

### 9.4 Information gain and lab budgeting

Within the **synthetic laboratory only**, choose among reviewed experiments to clarify uncertain properties. If E is an experiment observation, expected information gain is H(Y) − E[H(Y|E)], where H here denotes entropy and Y is a synthetic label. A conceptual planning objective is maximize expected information gain minus weighted compute cost, subject to approved templates, fixture isolation, reviewer checkpoints and hard compute limits.

Initial implementation uses fixed balanced benchmark suites rather than adaptive experiment selection. Compare any later adaptive method against random, round-robin and deterministic property-coverage baselines. Do not optimize acquisition or exploitation of external assets.

### 9.5 Research reproducibility and cost

Report measured wall time, CPU time, memory, operations, model-token use and reviewer time per study. Define cost per reproducible synthetic finding = total attributable study cost / count of independently reproduced findings; report N/A for zero findings. Avoid maximizing this ratio at the expense of false positives or benchmark coverage.

Use preregistered primary endpoints; record all trials and exclusions. Correct for multiple comparisons when making inferential claims across many properties (e.g., false discovery rate control under appropriate assumptions). Distinguish statistical significance from practical security impact.

### 9.6 Financial modelling

For a hypothetical independent manual bounty practice, let N be reviewed reports/month, q the paid fraction, R mean payment conditional on payment, and C monthly direct costs. Illustrative expectation E[net before tax] = N q R − C. This is not a forecast and does not model payout delays, duplicate reports, taxes or the value of time.

Track realized payments and time separately, not as platform performance labels. Use an explicit time valuation when deciding whether to invest further: estimated economic surplus = received revenue − direct cost − hours × opportunity cost per hour.

## 10. Controlled research laboratory

### 10.1 Target-free experiment environment

The laboratory is the empirical foundation of AVRP. It runs only self-authored or appropriately licensed intentionally vulnerable training applications and synthetic models, disconnected from public destinations. Build both correct and deliberately inconsistent versions so the system is tested on true negatives as well as positive cases.

| Lab suite | Baseline model | Research evidence |
|---|---|---|
| L1 Identity and authorization | Toy API with fictional users and explicit access matrix | Expected/observed authorization decisions |
| L2 Multi-tenant application | Fictional organizations, resources and explicitly shared controls | Resource access matrix and policy oracle |
| L3 Financial ledger | Integer balances, closed transfers and reconciliation | Conservation metrics and state snapshots |
| L4 Distributed workflow | Mock broker, producer and consumer, deterministic scheduler | Abstract event trace, terminal state and consistency oracle |
| L5 AI assistant | Mock model adapter, fake documents, local dummy tools | Permission decisions and simulated tool-call log |
| L6 Configuration assurance | Static service manifests and dummy dependency artifacts | Policy compliance measurements |

For instructional material, established training projects may supplement these custom models, provided their licenses and safe deployment conditions are reviewed. Keep their network isolated and do not repurpose lab templates to target third-party systems.

### 10.2 Fixture contract

A fixture version includes source revision, image digest, data digest, model version, synthetic-data declaration, component topology, deterministic seed policy, expected properties, test oracle provenance, lifecycle commands defined by reviewed implementation (not arbitrary user-supplied commands), allowed operations, cleanup procedure and approval status.

Use fictional names, synthetic identifiers and dummy data only. Standardize paired fixtures: correct implementation and intentionally inconsistent implementation with hidden independent label. Generate varied fixture families to reduce overfitting. Freeze held-out test families before any training.

### 10.3 Experiment authoring and execution records

| Stage | Artifact | Gate |
|---|---|---|
| Design | Study specification, property and oracle | Falsifiable and scoped to synthetic model |
| Review | Template and fixtures, immutable digests | Independent approval |
| Plan | Parameters from bounded schema, seed schedule and budget | Permit issued |
| Run | Start/end time, versions, measurements, resource usage | Isolation and active permit verified |
| Analyze | Comparison against oracle; invalid trial reasons | No unsupported inference |
| Replicate | Independent repeat or reviewer reproduction | Consistent interpretation |
| Archive | Evidence manifest, report draft, negative outcomes | Retention and access verified |

Each lab run executes in a clean fixture state. Make run seeds and environment versions available to reviewers, but preserve ground-truth labels behind a separate interface until the benchmark scoring phase.

### 10.4 Resource and isolation defaults

Proposed local MVP starting limits (tune through measured workloads): 60 seconds per standard trial, 512 MiB worker memory, maximum two concurrent jobs, bounded output size (10 MiB per artifact), 100 approved abstract operations per run. Long-running simulation requires a separately reviewed template and budget. These defaults are resource engineering limits, not permission to interact with external systems.

Emergency stop denies new permits, revokes active permits, cancels queued jobs and terminates active isolated workloads. Validate cancellation under failure conditions and confirm no residual fixture state or credentials persist.

## 11. AI-assisted research orchestration

### 11.1 Division of responsibility

| Assistant role | Allowed inputs | Output | Prohibited |
|---|---|---|---|
| Model analyst | Approved model snapshot | Proposed graph annotations and uncertainty | External discovery |
| Property analyst | Property library and study notes | Suggested property interpretation | Permission grants |
| Study reviewer | Synthetic hypothesis and experiment specification | Critique of assumptions and controls | Code execution or automatic approval |
| Evidence reviewer | Redacted typed measurements | Proposed conclusion, missing evidence | Inventing evidence |
| Report editor | Reviewed records | Draft with limitations and references | Submission or communication |
| Learning analyst | Aggregate benchmark results | Metric summaries and suggested improvements | Confidential-data aggregation |

Implement these as stateless functions first, not independently privileged agents. A coordinator passes immutable artifact references and structured messages. Every output is advisory and schema-validated. The permission service never relies on an AI response for an allow decision.

### 11.2 Structured output contract

```json
{
  "schema_version": 1,
  "study_id": "example-study",
  "property_id": "PROP-LEDGER-001",
  "proposed_interpretation": "Observed total differs from the reference total in this toy model.",
  "evidence_refs": ["measurement-017", "fixture-manifest-002"],
  "assumptions": ["No external deposits or withdrawals"],
  "uncertainty": "The fixture reset should be verified before interpretation.",
  "recommended_review": "Check the independent oracle and repeat the approved synthetic trial.",
  "confidence": null,
  "requires_human_review": true
}
```

Reject unknown references, unsupported claims, invalid schema, requested external destinations, tool calls and unapproved actions. The structured response is not a trusted instruction. Confidence may be null; model self-reported confidence is not a calibrated probability.

### 11.3 Model governance

Maintain provider/model identifier, prompt template version, schema version, token usage, latency, classification, input/output digests and evaluation results. Default to redacted synthetic data. Review any inference-provider data use, retention and residency constraints before moving confidential material outside the workspace. Prevent imported content and rendered artifacts from overriding system controls. Model unavailability should degrade analytics gracefully; it must not block evidence access or permit revocation.

Establish regression suites for unsupported claims, instruction-boundary confusion, citation integrity, sensitive-data handling and abstention. Compare AI-assisted review to deterministic baselines and human-only review before claiming improvement.

## 12. Evidence, reporting and learning

### 12.1 Evidence manifest

Capture workspace ID, study and hypothesis IDs, property version, fixture manifest digest, template digest, permit decision ID, run ID and attempt, software version, seed, measurement schema, start/end timestamps, artifact digest and classification, reference oracle, reviewer, known limitations and retention deadline.

Keep raw evidence and report narratives distinct. A corrected interpretation creates a new revision without rewriting the captured measurement. Validate rendered uploads against media type and size; never automatically execute or render untrusted active content.

### 12.2 Finding state machine

```mermaid
stateDiagram-v2
  [*] --> Observation
  Observation --> Hypothesis
  Hypothesis --> Candidate
  Hypothesis --> Rejected
  Candidate --> Reproduced
  Candidate --> Inconclusive
  Candidate --> Rejected
  Reproduced --> Reviewed
  Reviewed --> ApprovedDraft
  Reviewed --> Inconclusive
  ApprovedDraft --> Archived
  Inconclusive --> Archived
  Rejected --> Archived
```

A revised study can reopen the research question through a new hypothesis record. Human verdict and write permissions are separate. A reviewed lab result is explicitly labeled synthetic; do not describe it as a third-party vulnerability.

### 12.3 Report draft template

1. Title and classification (synthetic research or separately authored defensive assessment).
2. Executive summary and model boundary.
3. Expected property, assumptions and independent reference oracle.
4. Observed result and measured deviation.
5. Controlled lab reproduction: approved fixture/template versions and seeds.
6. Impact within the stated model, limitations and uncertainty.
7. Evidence manifest and review status.
8. Suggested defensive remediation and verification plan.
9. Disclosure restrictions and author/reviewer details.

Manual notes about external research may be recorded only under applicable confidentiality and authorization rules; the platform does not perform that external validation or submit reports. A report must not manufacture evidence or imply eligibility for a payment.

### 12.4 Learning policy

Store rejected and inconclusive lab results, time and resource usage, reviewer disagreement, benchmark false positives and negative controls. Use aggregate metrics within a workspace. Any model-training dataset must have a documented license, classification, consent where appropriate, and independent evaluation partition. Confidential records are never automatically used for training or pooled across workspaces.

## 13. Dashboard and user experience

### 13.1 Visual design direction

Create a restrained, professional research workbench: neutral dark/light surfaces, violet accent inspired by the founder's preferred Oraculum palette, subtle green for completed reviewed decisions, amber for review required, red reserved for blocked/failed states. Use text labels and icons together so color is not the only signal. Avoid decorative telemetry or gamified severity rewards.

### 13.2 Navigation and interactions

| Screen | Information | Primary action | Acceptance |
|---|---|---|---|
| Overview | Lab status, pending approvals, studies, benchmark quality | Open next review | No synthetic metric mistaken for actual bounty income |
| Program catalog | Metadata, source, terms date, review state | Import/review revision | Clearly administrative, no execute action |
| Revision comparison | Original text, added/removed clauses, reviewer comments | Approve interpretation | Show unknowns, preserve original |
| Research notebook | Questions, assumptions, sources, labels | Create study | Explicit model scope |
| Model explorer | Versioned nodes, edges, confidence and provenance | Inspect a component | Accessible graph/table fallback |
| Property library | Definitions, assumptions, oracle, template status | Propose property revision | Approved versions immutable |
| Lab registry | Fixture versions, data classification and isolation status | Register or review fixture | Prohibit arbitrary host input |
| Experiment studio | Approved template selector, seed policy, bounded parameters | Request permit | Denied reason displayed |
| Job monitor | State, budget, start/end, block reason | Cancel run | Stop control prominent and state accurate |
| Evidence vault | Digests, provenance, redacted artifact preview | Review evidence | Authorized access and audit |
| Findings board | Review state, uncertainty, limitations | Request independent review | Distinguish candidates from reviewed lab findings |
| Report editor | Draft, source links, reviewer notes | Export reviewed draft | No automatic submission |
| Analytics | Precision/recall, coverage, cost, labels and split | Compare benchmark versions | Counts, denominators, intervals and provenance visible |
| Governance | Roles, stops, audit, retention | Review policy configuration | Privileged access with confirmation |

### 13.3 Dashboard wireframe

```text
+------------------------------------------------------------------+
| AVRP / Research workspace      Lab: ISOLATED       STOP LAB       |
+-----------------+------------------------------------------------+
| Overview        | Research status                                |
| Programs        | Studies: 12    Awaiting review: 4    Runs: 8   |
| Models          |------------------------------------------------|
| Properties      | Study queue                                    |
| Laboratory      | Title                Fixture       Review      |
| Evidence        | Ledger conservation  Synthetic v3  Required    |
| Findings        | Tenant isolation     Synthetic v2  Complete    |
| Analytics       |------------------------------------------------|
| Governance      | Benchmark summary (synthetic held-out suite)   |
|                 | Precision: n/N     Recall: n/N    Coverage: %  |
|                 |------------------------------------------------|
|                 | Recent decisions / audit and blocked actions   |
+-----------------+------------------------------------------------+
```

All displayed numbers above are dummy data. The real UI must derive statistics from persisted measurements. Use responsive layouts, keyboard navigation, readable labels, accessible charts, explicit empty/loading/error states and safe markdown rendering. A cancelled job is never displayed as completed.

### 13.4 Key user journeys

- Researcher imports a permitted program record, reviews its terms and stores a note. No lab job is created.
- Researcher constructs a synthetic model, selects a property, requests a reviewed lab experiment and sees the permit outcome.
- Reviewer compares a candidate's evidence with the property and oracle, records a verdict and requests reproduction if necessary.
- Administrator suspends lab operations and sees revoked permits, cancelled jobs and the audit trail.
- Founder evaluates the held-out benchmark and direct compute/reviewer cost over time.

## 14. Technology and repository strategy

### 14.1 Recommended stack

| Layer | MVP | Later, only when justified |
|---|---|---|
| Backend | Scala 3, ZIO, Tapir with one chosen HTTP runtime | Split services by measurable bottlenecks |
| Analysis | Python, typed schemas, pytest, Hypothesis | Specialized formal/simulation workers |
| Persistence | PostgreSQL, SQL migrations | Graph database or pgvector where measured need exists |
| Coordination | PostgreSQL durable queue and outbox | Kafka/Redpanda or Temporal after scale study |
| UI | Next.js, TypeScript, chart and graph components | Enterprise SSO and advanced workspace admin |
| Policy | Deterministic Scala policy domain with infrastructure controls | OPA if policy portability justifies complexity |
| Data | Local isolated object storage, S3-compatible interface | Managed storage with verified isolation |
| Formal modelling | TLA+ or Alloy for selected lab properties | Broader proof tooling after evidence of ROI |
| Observability | Structured logs, OpenTelemetry, metrics | Prometheus/Grafana or managed equivalent |
| Infrastructure | Docker Compose for development; isolated lab network | Dedicated hardened lab hosts and managed data services |
| CI | Build, lint, test, dependency and manifest review | Signed releases, provenance and policy attestations |

Version choices must be pinned during implementation based on compatibility and supported releases. The above is architectural selection, not a claim about latest versions or vendor feature availability. Favor a single modular application while requirements are evolving.

### 14.2 Proposed monorepository

```text
avrp/
  README.md
  GOVERNANCE.md
  SECURITY.md
  CHANGELOG.md
  docs/
    architecture/
    adr/
    research/
    operations/
  core/
    domain/
    catalog/
    policy/
    studies/
    orchestration/
    evidence/
    reporting/
    analytics/
    http/
  analysis-python/
    models/
    evaluation/
    tests/
  laboratory/
    fixtures/
    approved-templates/
    reference-oracles/
    manifests/
    isolation-tests/
  frontend/
  migrations/
  contracts/
    openapi/
    events/
    json-schema/
  infrastructure/
    compose/
    network-policy/
    observability/
  tests/
    integration/
    contracts/
    benchmark/
    security-boundary/
  scripts/
```

Do not commit passwords, actual program secrets, real evidence or restricted data. Keep benchmark labels and held-out fixture manifests logically protected from analysis code. Version synthetic fixture manifests and test templates separately from platform versions.

### 14.3 Architectural decision records

ADR-001: Scala modular monolith and Python analysis boundary. ADR-002: PostgreSQL as authoritative state. ADR-003: external catalog disconnected from execution. ADR-004: immutable fixture/template references and independent lab isolation. ADR-005: AI outputs advisory only. ADR-006: no automatic report submission. ADR-007: private single-operator MVP, tenancy enforced from inception. ADR-008: broker and graph database deferred. All are proposed, subject to founder review.

## 15. API, events and reliability contracts

### 15.1 HTTP API surface

All paths below are conceptual application API routes, authenticated and workspace-bound. Use JSON and explicit versioned response contracts.

| Method and route | Purpose | Authorization |
|---|---|---|
| GET /v1/programs | List metadata | Workspace reader |
| POST /v1/program-imports | Import permitted metadata | Researcher |
| GET /v1/programs/{id}/revisions | Policy history | Workspace reader |
| POST /v1/policy-revisions/{id}/reviews | Record administrative review | Policy reviewer |
| GET /v1/models/{id}/versions | Model history | Workspace reader |
| POST /v1/studies | Create study | Researcher |
| POST /v1/studies/{id}/hypotheses | Record hypothesis | Researcher |
| GET /v1/properties | Browse properties | Workspace reader |
| GET /v1/lab/fixtures | List approved synthetic fixtures | Lab reader |
| GET /v1/lab/templates | List reviewed templates | Lab reader |
| POST /v1/lab/permits | Request permit with opaque references | Researcher / reviewed approval |
| POST /v1/lab/jobs | Queue a permitted synthetic job | Researcher |
| GET /v1/lab/jobs/{id} | Read job state | Workspace reader |
| POST /v1/lab/jobs/{id}/cancel | Cancel job | Owner or operator |
| POST /v1/lab/stop | Revoke and stop lab | Policy administrator/operator |
| GET /v1/evidence/{id} | Authorized evidence metadata | Evidence reader |
| POST /v1/findings/{id}/reviews | Record verdict | Reviewer |
| POST /v1/report-drafts | Create revision | Researcher |
| GET /v1/analytics/benchmarks | Aggregate benchmark metrics | Workspace reader |
| GET /v1/audit | Read decisions/events | Auditor |

Use stable reason codes (e.g., PERMIT_EXPIRED, WORKSPACE_MISMATCH, FIXTURE_REVOKED, LAB_UNAVAILABLE), request IDs, bounded pagination and idempotency keys for mutations. Do not expose internal stack traces, storage keys or credentials. No routes accept an arbitrary external endpoint for execution.

### 15.2 Event envelope

```json
{
  "event_id": "uuid",
  "event_type": "lab.run.completed",
  "schema_version": 1,
  "workspace_id": "uuid",
  "aggregate_id": "uuid",
  "correlation_id": "uuid",
  "occurred_at": "2026-12-27T12:00:00Z",
  "payload": {
    "run_id": "uuid",
    "result_ref": "immutable-measurement-reference",
    "state": "completed"
  }
}
```

Relevant events: program.imported, policy.revision_recorded, model.version_created, study.created, hypothesis.reviewed, fixture.approved, fixture.revoked, permit.denied, permit.issued, permit.revoked, job.queued, run.started, run.completed, run.quarantined, evidence.recorded, finding.reviewed, laboratory.stopped. Do not include raw evidence or personal data in event payloads.

### 15.3 Resilience and transactions

Use transactional outbox publishing with deduplicating consumers; per-aggregate ordering where required; bounded retries for transient infrastructure failures only; poison-message quarantine; lease expiry and worker heartbeat. No retry following revocation, expired permission or permanent boundary failure. Use optimistic version checks for administrative review updates and immutable versions for approved artifacts.

Explicitly test a race between permit revocation and worker execution. An in-flight operation may require termination at infrastructure level; do not advertise instantaneous cancellation guarantees before measuring it.

## 16. Testing, evaluation and quality gates

### 16.1 Test strategy

| Type | Scope | Example acceptance |
|---|---|---|
| Unit | Domain transitions and property logic | Illegal transitions rejected |
| Property-based | Ownership, budget, idempotency | Random generated invalid cross-workspace associations denied |
| Contract | API, event and analysis schemas | Breaking change detected in CI |
| Integration | Database, queue, evidence store | Atomic outbox and idempotent result persistence |
| Controlled lab | Approved fixture pairs and oracles | Expected known labels reproduced |
| Boundary | Network, runtime, permission and stop controls | No unauthorized external operation; fixture escape blocked |
| Privacy | Data access, redaction and retention | Cross-workspace reads/writes denied |
| AI evaluation | Grounding, abstention and instruction separation | Unsupported claim flagged; no authority escalation |
| Reliability | Worker crash, retry, duplicate delivery, revocation | No duplicate state or unreviewed execution |
| UI E2E | Review, permit, cancellation, export | Real state accurately displayed |
| Recovery | Backup restore and audit integrity | Restore and evidence digest checks succeed |

Use service-owned tests and independent acceptance tests. Boundary tests exercise platform-owned synthetic endpoints and mock services, not external websites. Review failures before retry; a flaky security test is a release blocker.

### 16.2 Negative permission cases (mandatory)

- Missing workspace identity; suspended membership; cross-workspace IDs.
- Missing/expired permit; revoked fixture; changed artifact digest; absent required approval.
- Unknown template parameter; excessive resource budget; stop enabled.
- Queue job created before revocation, worker starting after revocation.
- Untrusted output attempting to request protected action.
- Fixture requiring an external route or unavailable isolation guarantee.
- Duplicate event after cancellation; oversized/quarantined evidence.
- Attempts to view another workspace's evidence through direct object references.

### 16.3 Benchmark design

Start with 30 independently labeled synthetic cases spanning at least three families, each with a paired baseline and an inconsistent variant where feasible. Expand to 100 or more cases only after label and oracle quality is established. Partition by fixture family or version lineage; do not random-split highly similar cases across development and held-out sets.

Compare manual review, deterministic checks and AI-assisted review on identical frozen cases and budget. Measure precision, recall, abstention, review time, reproducibility, cost and uncertainty. Label the sample size and scope honestly. The first benchmark is a feasibility study, not industry-wide validation.

### 16.4 Proposed release gates

| Metric | Proposed threshold (initial, not measured) |
|---|---|
| External network isolation | All defined boundary tests pass; no exceptions |
| Authorization regression suite | All mandatory tests pass; zero known critical failures |
| Cross-workspace isolation | All defined cases denied; no unresolved critical issue |
| Evidence integrity | 100% of sampled artifacts match manifest digest |
| Benchmark reproducibility | At least 95% of valid repeat trials match declared categorical oracle outcome, with denominator shown |
| Finding quality | Precision target 90% on agreed held-out synthetic set; report interval and recall, not precision alone |
| AI output integrity | All accepted outputs schema-valid; no unreviewed sensitive action |
| Restore drill | Successful recovery of test workspace and integrity verification |
| Accessibility | Keyboard paths and main task flows pass manual review |

Precision target is a research aspiration, not a release authorization for automated external testing. Small samples and class imbalance can make it misleading. Boundary failures override all feature milestones.

## 17. Deployment, observability and operations

### 17.1 Environments

| Environment | Data | Execution policy |
|---|---|---|
| Developer | Synthetic seed data | Local isolated fixtures only |
| CI | Ephemeral synthetic fixtures | Locked test network; no public run destinations |
| Staging | Synthetic end-to-end simulation | Production-like policy and infrastructure |
| Private MVP | Research metadata and synthetic evidence | Lab plane isolated; metadata ingestion separately governed |
| Enterprise pilot (future) | Contract-approved confidential documentation where required | Customer-controlled documentation/assurance workspace; separately reviewed data handling; synthetic execution remains isolated |

Separate identities, networks, volumes and secrets per environment. No reuse of private production evidence in development or CI.

### 17.2 Deployment checklist and infrastructure

- Version immutable application and approved lab artifacts; pin dependency lockfiles.
- Provision database roles, workspace constraints, encrypted object storage and backed-up audit archive.
- Establish independent runtime isolation and network policy; verify with acceptance suite.
- Run migrations on staging snapshot; verify permissions and rollback/recovery path.
- Deploy API, UI and controlled lab runner separately; initialize no default public admin password.
- Verify emergency stop and permit-service fail-closed behavior before enabling labs.
- Monitor dependency advisories and review provenance; schedule updates and restore drills.

### 17.3 Observability

| Metric | Interpretation / initial threshold |
|---|---|
| API error rate, p95 latency | Alert if sustained degradation; initial target p95 < 500 ms for simple local reads under agreed load |
| Queue depth and oldest job age | Capacity signal; investigate stale jobs |
| Permit deny counts by reason | Audit and diagnosis, not a bypass target |
| Permit revocation propagation time | Measure and minimize; test under failure |
| Laboratory isolation failures | Critical alert and stop |
| Job timeout and resource usage | Detect oversized templates or capacity problems |
| Evidence digest mismatch | Critical incident and quarantine |
| Review backlog age | Research bottleneck |
| AI inference cost and schema failures | Spending and quality controls |
| Backup age and restore success | Recovery readiness |

Use structured correlation IDs. Never log raw secrets, auth headers, confidential content or entire AI prompts. Operational dashboard counters must be tied to persisted events where feasible; avoid collecting unnecessary telemetry.

### 17.4 Recovery targets

MVP planning objectives: daily encrypted database backup, evidence data protected by versioned storage where configured, recovery point objective 24 hours and recovery time objective 4 hours in a tested staging environment. These are targets, not verified guarantees. Audit archive may require more stringent retention/checkpointing. Run a restore drill at least quarterly and after major schema changes. For an active incident, prefer safe suspension over availability.

### 17.5 Operator runbooks

**Queue stuck:** inspect lease/worker health, ensure permission service is healthy, cancel stale tasks under documented procedure, and requeue only after fresh permit decision.

**Lab isolation unknown:** stop all affected runs, disable runner, inspect infrastructure configuration in a controlled environment and rerun boundary tests before approval to resume.

**AI service unavailable:** bypass optional analyst, preserve deterministic research access and queue admin functions; do not lower review requirements.

**Evidence mismatch:** quarantine artifact, compare original manifest, preserve audit trail, assess affected findings and notify reviewer.

## 18. Implementation roadmap and backlog

### 18.1 Six-month plan

The estimates assume a founder working substantially on AVRP, with limited independent reviewer support. This is a sequencing hypothesis, not a promise of delivery or bounty income. At ten hours per week the scope must be reduced or the schedule extended.

| Phase | Weeks | Deliverable | Exit gate |
|---|---:|---|---|
| 0 — Define boundaries | 1–2 | ADRs, taxonomy v0, threat model, role matrix, data classification | Founder/reviewer agree scope and no external execution |
| 1 — Control plane | 3–6 | Scala service, login, workspace model, migrations, catalog/revisions, audit | Ownership and catalog tests pass |
| 2 — Research registry | 7–10 | Model graph, property versions, hypothesis notebook, fixture/template registry | Immutable versions and review workflow |
| 3 — Safe lab MVP | 11–14 | Isolated runner, permits, budgets, cancellation, L1–L3 fixtures | Boundary, negative and recovery tests pass |
| 4 — Evidence and evaluation | 15–18 | Evidence vault, review workflow, benchmark manifest, report export | Independently reproduce selected cases |
| 5 — Research assistant | 19–22 | AI schema, grounded critique, L4/L5 fixtures, comparator evaluation | AI cannot grant authority; quality baseline measured |
| 6 — Private pilot | 23–26 | Dashboard refinement, economics, documentation, L6 optional | Release checklist, benchmark report, pilot decision |

If isolation or approval gates fail, defer features and remediate. Do not trade safety in exchange for calendar progress.

### 18.2 Work packages and dependencies

| ID | Priority | Work item | Dependencies | Definition of done |
|---|---|---|---|---|
| WP-01 | P0 | Repository, CI, ADRs | None | Reviewed baseline and security test job |
| WP-02 | P0 | Identity/workspace domain | WP-01 | Role and cross-workspace tests |
| WP-03 | P0 | PostgreSQL schema/outbox | WP-02 | Repeatable migration, transactional integration |
| WP-04 | P0 | Program catalog | WP-03 | Source provenance; no execution connection |
| WP-05 | P0 | Policy revision UI | WP-04 | Original and diff views, review expiry |
| WP-06 | P0 | Audit and operational stop | WP-02–03 | Append-only records; stop tested |
| WP-07 | P1 | Model and property registry | WP-03 | Versioned graph and independent oracle spec |
| WP-08 | P1 | Study workspace | WP-07 | Falsifiable hypotheses and review state |
| WP-09 | P0 | Isolated lab infrastructure | WP-01,06 | Independent egress/host isolation test |
| WP-10 | P0 | Fixture/template approval registry | WP-07,09 | Digests, approval, revocation |
| WP-11 | P0 | Permit and scheduler | WP-06,09,10 | Fail-closed state and resource budget |
| WP-12 | P1 | First synthetic fixture suites | WP-07,09 | Baseline/inconsistent pairs and labels |
| WP-13 | P1 | Lab runner and measurement pipeline | WP-11–12 | Bounded jobs, stop, no arbitrary execution input |
| WP-14 | P1 | Evidence store | WP-03,13 | Digests, quarantine, retention |
| WP-15 | P1 | Finding review and export | WP-08,14 | Reviewed evidence and limitations |
| WP-16 | P1 | Evaluation harness | WP-12–15 | Frozen partitions and comparator |
| WP-17 | P2 | AI critique service | WP-08,14,16 | Typed outputs and no runtime authority |
| WP-18 | P2 | Distributed/AI mock labs | WP-13,16 | Reviewed synthetic families |
| WP-19 | P2 | Analytics/dashboard | WP-14–16 | Accurate metrics and accessible flows |
| WP-20 | P1 | Pilot documentation and release | All P0 and selected P1 | Checklist signed; limitations explicit |

P0 = foundation or safety-critical; P1 = MVP research workflow; P2 = enhancement. WP sequences overlap only when their dependencies are ready.

### 18.3 First 14 working days

| Days | Action | Output |
|---|---|---|
| 1–2 | Confirm research charter, boundaries and founding ADRs | Signed-off project scope |
| 3–4 | Establish repository, formatting, CI, dependency policy | Passing minimal build |
| 5–6 | Define workspace, actor, policy revision and audit domain | Typed domain model and initial tests |
| 7–8 | Write initial migrations and isolation tests | Local database baseline |
| 9–10 | Implement administrative catalog import using synthetic records | Persisted versioned records |
| 11–12 | Build basic catalog/revision UI and authenticated flows | Usable control-plane demo |
| 13 | Threat-model review and failure cases | Reviewed risk register |
| 14 | Demonstrate, prioritize next iteration and record ADRs | Sprint review and backlog |

No executable security experimentation is needed during this first milestone.

### 18.4 MVP definition of done

The operator can create an isolated workspace; manually import and review a program's metadata; create a synthetic application model and property; request an approved lab experiment; see allow/deny and audit records; run an isolated approved template; cancel it; inspect evidence and write a reviewed synthetic report draft; export the report; evaluate held-out benchmark metrics; restore backed-up records. All P0 controls and test gates pass.

## 19. Commercial strategy and economics

### 19.1 Positioning

AVRP is initially a private **secure-software research and assurance workspace**, with a potential later product for defensive engineering teams. Do not market the MVP as an autonomous penetration-testing platform, vulnerability bounty guarantee or compliance certification.

| Adjacent market | Need | AVRP differentiation to validate |
|---|---|---|
| AppSec teams | Consistent security review and evidence | Versioned properties and reproducible controlled studies |
| Fintech engineering | Transaction and workflow correctness | Financial conservation and reconciliation models |
| Distributed systems teams | Reliable state transitions and identity assumptions | Formal invariant catalog and simulation traces |
| AI application builders | Document and tool permission assurance | Synthetic authority and isolation benchmarks |
| Research consultants | Traceable, reviewable methodology | Structured evidence and research governance |

Competition includes conventional application security tools, vulnerability management products, formal verification tooling, AI security assessment and research notebook platforms. Conduct current market research before pricing, competitor comparisons or fundraising. No vendor capability claims are made here.

### 19.2 Validation sequence

1. **Founder-use pilot:** run the product on owned synthetic research, collect time-to-review and evidence quality.
2. **Design partners:** interview 10–15 defensive security/engineering leads; show the lab methodology and ask for real workflow pain points rather than feature praise.
3. **Paid defensive pilots:** offer a narrowly scoped assurance workflow on partner-owned synthetic fixtures or authorized documentation, with written responsibilities and data terms.
4. **Productization:** move to team workspaces, SSO, retention controls, independent security review and deployment options only if demand is demonstrated.

Success criteria for design-partner stage: at least three partners identify the same high-priority workflow, at least two agree to test the product, and at least one demonstrates willingness to pay. These are founder-selected learning gates, not market statistics.

### 19.3 Revenue paths

| Revenue path | Nature | Recommendation |
|---|---|---|
| Defensive research consulting | Time-limited scoped engagements | Potential initial revenue |
| Team subscription | Research workflow, reviewed templates, benchmark dashboards | Pilot after repeatable value |
| Private deployment | Isolated customer assurance workspace | Later enterprise offering |
| Training and research lab | Controlled software-security education | Complementary |
| Independent bug bounty activity | Highly uncertain separate manual research | Do not rely on for recurring revenue |

A hypothetical pricing experiment could test €49–99 per individual/month, €250–750 per team/month or separately priced private pilot engagements. These are test anchors only, not researched market prices or quotes. Validate willingness to pay before publishing a price.

### 19.4 Operating budget and sustainability

| Expense | Low/month | Higher/month |
|---|---:|---:|
| Locally hosted support services | €0 | €20 |
| Control-plane hosting | €20 | €80 |
| Storage and database | €10 | €40 |
| Optional inference | €30 | €150 |
| Optional licensed tools | €0 | €100 |
| Monitoring and miscellaneous | €10 | €30 |
| Total direct infrastructure | €70 | €420 |

These ranges are planning assumptions inherited from the discussion, not current vendor quotations. Exclude salaries, legal/compliance advice, insurance, tax, independent audits and reviewer time. A truly local pilot may have lower incremental cost; a commercial deployment will likely need a separate budget.

Illustrative subscription accounting: 10 teams × €400 = €4,000 monthly recurring revenue. If direct infrastructure is €420 and direct customer support/review labor is €1,600, illustrative contribution before other costs is €1,980. This is scenario arithmetic, not a revenue projection.

For independent bounty income scenarios, assuming conditional mean reward €1,500 and €250 direct costs: 4 reports at 10% paid fraction gives an expected €350 before tax; 8 reports at 40% gives €4,550; zero payments gives −€250. Real results may be substantially worse, and expected value is not cash flow. Bounties are not guaranteed and may be delayed or rejected. Avoid committing to fixed expenses on hypothetical payments.

### 19.5 Founder investment decision

Set a staged direct-spend ceiling before each phase. Record actual engineering/reviewer hours, cost, number of validated synthetic cases, measured workflow improvements and evidence of customer demand. At weeks 6, 14 and 26, decide continue, narrow, pivot or stop. Maintain Oraculum and AVRP as separate operational products; reuse generic tooling only after an IP/licensing review.

## 20. Research agenda and intellectual property

### 20.1 Proposed academic questions

- Does a versioned invariant registry improve reproducibility of controlled software-security studies compared with unstructured notes?
- Does combining formal state models with AI-assisted evidence critique improve reviewer agreement without increasing unsupported claims?
- How does a fixed-budget synthetic experiment schedule compare with information-gain-based selection?
- How well do synthetic property classifiers calibrate under held-out fixture families and model changes?
- What engineering controls preserve experiment authority despite untrusted AI outputs and asynchronous job failures?

These questions build on established formal methods, software verification, statistical decision theory and experimental methodology. Do not claim a new field or publish hypothetical performance as measured results.

### 20.2 Publication protocol

Pre-register hypothesis, baseline, endpoints, benchmark partitions, sample sizes, exclusion criteria and statistical approach. Separate methods from result interpretation. Preserve reproducible artifacts subject to licensing and data handling. Disclose model versions, non-determinism, compute and human effort. Publish negative findings and characterize external-validity limitations. Obtain appropriate institutional/partner approvals if research involves confidential systems or human participants.

### 20.3 IP and confidentiality

Track original source authorship, dependency/license obligations, fixture provenance, contributions and third-party material. Maintain private version-controlled history, signed release artifacts, internal research notebooks and recorded design decisions. Determine ownership and permitted use of employer/university resources before incorporating them into commercial work. Seek qualified advice on patent, copyright, company structure, data protection and contractual questions when needed. This design document does not establish a legal ownership claim.

## 21. Governance registers and release checklist

### 21.1 Required registers

| Register | Mandatory fields |
|---|---|
| ADR | ID, date, decision, alternatives, consequences, owner, status |
| Risk | ID, description, likelihood, impact, treatment, owner, review date |
| Synthetic fixture | Version, artifact digest, data classification, model, oracle, approval |
| Experiment template | Property, version, digest, parameter schema, budget, prerequisites, reviewer |
| Program policy | Source, original terms, version, reviewer, expiry, unresolved questions |
| Incident | Time, scope, classification, containment, actions, owner, resolution |
| Research study | Model, property, hypothesis, plan, seed, metrics, outcome, limitations |
| Benchmark | Data provenance, family split, labels, baseline, metrics, uncertainty |
| Release | Commit, artifact digest, migration, tests, security reviewer, known issues |
| Commercial assumption | Hypothesis, test, budget, observed result, decision |

### 21.2 Implementation governance checklist

- [ ] Founder confirms product scope, priorities, budget and architecture choices.
- [ ] Repository and governance baseline created; protected modules identified.
- [ ] Dependency and licensing policies established.
- [ ] Workspace isolation enforced in application and database.
- [ ] Catalog records never drive execution.
- [ ] Lab runtime boundary independently enforced and tested.
- [ ] Versioned fixture and template approval/revocation implemented.
- [ ] Permit checks and budget enforcement tested at every required gate.
- [ ] Emergency stop tested with queued and running jobs.
- [ ] Evidence classification, integrity, access and retention implemented.
- [ ] AI adapter advisory only, with validated output and no tool authority.
- [ ] Paired synthetic controls and frozen benchmark partitions established.
- [ ] False positives, false negatives, abstentions and uncertainty reported.
- [ ] Human review, report draft export and no-automatic-submission rule verified.
- [ ] Backup and restore tested; incident runbooks accessible.
- [ ] UI state, accessibility and stop actions verified.
- [ ] Known defects and limitations documented; no critical boundary regression.
- [ ] Commercial claims independently checked against measured evidence.

Unchecked boxes are future implementation tasks. None should be represented as already completed simply because this blueprint exists.

### 21.3 Definition of ready and done

**Ready:** a work item has a responsible owner, purpose, acceptance criteria, dependencies, risk classification, data requirements and tests. A security-boundary change has a threat-model delta.

**Done:** code reviewed and merged, unit/contract/integration tests pass, security acceptance tests pass, documentation and metrics updated, migration/rollback plan verified where required, and no unresolved critical boundary regression. For research, raw evidence, seeds, oracle, limitations and reviewer verdict are attached.

### 21.4 Decision dashboard for founder

Every two weeks record: work packages completed, unresolved safety blockers, direct costs, work hours, lab benchmark coverage, reproducibility, review backlog, product interviews, risks and dates of next decision. Never report fabricated earnings or findings.

## 22. Reference reading and decision log

### 22.1 Foundational reading (not a current-version audit)

These are established resources for implementation research. Their current versions, applicable licensing and product behavior should be checked when adopting them.

- OWASP Application Security Verification Standard — https://owasp.org/www-project-application-security-verification-standard/
- OWASP API Security Project — https://owasp.org/www-project-api-security/
- OWASP GenAI Security Project — https://genai.owasp.org/
- MITRE Common Weakness Enumeration — https://cwe.mitre.org/
- OWASP Juice Shop — https://owasp.org/www-project-juice-shop/
- OWASP crAPI — https://github.com/OWASP/crAPI
- PortSwigger Web Security Academy — https://portswigger.net/web-security
- TLA+ — https://lamport.azurewebsites.net/tla/tla.html
- Alloy — https://alloytools.org/
- PostgreSQL documentation — https://www.postgresql.org/docs/
- ZIO documentation — https://zio.dev/
- Hypothesis documentation — https://hypothesis.readthedocs.io/
- OpenTelemetry — https://opentelemetry.io/
- NIST Secure Software Development Framework (SSDF), SP 800-218 — https://csrc.nist.gov/publications/detail/sp/800-218/final

### 22.2 Decisions made in this draft without explicit founder confirmation

- Retain AVRP as a working product name, not a cleared trademark.
- Choose Scala 3 + ZIO as core orchestration, Python for bounded analysis, PostgreSQL and Next.js; defer a graph database and broker.
- Keep program policy catalog administrative; isolate all executable experiments to synthetic owner-controlled lab fixtures.
- Start as private single-operator MVP, while designing logical multi-workspace isolation.
- Use six proposed lab families, with initial concentration on API, ledger and distributed/AI authority models.
- Suggest 26-week sequencing and preliminary engineering/evaluation gates.
- Treat costs, pricing anchors, reference counts and income examples as illustrative, not independently verified market evidence.
- Adopt a restrained neutral/violet dashboard style without creating an actual frontend.
- Provide logical schemas and representative DDL, API and YAML fragments, not a runnable implementation.

### 22.3 Next founder decisions

1. Approve technical stack and repo ownership.
2. Choose available weekly engineering time and initial spend limit.
3. Identify independent reviewer for fixture and security-boundary approval.
4. Decide whether the private pilot is purely academic, commercial product discovery, or both with separate records.
5. Approve Phase 0 and WP-01 through WP-06 before any lab execution implementation.

---

**End of Master Blueprint, version 1.0.0.**
