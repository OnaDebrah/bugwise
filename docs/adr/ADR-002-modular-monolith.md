# ADR-002: Modular monolith for the initial control plane

- **Status:** Accepted
- **Date:** 2026-12-29
- **Context:** The blueprint names a modular monolith as the initial control
  plane and requires boundaries between domain, application, infrastructure,
  policy, research, lab, and presentation concerns.
- **Decision:** Keep backend modules in one Scala/sbt build and one deployment
  boundary within each AVRP application. The same reviewed core codebase can
  serve the private Research Lab and commercial assurance application, while
  each runs with separate identities, database, keys, evidence, and runtime
  permissions (ADR-007). Python analysis and browser UI remain separate
  process/build boundaries, with narrow future contracts. No product modules or
  endpoints are implemented by this ADR.
- **Alternatives:** Microservices, a single unstructured project, or a second
  general-purpose Python orchestrator.
- **Consequences:** Fewer deployment and consistency costs while workflows are
  evolving. Modules must still own explicit interfaces and dependencies. Split
  only after measured scaling, fault-isolation, or ownership needs.
