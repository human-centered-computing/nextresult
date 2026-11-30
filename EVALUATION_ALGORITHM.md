# NextResult — Human–AI Collaborative Impact Evaluation Algorithm (Design Protocol)

[English](EVALUATION_ALGORITHM.md) · [Türkçe](EVALUATION_ALGORITHM.tr.md) · [Deutsch](EVALUATION_ALGORITHM.de.md)

**Status:** Proposed, iteratively improvable algorithm and governance protocol — **not implemented, calibrated, validated, or proven to estimate causal impact**. [NextResult](README.md) · [Research design](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/article/participatory-governance-to-institutional-transformation/research-design.md) · [Public release safeguards](PUBLICATION_POLICY.md)

## Objective and evidence sources

Evaluate, **with evidence and affected people's participation**, how much responses, tasks, projects and authorized decisions change human lives. Do not infer benefit from operational completion or an unverified model score.

| Input | Proposed evidence | Distinct role |
| --- | --- | --- |
| **NextVoice** | Individuals' initial needs/problems and proposals **plus direct, structured and narrative human-centered outcome measurements**, ideally before and after intervention | Individual experience, distribution of effects and specific harms |
| **NextVote — group information mode** | Structured questions to defined groups, baseline/follow-up surveys, collective needs and experience | Group-level patterns, participation coverage, agreement and dissent; **not a binding vote** |
| **NextVote — decision mode** | Authorized voting question, eligible group, procedure, lawfully disclosable decision and implementation status | Decision process and legitimacy, **never individual secret ballot choices as human-outcome predictors** |
| **NextTask / NextProject and institutional records** | Actions, timelines, service measures, independently verifiable implementation, recurring incidents, costs | Evidence of intervention; **not automatic evidence of improved well-being** |
| **Independent review / affected people** | Field verification, rights/accessibility checks, contestations, contradictory evidence | Challenges unsupported conclusions; validates interpretation |

## Mandatory evaluation pipeline

1. **Question definition by people:** Specify intervention, population, expected human benefit, potential harms, rights constraints, responsible institution and evaluation time frames; co-design instruments with affected people where feasible.
2. **Lawful collection and purpose separation:** Distinguish individual NextVoice data, NextVote group survey responses, secret ballots and institutional evidence. Obtain applicable legal basis, necessary permissions and proportional measures. Preserve nonresponse and access barriers.
3. **Quality and linkage check:** Document instrument versions, sampling and eligibility, missingness, reliability, conflicting records, potential duplicates and selection bias. Link records only where allowed; do **not** connect individual secret ballots to identifiable experience records.
4. **Baseline and counterfactual design:** Define pre-intervention measures and, where feasible, comparison groups, time-series or other credible attribution methods. A before/after difference **alone does not establish causality**.
5. **AI-assisted evidence analysis:** Assist translation, coding qualitative responses, theme clustering, anomaly detection, uncertainty summaries and candidate indicators. Expose data provenance, assumptions, errors and disagreements. Avoid drawing conclusions about people's rights or hidden voting preferences from AI estimates.
6. **Human deliberation and corroboration:** Affected people, domain specialists and rights/legal reviewers examine evidence, outliers, harms to minority groups and rival explanations. Humans approve, amend or reject algorithmic outputs and retain institutional decision authority.
7. **Multi-dimensional conclusion:** Report **human outcome by domain** (e.g., access, time burden, safety, well-being, fairness, rights), strength/limits of evidence, uncertainty, distribution of benefit/harm, and whether change is attributable or merely associated. **No single universal score should conceal rights violations or unequal effects.**
8. **Corrective decision and learning:** Recommend continue / revise / expand / pause / stop, log review and feedback, and schedule follow-up. Actual binding decisions remain with authorized humans.
9. **Safe reporting:** Use [PUBLICATION_POLICY.md](PUBLICATION_POLICY.md) to separate protected cases from lawfully approved anonymized or aggregated public outcomes; withhold unsafe releases.

## Proposed assessment object and algorithm lifecycle

- **Case:** `result_id`, `intervention_refs`, `source_provenance`, population/scope, baseline, outcome/rights definitions, time horizon and authorized owner.
- **Input evidence:** `voice_measurement_refs`, `vote_group_survey_refs`, `vote_decision_ref` (publicly safe status only), `task_project_evidence_refs`, `independent_evidence_refs`, sampling and missingness.
- **Algorithm metadata:** `algorithm_version`, `questionnaire_version`, `measurement_window`, `model_or_rule_id`, `validation_results`, `known_limitations`.
- **Reviewed outcome:** domain-level estimate/qualitative conclusion, confidence/uncertainty, observed harms, evidence citations, dissent, responsible human review and appeal/correction.
- **Release:** a *separate* `public_release_id`, privacy risk review, approved aggregation, sign-off, version and possible withdrawal.

### Continuous improvement with people and AI

1. **Propose an update:** New observations, user feedback, legal concerns, review errors or drift may trigger an algorithm/instrument revision.
2. **Record the proposal:** Explain change, evidence, affected groups, model/data versions, intended benefits and possible harms.
3. **Test offline:** Compare candidate with approved baseline on representative and underserved groups, using appropriate reference judgements, sensitivity/specificity where applicable, disagreement analysis and privacy/rights checks. Test on held-out cases; document limitations.
4. **Independent human review:** Technical evaluators, affected people's representatives and rights specialists review trade-offs. **No self-approval by AI and no unreviewed auto-deployment.**
5. **Versioned authorization and rollback:** Approve a defined scope, release change log, monitor outcomes, revert when safeguards fail. Re-evaluate older conclusions when a change materially alters evidence interpretation.
6. **Document learning:** Preserve reproducible code/configuration when developed, data provenance and human decisions; publish only lawful **non-identifying** methods or aggregate validation results.

## Illustrative logic (not running code)

```text
for each institutionally authorized intervention case:
    define human outcomes and rights constraints with affected people
    collect protected NextVoice measurements and NextVote group evidence
    add independent institutional implementation and baseline/follow-up records
    check access permissions, provenance, sampling, gaps and bias
    AI proposes a structured, evidence-linked interpretation with uncertainty
    human reviewers inspect competing explanations, minority harms and rights
    if evidence is insufficient: record "insufficient evidence", do not claim impact
    else: record reviewed, domain-specific outcomes and their limitations
    return documented findings and corrective options to responsible humans
    publish only after separate disclosure-risk and human approval review
    record contested findings and schedule reassessment / algorithm validation
```

**Non-negotiable:** An algorithm can support an evidence-based account of human impact; it cannot **prove an exact causal percentage**, guarantee anonymity or displace human judgement without appropriate research design, evidence and lawful decision authority.
