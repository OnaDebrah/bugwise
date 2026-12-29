# Research governance

AVRP is intended for reproducible, bounded computational research. Each future
study must identify its question, model boundary, assumptions, property,
independent oracle, prediction, disconfirming condition, controls, seeds,
metrics, limitations, and reproducibility record before execution.

Keep observations, hypotheses, candidates, reproduced synthetic findings, and
reviewed conclusions distinct. Retain negative and inconclusive outcomes. Use
paired correct/inconsistent synthetic fixtures and independent labels. Split
benchmark data by fixture family/version lineage to prevent leakage. Report raw
counts, denominators, uncertainty, abstentions, and limitations; do not claim
general real-world effectiveness from synthetic results.

AI suggestions are advisory and evidence-grounded, with human review and an
explicit abstention path. No inference may alter permissions or execute a test.
Track model and prompt versions, input/output digests, cost, and evaluation
outcomes while excluding secrets and restricted data.

## Private research and commercial assurance separation

The Private Research Lab is the founder's internal R&D application. It may
organize permitted program metadata and manually supplied observations,
methodologies, drafts, and outcomes. Public bounty research remains a separate
explicitly authorized human activity; AVRP's lab does not test public bounty
targets. Confidential program information, unpublished findings, private
notebooks, and proprietary observations stay in the private deployment.

Commercial assurance is a separate application and operating environment for
organizations' own software. Customer-provided architecture documents, policy
models, synthetic fixtures, and evidence stay in the commercial customer's
environment and are handled under the applicable engagement terms. Do not reuse
private findings as customer evidence or customer data as private research.
Cross-use of a generalized method or software component requires provenance,
licensing, and classification review. Benchmark pooling and model training are
off by default and require explicit authorization.

This repository currently has no experiment, benchmark, AI, or finding
implementation. See the source blueprint and `docs/IMPLEMENTATION_BACKLOG.md`.
The dual-application boundary is described in
`docs/product/DUAL_PRODUCT_STRATEGY.md` and ADR-007.
