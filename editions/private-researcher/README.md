# Private Research Lab application boundary

Planned founder-only application over the shared reviewed AVRP core. Potential
scope includes permitted program metadata and policy review, personal research
planning, manually supplied observations/evidence, private report drafts, and
permitted outcome records.

This directory is an architectural boundary only. It has no application code.
The AVRP lab does not execute tests against public bounty targets; any permitted
external research is a separate human activity. This deployment must use its
own identities, database, credentials, keys, evidence storage, and runtime
permissions. See `docs/product/DUAL_PRODUCT_STRATEGY.md`.
