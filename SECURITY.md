# Security requirements and current status

## Status

This document states requirements. The baseline has no authentication,
authorization, workspace data, evidence storage, runner, or network execution
path. It therefore does not implement or prove those controls.

## Non-negotiable requirements

- Deny by default; enforce least privilege and workspace isolation in the
  application and persistence layers.
- Program listings and policy notes remain administrative. They never become
  executable target queues or destinations.
- Execution is limited to owner-controlled synthetic fixtures in a separately
  isolated lab. Unknown isolation, permission, artifact integrity, or policy
  state must deny and stop.
- Future permits bind exact workspace, study, fixture/template versions and
  digests, approvals, and resource budgets. Recheck before scheduling, worker
  start, and mediated operation. Revocation and global stop must terminate work.
- Never accept arbitrary shell commands, destinations, runtime images, proxies,
  or credentials as execution inputs.
- Treat imported content and AI output as untrusted data. AI cannot grant
  permission, expand scope, fabricate evidence, or initiate unapproved action.
- Keep secrets, authentication material, personal data, and confidential raw
  evidence out of source, fixtures, telemetry, and benchmark data.
- Preserve audit integrity and evidence digests; restrict and record access.

## Threat-model baseline

Threats include malicious imported text, compromised dependencies, cross-workspace
access, malicious fixture artifacts, confused-deputy API behavior, poisoned
evidence, AI instruction injection, and accidental lab egress. Future boundary
changes require documented trust-boundary analysis, negative tests, and an
independent infrastructure isolation check. Local Docker networking alone is
not accepted as proof of production lab isolation.

## Dependency and disclosure handling

Pin dependencies and review licenses, provenance, and vulnerability notices.
Do not disclose findings or submit reports automatically. Any separately
authorized external assessment requires a distinct written scope and process;
this foundation provides no such capability.

## Private and commercial deployment separation

The private research application and each commercial operating environment
must have separate databases, credentials, evidence storage, user identities,
encryption keys, research records, and runtime permissions. Do not deploy both
editions with a shared service identity or a shared mutable data store.

Within a commercial deployment, workspace/organization isolation is still
required and must be enforced at the service and persistence layers. A private
single-operator deployment does not inherit customer data. Data transfer between
environments requires explicit ownership, purpose, rights, classification, and
approval checks; a code release is not a data transfer. Any approved import
must be auditable and scoped. Cross-customer pooling, model training, and
benchmark reuse are disabled unless separately authorized and reviewed.

Commercial assurance inputs are limited to customer-owned or explicitly
authorized software materials. Platform network experiments remain limited to
approved isolated synthetic fixtures. Customer documentation or permission to
assess software does not by itself grant AVRP authority to run live network
tests. Any future change to that boundary requires an explicit blueprint change,
ADR, threat model, and security review; this direction does not authorize it.
This foundation implements neither customer onboarding nor live target testing.
