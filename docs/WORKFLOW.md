# NextResult · From outcomes evidence to a safe finding

[English](WORKFLOW.md) · [Türkçe](WORKFLOW.tr.md) · [Module page](../README.md)

The local pilot displays authorized NextVoice self-reported usefulness assessments. A score alone is not verified human impact; the broader evaluation and release workflow is proposed.

![Workflow and stop condition](../assets/workflow.en.svg)

## Algorithm

1. **Define the outcome and baseline.** Identify the affected people, intended benefit, baseline and potential harm. Missing baseline is recorded, not invented.
2. **Collect authorized evidence.** Use only authorized necessary inputs. Distinguish feedback, task completion, comparison data and self-report; do not link individual feedback to secret votes.
3. **Compare effects and harms.** Compare where valid, retain dissent and negative effects, and make missing coverage and uncertainty visible. Activity is not evidence of outcome.
4. **Independently review findings.** Separate generated analysis from authorized human assessment. Preserve reasoned findings, verification and follow-up.
5. **Separate protected and public output.** Keep detailed case records protected. Release a minimized, reviewed summary only with authorized approval and acceptable disclosure risk.

## Stop conditions

No improvement claim without adequate reviewed evidence. If disclosure risk remains high, report only a broader safe summary or do not publish.

## Proposed acceptance checks

- Self-reported scores are not relabeled verified impact.
- Insufficient evidence and harmful effects remain visible to authorized reviewers.
- Personal data never appears in the public summary.

This documentation change is not evidence of a new runtime test or deployment.

## Sources and scope

- Reviewed `main` commit: `d16c0631b0b710a95580e5d6f04c5c119a4a20c8`.
- [EVALUATION_ALGORITHM.md](../EVALUATION_ALGORITHM.md)
- [nextreport](https://github.com/human-centered-computing/nextreport)
