# NextResult — Privacy-Preserving Public Results Policy (Proposal)

[English](PUBLICATION_POLICY.md) · [Türkçe](PUBLICATION_POLICY.tr.md) · [Deutsch](PUBLICATION_POLICY.de.md)

**Status:** Proposed policy and design requirements; no anonymization, publication or release pipeline is implemented. [NextResult overview](README.md) · [Research design](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/article/participatory-governance-to-institutional-transformation/research-design.md)

## Goal

Publish **meaningful, independently reviewed human-centered outcomes** about feedback, tasks, projects and authorized consultations where lawful and safe, **without publicly disclosing who complained, voted, was evaluated or was harmed**. Anonymization must be evaluated, not assumed.

## Two deliberately separated data zones

1. **Restricted evaluation zone:** Original feedback, contact data, potentially sensitive submissions, role/permission records, protected case IDs, evidence, detailed timelines, complaints and legally protected voting material. Access only to authorized roles on a documented legal basis, with security controls, audit logs and retention limits.
2. **Public reporting zone:** Separate release identifiers, method, version, safe aggregate statistics, limitations, non-identifying descriptions of changes and rights/harm findings that pass disclosure review. No public join keys, personal record links, individual ballot choices or raw free-text that could reveal identities.

### Mandatory release checkpoints

1. **Purpose and legal authority:** Specify responsible controller/institution, lawful processing basis, public-access mandate if applicable, rights/notice and any required approval. Consider data minimization and consent limits.
2. **Risk assessment:** Threat-model direct identification, singling-out, cross-dataset linkage, inference, differencing across versions, small groups, rare events, precise geography and timestamps.
3. **Protection:** Aggregate, generalize or suppress unsafe values and narratives; consider formal privacy techniques when appropriate. **Pseudonyms, hashing and removing names alone do not establish anonymity.** No universal minimum group size can guarantee safety.
4. **Human review:** Qualified privacy/rights and domain reviewers evaluate both the risk and factual soundness, including whether negative outcomes and minority concerns are suppressed by averages.
5. **Approval and publication:** Authorized person records decision, publication date, audience, retention, release version and uncertainty. Keep an audit record of exactly what was published.
6. **Corrections and appeals:** Affected people can contest inaccurate or harmful disclosures. Pause and correct or withdraw online releases when warranted; explain that already redistributed copies may persist.

**Fail closed:** If a release cannot be made acceptably non-identifying and lawful, publish only a safer higher-level aggregate, or **publish nothing**. A report being in public GitHub does not make its source records public.

## Example of reporting fields, not live data

| Public field | Example form | Guard |
| --- | --- | --- |
| Release reference | `NR-PUB-...` | Random, unrelated to protected case IDs |
| Issue category | Public infrastructure / service accessibility | Avoid revealing rare cases or addresses |
| Period | Broad reporting interval | Suppress exact timestamps if identifying |
| Institutional action | Explanation / maintenance / approved infrastructure plan | No exposed staff or complainant identifiers |
| Outcome | Aggregate recurrence trend or accessible service outcome | Publish only supported values with sampling limitations |
| Rights review | Descriptive status and unresolved concerns | No disclosure of affected identifiable individuals |
| Evidence and uncertainty | Method, periods, sample design, limitations | No sensitive raw datasets or quotes |
| Release control | Authorized reviewer, approval, version and correction status | Approval records can remain private where necessary |

**Important for NextVote:** Where ballot secrecy is required, results must never permit deriving any person's ballot choice. For small authorized groups, a breakdown may be withheld entirely if releasing it would expose individual preferences. A consultation is not automatically a legally binding vote.

**Important for research:** Even anonymous or aggregated outcome reports require sound methods and clear uncertainty; public availability is not scientific proof.

This document provides design principles, **not a conclusion about compliance with any specific jurisdiction**; conduct an actual legal and technical review before implementation.
