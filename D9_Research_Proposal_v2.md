# D9 — Research Proposal v2

## Title

**Technique-Aware LLM-Assisted Functional Test Design: A Controlled Study of Integrated Black-Box Testing Techniques**

## 1. Objective and evidence-bounded claim

This study will evaluate whether a structured LLM-assisted workflow that explicitly selects, derives, and reconciles Equivalence Partitioning (EP), Boundary Value Analysis (BVA), Decision Table Testing (DTT), and State Transition Testing (STT) produces higher-quality requirement-driven functional test suites than generic and single-technique prompting.

The study does **not** claim that LLM-based requirement-to-test generation, multi-technique prompting, or LLM-assisted BVA is new in itself. Prior records in the initial corpus already address these areas. The candidate contribution is limited to an inspectable workflow and a controlled evaluation of rule coverage, validity, traceability, redundancy, executable success, and mutation outcomes. This framing will be revised after full-text comparison with the closest studies, especially P08 in `D2_Initial_Paper_Collection.md`.

## 2. Research questions and hypotheses

| Research question | Hypothesis / outcome |
|---|---|
| RQ1. Does the workflow improve coverage of explicit test-design rules? | H1-1: I has higher paired technique-rule coverage than B0 and B1. |
| RQ2. Does it improve test validity and traceability while reducing redundancy? | H1-2: I has higher validity and traceability completeness; redundancy is reported as a trade-off outcome. |
| RQ3. Does it improve fault-revealing capability on executable subjects? | H1-3: I has higher paired suite-level mutation score than B0 and B1. |
| RQ4. Where and why does the workflow fail? | Qualitative failure taxonomy across selection, rule derivation, test generation, reconciliation, and oracle errors. |
| RQ5. What practical cost does the workflow incur? | Latency, API-reported token use, and human-review burden are compared descriptively. Free-tier quotas may change. |

The full null and alternative statements, operational tests, and reporting boundaries are in `D8_Hypothesis_Statement.md`.

## 3. Proposed workflow

```mermaid
flowchart LR
    A[Requirement unit and allowed behavioural artifacts] --> B[Identify applicable EP/BVA, DTT and STT structures]
    B --> C[Derive explicit test-design rules]
    C --> D[Generate structured candidate test cases]
    D --> E[Reconcile duplicate and overlapping tests]
    E --> F[Attach requirement-to-rule-to-test traceability]
    F --> G[Human rubric review]
    G --> H[Executable implementation for eligible subset]
    H --> I[PIT mutation analysis and outcome reporting]
```

The workflow must output structured artifacts, not hidden reasoning. Each test record will contain: test ID, requirement ID, applicable technique(s), source rule ID(s), precondition, test input or event, steps where relevant, expected outcome, and confidence/ambiguity note. The study will not require disclosure of private model chain-of-thought.

## 4. Experimental design

### 4.1 Subjects and benchmark construction

The target corpus is **12–20 unseen requirement units** from public, executable systems. PC-01 is a prompt-development pilot and must be excluded from confirmatory analysis. The corpus will include EP/BVA-only, DTT-only, STT-only, and hybrid cases. Each requirement unit requires an evidence packet containing:

1. frozen project repository URL, commit SHA, and license;
2. behavioural source artifact, such as OpenAPI specification, user workflow, acceptance criterion, or documented business rule;
3. extracted atomic requirement statements;
4. predeclared applicable technique set and gold test-design rules;
5. test oracle and execution setup; and
6. reason for inclusion and domain/structure label.

**Initial candidate:** Spring Petclinic REST is a viable candidate for EP/BVA and REST workflow cases. It is public, Apache-2.0 licensed, Maven-based, locally runnable with an H2 database, includes OpenAPI documentation and non-regression tests, and exposes input constraints such as pagination bounds. The candidate revision inspected on 2026-10-30 is commit `e1987d2b4715b30f8b97050b3a399fdcadf92cb3`. It is not yet a selected benchmark subject because its artefacts may be insufficient for DTT and STT cases and PIT compatibility has not yet been tested.

### 4.2 Conditions

| Condition | Definition | Information available |
|---|---|---|
| **B0 — Generic** | A model receives the frozen requirement packet and produces structured functional test cases. | Requirement packet and shared output schema. |
| **B1 — Single-technique** | A model receives the same packet plus the predeclared primary technique instruction. | Same packet/schema; one technique instruction. |
| **I — Integrated** | A model identifies applicable techniques, derives explicit rules, generates tests, reconciles overlap, and creates traceability links. | Same packet/schema; workflow stages are the treatment. |

The author requires hosted **direct API** access without an agent harness or local inference. A separate Google AI Studio Free Tier key is now stored outside the workspace. `gemini-3.8-flash` model metadata was accessible (HTTP 200), but inference returned HTTP 503/high demand and then timed out. `gemini-3.6-flash` completed a smoke request and first PC-01 run but two subsequent requests timed out. `gemini-3.5-flash-lite` completed a staged PC-01 pilot, with intermittent HTTP 503. See `Pilot_PC01_Gemini.md` for raw run paths and failures: I emitted explicit links but missed an upper invalid boundary covered by B1. The user has now locked `gemini-3.5-flash-lite` as the primary model for the direct-API experiment. Record the exact returned model version for every request; treat intermittent HTTP 503 responses as retryable availability failures, not generated outputs. [Gemini Free Tier pricing](https://ai.google.dev/gemini-api/docs/pricing#gemini-3.5-flash-lite) and rate limits/data-use terms apply. Free `opencode/*-free` models are not primary subjects because [OpenCode limits them to its client](https://opencode.ai/v2/docs/console/models) and `opencode run` uses an agent harness.

### 4.3 Generation protocol

- After key availability is verified, freeze prompt templates, allowed context, direct Gemini API endpoint/version, model ID, supported generation settings, output schema, retry policy and failure handling. Do not send tools or search grounding. Log exact request and response metadata, without logging the key.
- Generate all conditions for a requirement unit in randomized order where the provider and tooling permit, to reduce time/order confounding.
- Save unedited raw outputs, parsed structured outputs, API metadata, execution logs, retry attempts, and any repair action. Treat HTTP 503/timeouts as availability failures, not zero-quality generated tests. Never silently drop them from failure reporting.
- Use a fixed number of runs per requirement-condition if stochasticity remains material. Runs are nested repetitions, not independent requirements.
- Do not supply source-code details to one condition but not another unless code is part of the predeclared input artifact for all conditions.
- Use the same final test-output schema and maximum number of test cases for all three conditions. I uses one additional rule-derivation call; report its total tokens, calls and latency separately instead of claiming equal computation budgets. For the primary comparison, also report coverage at a common test-suite size where feasible.

## 5. Outcomes and assessment

| Outcome | Primary evidence | Interpretation boundary |
|---|---|---|
| Technique-rule coverage | Reviewer mapping to frozen gold rule set | Measures representation of known rules, not all possible software behaviours. |
| Requirement coverage | Reviewer mapping to atomic acceptance statements | Depends on quality and completeness of the source requirement. |
| Validity | Independent rubric review plus adjudication | A valid high-level test is not necessarily executable. |
| Gold-rule traceability | Blind reviewer mapping of every condition's tests to the same frozen atomic rules | Compare independently verified links across B0/B1/I; report the integrated workflow's self-declared link correctness separately. |
| Redundancy | Predefined duplicate/subsumption rubric | Some apparent overlap may be justified by different expected outcomes. |
| Executable success | Build/run/oracle result under a common protocol | Limited to the implementation subset and environment. |
| Mutation score | PIT outcomes for each suite | Surviving/equivalent/timeout/no-coverage mutants are reported separately. |
| Token use and latency | Gemini API response usage fields and wall-clock timing | Free-tier quotas may change; report any throttling, not assumed unlimited usage. |

D7 provides full operational definitions.

## 6. Statistical analysis plan

The requirement unit is the main independent experimental unit. Because each requirement is evaluated by each condition, the design is paired.

1. **Descriptive reporting:** report requirement-level paired plots, raw values, median paired difference, bootstrap confidence interval, and the number of requirement units. Report technical reruns separately.
2. **Primary inference:** compare `I − B0` and `I − B1` for technique-rule coverage using paired randomization/permutation testing if the final sample size and data structure support it. The exact test implementation and software version will be declared before analysis.
3. **Secondary outcomes:** analyse validity, traceability, redundancy, executable success, and mutation score at requirement-suite level. Do not use test-case rows or mutant rows as independent `n` for the primary conclusion.
4. **Multiplicity:** designate technique-rule coverage as the primary endpoint. Treat all other outcomes as secondary/exploratory unless a clear, pre-specified comparison family and correction method are added before execution.
5. **Reviewer reliability:** when two reviewers label outputs, report the agreement measure chosen before analysis, unresolved disagreements, and the adjudication process. Do not invent a reliability statistic if only one reviewer is available.
6. **Exclusions:** exclude only predeclared technical failures, such as unavailable subject builds before generation or provider failures recorded in logs. Retain and report invalid model outputs and implementation failures as outcomes rather than silently removing them.

## 7. Threats to validity and mitigations

| Threat | Mitigation |
|---|---|
| Construct validity: coverage is mistaken for quality | Use rule coverage, validity, traceability, redundancy, executable success, and mutation outcomes together. |
| Benchmark bias and model training contamination | Use public artifacts, preregister eligibility rules, retain heterogeneous technique classes, release selection logs, and note that public repositories may have appeared in model training data. Exclude PC-01 development prompt from unseen confirmatory analysis. |
| Prompt unfairness | Match requirement context, schema, output limits, model, and decoding settings across conditions. |
| LLM nondeterminism | Pin model/date/configuration, log runs, and treat repetitions correctly. |
| Human-review subjectivity | Freeze rubric, use independent reviewers where feasible, blind condition labels when practical, and retain adjudication records. |
| Oracle mismatch in subject systems | Execute each specification-derived test against the unmodified subject first. Petclinic PC-01 specifies HTTP 400 for invalid pagination but returns 500 on pinned revision; do not feed already-failing assertions into PIT as if they killed new mutants. Separate documented real-fault findings from mutation evaluation. |
| Mutation-score overinterpretation | Report mutant categories and avoid claiming that mutation results represent all real defects. |
| Rapidly evolving literature | Re-run targeted searches and verify closest competitor scope immediately before final manuscript submission. |

## 8. Reproducibility and data-management plan

The final repository will release, subject to model/provider and third-party license constraints:

- benchmark manifest and frozen source revisions;
- requirement packets and gold rule sets;
- prompt templates and output schemas;
- raw and normalized model outputs, or hashes/redacted versions where provider terms require;
- reviewer rubric, labels, and adjudication log;
- JUnit/PIT execution scripts and environment lock files;
- aggregated results and analysis scripts; and
- a README with command-by-command reproduction instructions.

## AUTHOR_INPUT_NEEDED before implementation

1. Free-tier Google AI Studio key verified locally outside this workspace (`0600`); no key contents are logged. Direct `gemini-3.5-flash-lite` two-call PC-01 pilot completed, but coverage and rule granularity need improvement; see `Pilot_PC01_Gemini.md`. `gemini-3.8-flash` has not completed an inference request in this session; `gemini-3.6-flash` had timeouts. Do not enable paid billing without author approval.
2. Confirm whether a second reviewer can independently label validity and rule coverage.
3. Confirm whether the course expects an implemented tool prototype or a reproducible experimental protocol only.

**Execution gate:** Direct-API authentication works; `gemini-3.5-flash-lite` is the locked primary model. The pinned Petclinic build passed 244 tests, but PC-01 invalid-input API responses contradict OpenAPI (500 instead of 400). Before confirmatory runs: choose unseen subjects with passing specification-derived oracles, freeze an atomic gold-rule rubric, validate technique labels/rule evidence independently, and lock prompts/schema/retry policy. Treat PC-01 as development and contract-fault case study only. No statistical claim follows from these pilots.
