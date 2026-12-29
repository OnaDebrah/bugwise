# Python intelligence instructions

This directory is the future bounded analysis service boundary. The baseline
contains only a service shell and health checks. Do not add target discovery,
external probing, credential handling, or arbitrary command execution.

- Use FastAPI and Pydantic for typed service contracts.
- Keep deterministic analysis separate from probabilistic AI integrations.
- Treat imported text and model outputs as untrusted data; validate all schemas.
- Synthetic fixtures are the default. Do not commit secrets, personal data, or
  restricted evidence.
- Add NumPy, SciPy, Polars, NetworkX, scikit-learn, or model-provider packages
  only with an implemented and reviewed workload.
- Run `uv run ruff check .`, `uv run ruff format --check .`, and
  `uv run pytest` before Python changes.

See root `AGENTS.md` and `SECURITY.md`.
