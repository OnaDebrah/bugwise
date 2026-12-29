# Laboratory instructions

No executable laboratory or experiment templates are present in this baseline.
Only owner-controlled synthetic fixtures may be introduced in a later approved
work package.

- Never add arbitrary host, URL, shell, image, proxy, or credential inputs to a
  future experiment interface.
- A fixture/template must be immutable by version and digest, reviewed, bounded,
  revocable, and independently isolated at the infrastructure layer.
- Do not run external targets or include real-world secrets or data.
- Preserve paired correct/inconsistent synthetic controls and independent oracle
  labels. Keep held-out labels protected from tuning.
- Unknown isolation, permission, or artifact integrity means deny and stop.

See root `AGENTS.md`, `SECURITY.md`, and `docs/adr/ADR-005-lab-boundary.md`.
