# D8 — Hypothesis Statement

## Study scope

These hypotheses apply only to the curated requirement-driven black-box benchmark described in D3, not to all software systems, all LLMs, or all forms of testing. The primary comparison is paired by requirement unit across three conditions: generic prompting (B0), single-technique prompting (B1), and the integrated technique-aware workflow (I).

## Primary hypothesis: technique-rule coverage

- **H0-1:** The distribution of per-requirement technique-rule coverage does not differ between I and the matched baseline conditions (B0 and B1).
- **H1-1:** I has higher per-requirement technique-rule coverage than B0 and B1.

**Operational test:** compare the paired difference in rule coverage for `I − B0` and `I − B1`. The gold rule set is fixed before output review. The primary effect estimate is the median paired difference with a bootstrap confidence interval; a paired randomization/permutation test is the planned inferential complement when its assumptions and the final sample size are appropriate.

## Secondary hypothesis: validity and traceability

- **H0-2a:** Per-requirement test-case validity does not differ between I and the baseline conditions.
- **H1-2a:** I has higher per-requirement test-case validity than the baseline conditions.
- **H0-2b:** Per-requirement traceability completeness does not differ between I and the baseline conditions.
- **H1-2b:** I has higher per-requirement traceability completeness than the baseline conditions.

**Operational test:** compute each outcome as a proportion within each requirement-unit test suite. Do not test individual candidate test cases as independent observations. Report paired effect estimates and uncertainty, including the number of generated tests forming each proportion.

## Secondary hypothesis: fault-revealing capability

- **H0-3:** On the executable subset, mutation score does not differ between I and the baseline conditions.
- **H1-3:** On the executable subset, I has a higher mutation score than the baseline conditions.

**Operational test:** compare suite-level, paired mutation scores. Mutants are not independent requirements. The report will distinguish killed, survived, no-coverage, timeout, and excluded/equivalent mutants. Any conclusion will be limited to the selected subject systems and PIT configuration.

## Exploratory hypotheses

- **H0-4:** I does not differ from B0 and B1 in redundancy ratio or executable success.
- **H1-4:** I lowers redundancy without lowering executable success.

- **H0-5:** I does not differ from B0 and B1 in latency or token use.
- **H1-5:** I incurs higher token use and/or latency than B0 and B1 on the selected hosted-model access route.

These are trade-off analyses, not claims that the integrated workflow is uniformly superior. Token use and latency will be reported where the chosen access route exposes them; free hosted-model pricing and quota may change. If several exploratory comparisons are tested, their comparison family and multiplicity approach will be stated explicitly.

## Direction and decision discipline

- The directional hypotheses are justified by the workflow's explicit rule derivation and reconciliation steps, but they remain falsifiable.
- The study will report negative and mixed results, including settings where B0 or B1 matches or exceeds I.
- Statistical significance alone will not establish practical value. Effect size, uncertainty, sample size, validity failures, cost, and failure modes must accompany every central claim.
- No p values, sample sizes, power claims, or software-version claims are specified here because they do not yet exist. They will be added only after the benchmark and execution protocol are frozen.
