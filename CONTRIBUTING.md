# Contributing

1. Read both source directives and applicable `AGENTS.md` files.
2. Select a work item with explicit acceptance criteria from
   `docs/IMPLEMENTATION_BACKLOG.md`.
3. Keep the change within its module boundary; record consequential decisions
   in an ADR and update threat-model notes for security changes.
4. Add tests for behavior and failure/security cases. Never add real targets,
   credentials, personal data, or restricted evidence.
5. Run the exact local checks in `TESTING.md` and record their results.
6. Update documentation and `CHANGELOG.md`; clearly identify planned work and
   limitations.

Pull requests should be small, reviewable, and include objective, design,
security impact, test commands/results, migrations, and remaining limitations.
Do not claim a benchmark improvement without reproducible measurements.
