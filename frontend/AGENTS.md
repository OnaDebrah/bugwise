# Frontend instructions

The frontend is a Next.js/TypeScript shell. Product screens and workflows are
not implemented. Do not invent operational metrics, findings, controls, or
authorization state.

- Keep authorization enforcement in the backend/data access path; UI checks are
  not a security boundary.
- Follow accessible semantic HTML, keyboard operation, and explicit loading,
  error, and empty states when real flows are introduced.
- Add client-side state, charting, graph, table, or component libraries only
  when a concrete screen requires them.
- Keep lockfile changes in sync with `package.json`.
- Run `npm ci`, `npm run lint`, `npm run typecheck`, and `npm test` before
  frontend changes.

See root `AGENTS.md` and `SECURITY.md`.
