# D7 — Variable Definition Sheet

## Study unit and conditions

- **Primary independent experimental unit:** one **requirement unit** evaluated under each test-design condition.
- **Conditions:** `B0` generic LLM prompt; `B1` single-technique prompt; `I` integrated technique-aware workflow.
- **Repeated generations:** if a model setting remains stochastic, repeated runs are technical repetitions nested within the same requirement unit × condition. They will be summarised per unit or analysed with an explicitly specified repeated-measures model; they will not be presented as independent requirements.
- **Executable subset:** the generated test suite for one requirement unit × condition is the unit for mutation outcomes.

## Variables

| Role | Variable | Operational definition | Scale / reporting | Measurement procedure |
|---|---|---|---|---|
| Independent | **Test-design condition** | The pre-registered generation protocol: B0, B1, or I. | Nominal categorical | Apply the locked prompt template and identical source artifact to each condition. |
| Independent | **Generation run** | A separately logged model invocation under the same requirement unit and condition. | Nested technical repetition | Record run ID, timestamp, model snapshot, seed if supported, temperature, output limit, tokens, and errors. |
| Outcome | **Requirement coverage** | `# atomic acceptance statements represented by ≥1 valid test / # atomic acceptance statements in the requirement unit`. | Proportion, 0–1; paired differences with CI | Two reviewers map valid generated tests to a frozen requirement checklist. |
| Outcome | **Technique-rule coverage** | `# predeclared EP class, BVA boundary, DTT rule, or STT transition represented by ≥1 valid test / # applicable rules in the gold rule set`. | Proportion, 0–1; primary outcome | Build the gold rule set before examining outputs; reviewers map tests to rules. |
| Outcome | **Test-case validity** | A test case is valid only if its precondition, input/event, steps, and expected result are consistent with the source requirement and mapped rule. | Per-suite proportion; retain numerator/denominator | Independent rubric review followed by adjudication; report agreement. |
| Outcome | **Gold-rule traceability** | Independent reviewers can correctly map a valid generated test to at least one frozen test-design rule, regardless of model-provided IDs. | Per-suite proportion; same scoring for B0/B1/I | Blind-review tests against the same gold rules. Report model-provided explicit link correctness separately, since generic B0 need not emit links. |
| Outcome | **Redundancy ratio** | `# generated tests judged duplicate or subsumed / # generated tests`. | Proportion | Apply predefined duplicate/subsumption rules before reviewing condition labels where feasible. |
| Outcome | **Executable success** | `# candidate tests that compile, run, and yield an interpretable oracle / # candidate tests selected for implementation`. | Proportion; descriptive and secondary | Apply one documented test-implementation protocol across conditions. |
| Outcome | **Mutation score** | `# non-equivalent mutants killed / # non-equivalent mutants executed and eligible`. | Proportion, 0–1; secondary outcome | Run PIT with pinned settings; separately report killed, survived, timed out, no coverage, and excluded mutants. |
| Outcome | **Latency** | Wall-clock elapsed time from API request dispatch to final output receipt. | Seconds; median and IQR per condition | Automated timestamp logging. |
| Outcome | **Token use / latency** | Gemini API usage fields and elapsed wall-clock time. | Tokens and seconds per requirement-condition; no billed tokens while within verified free tier | Save raw response metadata, model ID, date, and rate-limit errors; free does not mean unlimited quota. |
| Process outcome | **Technique-selection accuracy** | Agreement between workflow-selected applicable technique set and the predeclared gold technique set. | Exact-set accuracy and per-technique precision/recall | Evaluate only in the integrated condition. |
| Stratification variable | **Requirement structure** | Predefined class: EP/BVA-only, DTT-only, STT-only, or hybrid. | Nominal categorical | Assigned from gold rules before model output is inspected. |
| Covariate / descriptor | **Requirement complexity** | Number of atomic acceptance statements, applicable rules, referenced entities, and state/condition dependencies. | Descriptive; not a causal variable | Extract from benchmark construction sheet. |

## Controlled factors

The following will be fixed within the primary experiment:

| Factor | Control rule |
|---|---|
| Input evidence | Same frozen requirement artifact and allowed context across B0, B1, and I. |
| Output schema | Same required fields for all conditions: ID, precondition, input/event, steps, expected outcome, requirement link, and optional rule link. |
| Model identity | Direct Gemini API Free Tier using user-locked `gemini-3.5-flash-lite` for all B0/B1/I requests. Record returned `modelVersion` and date; 503 retries are logged separately. |
| Decoding | Hold identical supported generation settings and output limits across conditions; log exact API requests/responses. Verify model-supported controls before locking them. |
| Prompt budget | Same maximum context and output budget; any technique-specific instruction is part of the treatment definition. |
| Human review | Same rubric, reviewers, adjudication rule, and blinding procedure where feasible. |
| Execution | Same pinned repository revision, JDK, Maven/PIT versions, environment, timeout, and mutant inclusion/exclusion settings. |

## Measurement safeguards

1. Build and freeze the gold requirement and **atomic** rule set before generating outputs on confirmatory subjects. PC-01 is a prompt-development pilot and cannot be reused as an unseen confirmatory subject.
2. Preserve raw model output before normalization, repair, or human editing.
3. Do not count several tests derived from the same requirement as independent observations for inferential claims.
4. Report failed generations, invalid cases, implementation failures, and excluded mutants rather than removing them silently.
5. Keep code coverage descriptive. A high coverage value does not by itself establish requirement coverage or fault-revealing capability.

## AUTHOR_INPUT_NEEDED before execution

- User locked `gemini-3.5-flash-lite` for primary model. Google AI Studio key exists outside workspace with mode `0600`. Direct API tested; HTTP 503 is intermittent, so log retries and model version. Confirmatory runs still require unseen requirements, a frozen gold-rule rubric, and oracle-clean subjects. Free-tier quota and data-use terms apply. No OpenCode agent harness or local inference is used.
- Confirm whether one or two reviewers are available for rubric validation.
- Confirm the maximum feasible number of requirement units and repeated runs.
- Freeze the target Java version after the chosen subject systems are built successfully.
