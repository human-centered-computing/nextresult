[English](README.md) · [Türkçe](README.tr.md) · [Deutsch](README.de.md) · [العربية](README.ar.md) · [Kurmancî](README.ku.md) · [Español](README.es.md) · [简体中文](README.zh-CN.md) · [日本語](README.ja.md)

# NextResult — Human-Centered Results and Impact Verification

[Workflow and algorithm](docs/WORKFLOW.md)

**NextLife module.**

![NextResult: Evaluates human benefits and harms](assets/module-cover.webp)

## Role in NextLife

Assesses benefits and harms to people using feedback and other evidence.

### Scope and safeguards

Compare starting conditions with later outcomes, including adverse effects and uncertainty. Completing work is not evidence of benefit on its own.

## Related modules

- [NextReport](https://github.com/human-centered-computing/nextreport/blob/main/README.md) · Reports approved findings while protecting private details.
- [NextAudit](https://github.com/human-centered-computing/nextaudit/blob/main/README.md) · Independently checks evidence and exact revisions; it does not decide approvals.
- [NextApproval](https://github.com/human-centered-computing/nextapproval/blob/main/README.md) · Records an authorized human decision for the reviewed project revision.
- [NextVoice](https://github.com/human-centered-computing/nextvoice/blob/main/README.md) · Collects individual feedback and lived experience and tracks follow-up.

## Existing documentation

> This private repository is initialized from the Framework specification. Implementation, release and operational readiness require separate review. The original Framework material and history are preserved.
>
> [Source specification](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextResult/README.md) · [Planning and analysis](https://github.com/human-centered-computing/nextroadmap/tree/main/NextResult)

> **Localization standard:** English is the canonical, default and fallback language; German, Turkish and Arabic are required selectable translations. Existing additional languages may be retained. See [HCC policy](https://github.com/human-centered-computing/.github/blob/main/POLICIES.md#10-multilingual-and-universal-design).

**Purpose:** NextResult is the proposed NextLife application module for evaluating, verifying, documenting and communicating the **real human outcomes** of institutional decisions, feedback responses, tasks, projects and participatory votes. It asks not merely "Was the action completed?" but **"What changed for the people affected, whose rights were protected, who benefited, and who may have been harmed?"**

**Status:** Local pilot backend and authenticated result views are implemented. The current ingestion stream contains NextVoice self-reported usefulness assessments; general human impact verification remains separate work.

## Module-specific local result view

The local pilot provides `GET /api/nextresult/modules/{moduleId}/results?page=0` under the existing `nextresult.view` and institution checks. The response echoes the module, source module, evidence level and availability. Only NextVoice and its two linked workspaces can currently read the NextVoice assessment stream. Other modules return `NOT_CONNECTED` without assigning institution-wide Voice records to them. The current rating contract has no narrative baseline, expected benefit or observed-change fields; those remain null, and self-reported scores are not independently verified human impact. This endpoint does not change ingestion or stored data.

## Module relationships

![NextResult: Evaluates human benefits and harms. Approved findings.](assets/module-relationships.en.svg)

## Repository and module dependencies

- **Independent product repository:** [NextResult](https://github.com/human-centered-computing/nextresult)
- [Framework repository catalog](https://github.com/human-centered-computing/nextlife-framework/blob/main/README.md)

**Related modules and repositories (design references; not proof of runtime integration):**

- [NextVoice](https://github.com/human-centered-computing/nextvoice) · [Framework specification](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextVoice/README.md)
- [NextVote](https://github.com/human-centered-computing/nextvote) · [Framework specification](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextVote/README.md)
- [NextProject](https://github.com/human-centered-computing/nextproject) · [Framework specification](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextProject/README.md)
- [NextAudit](https://github.com/human-centered-computing/nextaudit) · [Framework specification](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAudit/README.md)

## Distinguish activities, outputs and human outcomes

- **Activity:** The organization answered a submission, held a vote, assigned a task or started a project.
- **Output:** A reply was delivered, a maintenance task was completed, a policy issued or infrastructure installed.
- **Outcome:** The original problem demonstrably improved for affected people, services became more accessible, burdens fell, rights were respected, or a durable change occurred.
- **Possible adverse impact:** A group was excluded, personal data exposed, unfair burdens shifted or new harm introduced.

**Counts of replies, tasks, votes and completed projects are not human-impact evidence by themselves.** Record uncertainty; avoid invented baseline values, satisfaction scores or unsupported causal conclusions.

## Where NextResult fits in NextLife

```text
NextVoice: individual feedback + individual human-centered measurements
  └─ For actual feedback: three separate institutional assessments
       1. Response/information
       2. NextTask operational remedy, if needed
       3. NextProject transformation, if warranted and approved

NextVote (separate): group surveys / information + authorized votes
NextTask / NextProject: implementation evidence
                       ↓
NextResult: privacy-appropriate evidence synthesis
  individual experiences + group measures + institutional facts
  AI-assisted analysis → human validation of impacts, rights and harms
  approved algorithm version → uncertainty and follow-up
                       ↓
Protected case assessment → legal/privacy review → safe public summary
                       ↘ findings returned to affected people/institutions
```

**NextResult is a cross-cutting evaluation function, not a fourth mandatory action created for every feedback.** All feedback may be eligible for outcome review, but the appropriate level, timing and type of assessment depend on materiality, risk and availability of evidence. In the existing feedback model, all three impact tracks — response, task and transformation project — continue to be assessed. NextResult evaluates the **results** of those tracks rather than creating a competing workflow.

## Evidence inputs and continuously improved human–AI evaluation

**NextVoice supplies two distinct individual-level inputs:** people's problems/solutions/feedback **and** optional human-centered outcome measurements (baseline, follow-up, lived experience, burdens, accessibility, rights and harm). **NextVote supplies two distinct collective processes:** structured information collection from a defined group, and separate lawful voting/decision events for a specified eligible person or group. NextTask, NextProject and authorized institutional sources provide independently verifiable intervention evidence.

NextResult combines these sources **only where lawful and methodologically appropriate**; survey answers are not automatically votes, vote choices are not outcome data, and secret ballots are never joined to identifiable individual experiences. Collecting responses is not proof of representativeness or causality.

The proposed [human–AI evaluation algorithm](EVALUATION_ALGORITHM.md) continuously improves through a **reviewed** process: design with affected people → collect/quality-check evidence → AI-assisted coding and analysis → human expert/rights review → supported domain-level human outcomes and uncertainty → corrective actions and follow-up → controlled comparison, validation, version approval and rollback. Algorithm updates require **explicit human authorization** and auditing; no AI-driven self-deployment. Negative outcomes, unrepresented groups and insufficient evidence remain visible.

**Verified human benefit requires more than an algorithm score.** Include baselines, comparison where feasible, evidence provenance, outcome distribution, independent corroboration, documented harms and accountable human review. Only eligible results pass a separate privacy/publication gate.

## Proposed assessment lifecycle

1. **Link the source:** Record the original feedback, consultation, vote, task or project and the legally responsible institution.
2. **Define human outcomes:** Identify affected people, explicit needs, expected improvements, potential harms and rights safeguards.
3. **Record a baseline:** Establish conditions *before* intervention, using lawful, traceable evidence; note any missing baseline.
4. **Collect evidence:** Obtain authorized administrative measurements and appropriately consented, accessible feedback from affected people. Disaggregate carefully where lawful and necessary to detect unequal effects.
5. **Evaluate:** Compare findings with the baseline and objectives; examine alternatives, uncertainty, recurrence, equity, accessibility and possible harms. Human reviewers retain responsibility.
6. **Decide and follow up:** Record an accountable conclusion and whether to **continue, correct, redesign, pause or stop** the measure. Return the result to source records and schedule reassessment.

**Rights are safeguards, not points to average away.** A high overall benefit score cannot justify serious rights violations or disproportionate harm. Do not assign AI the final authority to validate people's experiences, rule on rights or bind public institutions.

## Proposed result record

- `result_id`, `source_type`, `source_id`, related feedback/task/project/vote identifiers;
- `institution_id`, designated accountable owner, affected-group scope, legal basis/access level;
- expected human outcomes, baseline references, indicator definitions and observation periods;
- evidence provenance, measurement methods, qualitative testimony, uncertainty and limitations;
- rights/accessibility/equity checks, incidents and dissenting or appeal records;
- human reviewer decision, reasoned findings, corrective actions, due date and follow-up status;
- privacy, retention, audit history and approved reporting audience.

Use statuses such as **not assessed**, **assessment planned**, **in progress**, **insufficient evidence**, **improvement supported**, **mixed outcomes**, **harm supported**, and **reassessment required**. No status may be set to “improvement supported” without adequate reviewed evidence.

## Public, anonymized results — proposed release path

NextResult must keep **two technically separated outputs**: (1) protected case-level evidence and human-centered evaluations accessible only under appropriate institutional authorization; (2) a public-facing, independently reviewed **anonymized/aggregated result** when disclosure is lawful and safe. Public result identifiers must not expose internal feedback/task/project IDs, personal identities or individual ballots.

**Gate:** lawful purpose and authority → data minimization → re-identification and inference-risk review (including small groups and repeated releases) → safe aggregation/generalization/suppression → substantive rights/quality review → **authorized human sign-off** → versioned publication, correction and appeal. **If risk cannot be reduced sufficiently, publish only broader safe summaries or do not publish.** Hashing or removing names alone is not anonymization.

**Publication policy:** [PUBLICATION_POLICY.md](PUBLICATION_POLICY.md) · [TR](PUBLICATION_POLICY.tr.md) · [DE](PUBLICATION_POLICY.de.md). No public reporting pipeline is operational. NextResult is an **outcome-validation and controlled-disclosure** layer rather than a public raw-case register.

## Responsibilities and proposed integrations

| Module | Responsibility |
| --- | --- |
| Planned **NextVoice** | Collect and follow individual feedback; show authorized results back to its source |
| [NextVote](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextVote/README.md) | Consultations/authorized voting; assess representativeness and consequences without exposing secret ballots |
| [NextTask](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextTask/README.md) | Carry out operational tasks; link completion evidence but do not self-certify human benefit |
| [NextProject](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextProject/README.md) | Manage transformation delivery, milestones and project decisions; request independent or proportionate outcome review |
| **NextResult** | Organize evidence and human-centered assessment across all these workflows |
| [NextReport](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextReport/README.md) / [NextLog](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextLog/README.md) | Proposed reporting and auditable change histories; no implementation claimed |
| [NextApproval](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextApproval/README.md) | Proposed authorized sign-off and documented disputes; no integration claimed |

## Scientific basis and documentation

The research definition, open objections, evidence requirements and case templates remain in [NextAgora — Human-Centered Impact Assessment](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/discussions/human-centered-impact-assessment/README.md), including its [assessment template](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/discussions/human-centered-impact-assessment/ASSESSMENT_TEMPLATE.md). The planned [Murat–İbrahim participatory-governance article](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/article/participatory-governance-to-institutional-transformation/README.md) may use NextResult as a **proposed architectural component**, not as a validated or deployed system. Research discussions stay in NextAgora; implementation design belongs here.

Each future subfolder needs a descriptive README linked from this file. Preserve affected people's participation, accessibility, consent, confidentiality, legal limits, auditability and contestability. Distinguish human reviewers and contributors from AI assistance.

**Next step:** Co-design an outcome and evidence schema with institutional stakeholders and rights specialists; define a lawful evaluation protocol and only then prototype limited integration with task/project workflows.

[NextLife overview](https://github.com/human-centered-computing/nextlife-framework/blob/main/README.md) · [NextAgora impact discussion](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextAgora/discussions/human-centered-impact-assessment/README.md)

## 2026-12-01 local pilot

Local pilot receives invitation/owner self-report events from the designated nextvoice-result-writer client only, with institution/audience/operation checks. It provides transparent distributions and response coverage. Self-report is not independently verified human benefit. Raw owner identity and internal notes are excluded. See [implementation boundary and Docker commands](IMPLEMENTATION.md). Earlier framework planning remains historical; independent production review is pending.

## Versioned NextVoice assessments

V2 preserves original V1 records/receipts and backfills answered assessments to revision 1. The dedicated writer may send revised/withdrawn events; current state advances only to a higher revision, duplicate event IDs require the original fingerprint, and late invitations/older answers cannot erase newer evidence. Legacy revision-free V1 events remain accepted. Withdrawn scores are null and excluded from aggregate counts/means/distribution; withdrawal status remains visible. Canonical `assessment_status` is authoritative; the original constrained `rating_status` column mirrors withdrawals as DECLINED for migration compatibility. Deploy this receiver before upgrading Voice V8. Database volumes and receipts must be preserved.

## How a usefulness assessment is reported

```mermaid
flowchart TD
    A["Accept permitted NextVoice assessment events"] --> B["Validate the source and institution"]
    B --> C["Apply the event and retain assessment state"]
    C --> D["Serve authorized assessment views and summaries"]
    D --> E["Label results as self-reported usefulness"]
    D --> F["Mark unsupported modules as not connected"]
```

[Implementation](backend/src/main/java/org/hcc/nextresult/ResultApi.java) · [Tests](backend/src/test/java/org/hcc/nextresult/ApiTests.java)

The diagram describes the current implementation, not deployment or browser acceptance.
