# Technique-Aware LLM-Assisted Functional Test Design: An Exploratory Pilot and Evaluation Audit

**Authors:** [Author Names Anonymized for Review]  
**Target Venue:** IEEE/ACM International Conference on Software Testing, Verification and Validation (ICST) / Asia-Pacific Software Engineering Conference (APSEC)

## Abstract

Requirements-based test generation must distinguish structured output from executable tests and verified coverage. We describe an exploratory two-stage workflow that derives candidate rules before generating tests linked to those rules. The workflow prompts for Equivalence Partitioning, Boundary Value Analysis, Decision Table Testing, and State Transition Testing. A legacy run used `gemini-3.5-flash-lite` on 12 synthetic requirement units, with generic and single-technique prompting as comparators. An audit invalidated its coverage evaluation: the evaluator searched serialized text for substrings rather than checking whether concrete inputs satisfied individual rules. All 148 returned test records had empty `inputs` objects. The integrated condition completed both stages for 11 units; its remaining unit failed in stage 2 with HTTP 429. All 71 integrated test records in the completed units referenced existing candidate rule IDs, which establishes structural linkage only. We retain completion counts and recorded token usage as descriptive operational observations, not evidence of test quality. A separate Spring Petclinic development pilot documents a contract–runtime discrepancy for invalid pagination inputs. Neither artifact set establishes improved coverage, fault detection, or mutation performance. The pilot identifies validation requirements for a future executable evaluation; no corrected experimental results are yet available.

**Keywords:** Software Testing, Large Language Models, Black-Box Testing, Exploratory Pilot, Evaluation Validity.

## 1. Introduction

Requirements-driven testing uses distinct techniques to examine input partitions, numeric boundaries, combinations of business conditions, and stateful behavior [2], [3]. These structures can coexist within one requirement. A generated test must therefore specify both an actionable stimulus and an oracle grounded in the requirement.

Large language models have motivated research into automated test generation [1]. Code-driven systems examine unit-test generation and coverage-guided prompting [4], [6], while other studies examine tests derived from natural-language requirements [7], [8]. Structured generation offers an inspectable output format, but formatting alone does not establish that a test exercises its stated requirement.

We investigate a workflow separating rule derivation from test derivation. Its intended advantage is an explicit intermediate artifact that can be inspected independently of the final tests. Whether that separation improves executable test quality remains an open question.

This paper reports an exploratory pilot and an audit of its evaluation, rather than a confirmatory comparison. We distinguish two artifact sets: PC-01, a Spring Petclinic prompt-development requirement, and MTD-12, a separate synthetic requirement collection. The audit found that the MTD-12 coverage metric was invalid and its returned input objects were empty. Accordingly, the paper reports only operational completion, recorded token usage, and structural ID references. Earlier coverage comparisons, subgroup claims, effect sizes, confidence intervals, and significance tests are withdrawn as evidence.

## 2. Related Work and Scope

### 2.1 Code-Driven and Requirements-Based Generation

TestPilot [4] and SymPrompt [6] examine code-aware test generation. TESTEVAL [9] and TestBench [10] provide benchmark settings for generated code tests. Oracle-generation work includes TOGLL [11] and ChatAssert [12]. These studies motivate evaluating generated artifacts beyond their surface form; their findings do not validate this pilot's evaluator.

Requirements-based studies include comparisons across LLMs [7], high-level test generation [8], and industrial acceptance-test generation [13]. Boundary-focused prompting [14] and multi-technique generation with retrieval and ensembles [15] provide related settings. This paper does not establish superiority over those systems or claim that prior work uniformly omits oracle validation.

### 2.2 Question Addressed by This Pilot

The intended comparison asks whether explicit rule derivation improves requirement-grounded test design relative to generic or single-technique prompting. The retained run cannot answer that question. It instead documents which artifacts were returned, what usage was recorded, and why the original coverage analysis cannot support inference. Structural linkage, semantic adequacy, executability, and fault detection are treated as separate properties.

## 3. Workflow and Legacy Implementation

### 3.1 Two-Stage Design

The integrated condition first requests candidate rules with technique labels, descriptions, expected outcomes, and supporting requirement text. It then requests test records referencing these rules and asks the model to reconcile redundant inputs. These are prompt instructions, not demonstrated guarantees of atomicity, completeness, or semantic correctness.

```pipeline
Requirement text
Stage 1: Candidate rule derivation
Stage 2: Test records with rule IDs
Audit: Structure, inputs, and recorded usage
```
*Figure 1: Legacy integrated workflow and retrospective artifact audit. The audit is not an executable coverage or mutation-testing gate.*

For a returned test record $t$, let $L(t)$ be its listed rule IDs and $D$ the set of candidate IDs from stage 1. The structural check is $L(t)\ne\emptyset$ and $L(t)\subseteq D$. This check does not establish that the input satisfies any linked rule, that the rule is correct, or that all rules have tests.

### 3.2 Actual MTD-12 Output Schema

The legacy runner, `run_conference_experiment.py`, supplied schemas through `responseJsonSchema`. The rule object required string fields `id`, `technique`, `description`, `expected_outcome`, and `evidence`. The test object required `id`, `rule_ids`, `rule_basis`, `precondition`, `inputs`, `expected_outcome`, and `requirement_id`.

The following excerpt reproduces the test-item property and required-field definitions used for MTD-12, not a repaired schema:

```json
{
  "type": "object",
  "properties": {
    "id": {"type": "string"},
    "rule_ids": {
      "type": "array",
      "items": {"type": "string"}
    },
    "rule_basis": {"type": ["string", "null"]},
    "precondition": {"type": "string"},
    "inputs": {"type": "object"},
    "expected_outcome": {"type": "string"},
    "requirement_id": {"type": "string"}
  },
  "required": [
    "id", "rule_ids", "rule_basis", "precondition",
    "inputs", "expected_outcome", "requirement_id"
  ]
}
```

The schema did not require fields inside `inputs`, constrain technique names to an enumeration, enforce nonempty rule-ID arrays, or validate cross-stage references. It did not enforce unit-specific requirement IDs or semantic evidence grounding. An empty object therefore met the declared input shape. Unlike the earlier manuscript description, the MTD-12 schema used plural `inputs` and string `expected_outcome`; it did not mandate HTTP method, path, query parameters, or integer `expected_status`.

### 3.3 Conditions and Execution Settings

B0 requested a comprehensive functional suite. B1 requested only the first technique listed in each unit's `applicable_techniques`: BVA for EP/BVA and Hybrid units, DTT for decision-table units, and STT for state-transition units. I used the two-stage design. B0 and B1 explicitly requested empty `rule_ids` and null `rule_basis`; comparing their link rates with I is consequently not a fair quality test.

The runner targeted Google's direct `generateContent` endpoint with model identifier `gemini-3.5-flash-lite`, `thinkingLevel: "LOW"`, JSON responses, and `maxOutputTokens: 4096`. Calls ran in fixed B0, B1, I-stage-1, I-stage-2 order. The implementation allowed up to three attempts and returned parsed output, usage metadata, model version, and duration on success. Intermediate failed attempts and complete raw HTTP responses were not retained by this legacy MTD-12 runner. Stored durations and usage therefore do not reconstruct end-to-end retry cost or latency.

## 4. Distinct Pilot Materials

### 4.1 PC-01: Spring Petclinic Development Requirement

PC-01 concerns owner pagination in Spring Petclinic REST [16], pinned at revision `e1987d2b4715b30f8b97050b3a399fdcadf92cb3`. Its normalized contract allows optional `page` with minimum 0 and optional `size` from 1 to 100, with defaults 0 and 20. Valid requests expect HTTP 200; invalid parameters expect HTTP 400. The runtime endpoint was `GET /api/v2/owners`.

PC-01 influenced prompt development and is not unseen evaluation data. Its separate rule rubric is stored in `Gold_Rules_PC01_Development.md`. The project record reports 244 passing baseline tests using Java 25.0.2; this is not evidence that generated tests executed successfully. The draft's earlier Java 17 execution claim is not retained.

The local candidate record documents a hand-written API smoke check and an exception-handler patch. Table 1 reports those recorded statuses, not outcomes from executing MTD-12 generated tests. Invalid inputs returned HTTP 500 before the patch; these were error responses, not evidence of a process crash. The record attributes them to unhandled validation and argument-conversion exceptions.

| Query | Contract | Before patch | After patch |
|---|---|---|---|
| Omitted | 200 | 200 | 200 |
| `page=-1` | 400 | 500 | 400 |
| `page=0` | 200 | 200 | 200 |
| `page=1` | 200 | 200 | 200 |
| `size=0` | 400 | 500 | 400 |
| `size=1` | 200 | 200 | 200 |
| `size=100` | 200 | 200 | 200 |
| `size=101` | 400 | 500 | 400 |
| `page=invalid` | 400 | 500 | 400 |

*Table 1: PC-01 statuses transcribed from the local candidate record, separate from the synthetic generation run.*

`Benchmark_Candidate_Petclinic.md` reports four added invalid-parameter assertions passing after the patch, while describing full regression verification as still running. We do not infer complete post-patch regression success or any mutation score from that record. Contract failures must be resolved or explicitly separated before mutation analysis can be interpreted.

### 4.2 MTD-12: Synthetic Requirement Collection

`benchmark/benchmark_specs.json` defines 12 authored requirement units, with three units each in EP/BVA, DTT, STT, and Hybrid categories. Their topics include pagination, validation, credit decisions, discounts, insurance, order and account lifecycles, withdrawals, checkout, and reservations. The collection is synthetic; it is not a 12-unit extraction from Petclinic or a multi-subject execution study. Some topics resemble API behavior, but resemblance does not establish implementation provenance.

The retained run directory is `conference_results/20261115T064722Z/`. It contains per-unit result JSON and legacy summaries. No execution of these generated test records against 12 buildable systems is established by these files. The gold-rule entries are authored rubric data, not evidence of independent blind adjudication or a prospectively frozen confirmatory protocol.

## 5. Retrospective Results Audit

### 5.1 Invalid Coverage and Empty Inputs

The legacy function `evaluate_rule_coverage` serialized the entire test list and searched it for expected-outcome strings, numeric substrings, condition words, destination-state names, or input-value substrings. A match anywhere in that text could credit a rule without a corresponding concrete test input. A shared expected status such as 400 could therefore credit several distinct rules. For gold entries without `expected`, the empty-string fallback could also match every serialized test list.

This procedure did not check boundary values, condition conjunctions, transition sequences, or per-test oracle consistency. Its coverage counts and all statistics derived from them are invalid as evidence of coverage. Historical summaries remain preserved for provenance, but the prior coverage tables, subgroup comparisons, bootstrap intervals, permutation tests, and effect sizes are not reproduced as findings.

All 148 returned test records (43 B0, 34 B1, and 71 I) across B0, B1, and successful I outputs had `inputs: {}`. Narrative preconditions or expected outcomes cannot be substituted for missing stimuli without additional interpretation. Even where an empty input could represent a legitimate default case, the blanket absence of populated fields does not substantiate the claimed range of tests. No corrected coverage, fault-detection, or mutation results are available.

### 5.2 Completion and Recorded Token Usage

Table 2 is transcribed from the per-unit result JSON, not from the earlier manuscript's token values. B0 and B1 each returned test records for 12 units. I returned test records for 11 units. For R04, stage 1 succeeded and stage 2 ended with HTTP 429; that failure is missing output, not zero-quality test generation.

| Unit | B0 records | B1 records | I records | B0 tokens | B1 tokens | I tokens |
|---|---|---|---|---|---|---|
| R01 | 5 | 1 | 4 | 664 | 212 | 1,372 |
| R02 | 4 | 1 | 6 | 489 | 204 | 1,952 |
| R03 | 1 | 5 | 6 | 236 | 377 | 1,910 |
| R04 | 1 | 1 | Missing | 356 | 327 | 690 |
| R05 | 1 | 1 | 6 | 326 | 290 | 2,204 |
| R06 | 5 | 1 | 5 | 680 | 279 | 1,782 |
| R07 | 6 | 6 | 6 | 526 | 521 | 1,722 |
| R08 | 7 | 7 | 6 | 652 | 665 | 2,125 |
| R09 | 8 | 8 | 8 | 575 | 639 | 2,157 |
| R10 | 1 | 1 | 8 | 311 | 274 | 2,325 |
| R11 | 3 | 1 | 7 | 432 | 350 | 2,204 |
| R12 | 1 | 1 | 9 | 374 | 377 | 2,753 |

*Table 2: Returned record counts and recorded API total tokens from the legacy per-unit JSON. I sums recorded stage usage; R04 contains stage-1 usage only. Missing retry usage is not estimated.*

B0/B1 token entries use `usage.totalTokenCount`. I entries use the sum of stage-1 and stage-2 `usage.totalTokenCount` where present, matching stored `total_tokens`. These are recorded token counts, not billed monetary costs, full retry budgets, or quality-adjusted efficiency measures. More tokens cannot be interpreted as purchasing better tests without valid quality measurements.

### 5.3 Structural References Only

Across the 11 successful I units, 71 of 71 test records had nonempty `rule_ids`, and every referenced ID existed in that unit's stage-1 rules. This audit checks ID membership, not semantic correspondence. It does not show complete coverage of candidate rules, correct requirement interpretation, or executable tests. The original summary's `i_traceable_ratio` checked only whether arrays were nonempty, so it alone did not establish reference resolution.

## 6. Discussion and Limitations

The pilot illustrates a distinction between inspectable structure and validated test behavior. Candidate rules and ID references can expose artifacts for review, yet empty inputs prevent the retained outputs from supporting executable coverage claims. A schema-constrained response is not sufficient evidence of a usable test suite.

The invalid evaluator is a direct construct-validity failure, not a minor source of uncertainty around an otherwise interpretable effect. Recomputing confidence intervals or changing statistical tests would not repair it. The unavailable R04 output must also remain distinct from an observed unsuccessful test suite.

The run used one model identifier, one retained run per unit, fixed execution order, and authored synthetic requirements. These choices prevent estimating sampling variability, separating order effects from condition effects, or generalizing across models and production systems. The PC-01 development history and smoke check cannot supply the missing execution evidence for MTD-12.

### 6.1 Implemented Evaluation Repairs

The revised local pipeline provides unit-specific input schemas and deterministic checks of concrete stimuli and complete oracles. State-based tests replay ordered events from constructor states; decision-table tests use explicit condition assignments. Default omission is not credited as an explicitly supplied page boundary. Credit-rejection causes must be isolated to earn their individual rubric credit. The rubric remains a finite authored subset, not exhaustive behavior or code coverage.

Positive and negative controls reject empty input objects, incorrect oracles, unsupported transitions, and nonexistent rule references. A fixed adapter executed 63 hand-authored calibration records against the 12 Java subjects without adding inputs or repairing expected values. All matched their declared observations. These records validate parts of the evaluator and adapter; they are not model-generated results or independent expert validation. Known prose--implementation ambiguities are documented and fail closed. Shared interface conventions define required snapshot fields and units for all prompting conditions.

Primary coverage checks input, precondition, and oracle independently of rule-ID references. Structural ID validity is reported separately. Successful schema-conforming outputs with wrong oracles can score zero; service failures remain missing output. Retry logs and a durable request-budget ledger prevent silently replacing service failures or exceeding the authorized request limit.

### 6.2 Planned Controlled Comparison

The versioned internal protocol adds a multi-technique single-response comparator to generic and single-technique prompting. The intended primary contrast is the integrated workflow against that multi-technique comparator, not against a baseline prohibited from producing a rule artifact. Repetitions are nested within requirement units; schedules are shuffled with a recorded seed. Both prompts and source snapshots are retained. Because staged generation uses an additional call, the comparison is not budget-matched and cannot isolate every component's causal effect.

Independent review of ambiguous mappings and a masked sample remains necessary. The protocol is not a public preregistration, and MTD-12 has already informed development. Any repeated evaluation on it remains exploratory. The mutation harness selects only tests with supported oracles that pass the original Java subject, excludes handwritten calibration suites, and checks mutant identities before comparing conditions. A harness calibration is not a generated-suite mutation result.

Only a completed, version-controlled evaluation can address the intended comparison. Such work would constitute new evidence, not retrospective validation of the legacy scores. No improved performance, universal LLM weakness, or reconciliation-induced quality tradeoff is established here.

## 7. Conclusion and Artifact Status

This exploratory pilot retained operational evidence of response completion, token usage, and structural rule-ID references. Its coverage evaluator was invalid, and all returned MTD-12 input objects were empty. The staged workflow's efficacy therefore remains untested by the retained run. PC-01 separately documents a local contract–runtime discrepancy and must not be conflated with synthetic benchmark execution.

Legacy result files are preserved locally, including invalid summaries for auditability. A public archival deposit, complete raw retry logs for MTD-12, independent blind mapping, and generated-suite mutation results are not established. The next evidential step is a validated executable evaluation; no new results are claimed in this revision.

## References

- [1] J. Wang, Y. Huang, C. Chen, Z. Liu, S. Wang, and Q. Wang, "Software Testing With Large Language Models: Survey, Landscape, and Vision," *IEEE Transactions on Software Engineering*, vol. 50, no. 4, pp. 911–936, Apr. 2024. DOI: [10.1109/TSE.2024.3368208](https://doi.org/10.1109/TSE.2024.3368208)
- [2] P. Ammann and J. Offutt, *Introduction to Software Testing*, 2nd ed. Cambridge University Press, 2016.
- [3] ISTQB, *Certified Tester Foundation Level (CTFL) Syllabus*, Version 4.0, International Software Testing Qualifications Board, 2023.
- [4] M. Schäfer, S. Nadi, A. Eghbali, and F. Tip, "An Empirical Evaluation of Using Large Language Models for Automated Unit Test Generation," *IEEE Transactions on Software Engineering*, vol. 50, no. 1, pp. 85–105, Jan. 2024. DOI: [10.1109/TSE.2023.3334955](https://doi.org/10.1109/TSE.2023.3334955)
- [5] W. C. Ouedraogo, K. Kabore, H. Tian, Y. Song, A. Koyuncu, J. Klein, D. Lo, and T. F. Bissyande, "LLMs and Prompting for Unit Test Generation: A Large-Scale Evaluation," in *Proc. 39th IEEE/ACM Int. Conf. Automated Software Engineering (ASE)*, 2024, pp. 2464–2465. DOI: [10.1145/3691620.3695330](https://doi.org/10.1145/3691620.3695330)
- [6] G. Ryan, S. Jain, M. Shang, S. Wang, X. Ma, M. K. Ramanathan, and B. Ray, "Code-Aware Prompting: A Study of Coverage-Guided Test Generation in Regression Setting using LLM," *Proc. ACM Softw. Eng.*, vol. 1, no. FSE, pp. 951–971, Jul. 2024. DOI: [10.1145/3643769](https://doi.org/10.1145/3643769)
- [7] B. R. Korraprolu, P. Pinninti, and Y. R. Reddy, "Test Case Generation for Requirements in Natural Language - An LLM Comparison Study," in *Proc. 18th Innovations in Software Engineering Conference (ISEC)*, 2025, pp. 1–5. DOI: [10.1145/3717383.3717389](https://doi.org/10.1145/3717383.3717389)
- [8] N. B. Hasan, Md. A. Islam, J. Y. Khan, S. Senjik, and A. Iqbal, "Automatic High-Level Test Case Generation using Large Language Models," in *Proc. IEEE/ACM 22nd Int. Conf. Mining Software Repositories (MSR)*, 2025, pp. 674–685. DOI: [10.1109/MSR66628.2025.00105](https://doi.org/10.1109/MSR66628.2025.00105)
- [9] W. Wang *et al.*, "TESTEVAL: Benchmarking Large Language Models for Test Case Generation," in *Findings of the Association for Computational Linguistics: NAACL 2025*, 2025. DOI: [10.18653/v1/2025.findings-naacl.197](https://doi.org/10.18653/v1/2025.findings-naacl.197)
- [10] Q. Zhang, Y. Shang, C. Fang, S. Gu, J. Zhou, and Z. Chen, "TestBench: Evaluating Class-Level Test Case Generation Capability of Large Language Models," *arXiv preprint arXiv:2409.17561*, 2024.
- [11] S. B. Hossain and M. B. Dwyer, "TOGLL: Correct and Strong Test Oracle Generation with LLMs," in *Proc. IEEE/ACM 47th Int. Conf. Software Engineering (ICSE)*, 2025, pp. 1475–1487. DOI: [10.1109/ICSE55347.2025.00098](https://doi.org/10.1109/ICSE55347.2025.00098)
- [12] I. Hayet, A. Scott, and M. d'Amorim, "ChatAssert: LLM-Based Test Oracle Generation With External Tools Assistance," *IEEE Transactions on Software Engineering*, vol. 51, no. 1, pp. 305–319, Jan. 2025. DOI: [10.1109/TSE.2024.3519159](https://doi.org/10.1109/TSE.2024.3519159)
- [13] M. Ferreira, L. Viegas, J. P. Faria, and B. Lima, "Acceptance Test Generation with Large Language Models: An Industrial Case Study," in *Proc. IEEE/ACM Int. Conf. Automation of Software Test (AST)*, 2025. DOI: [10.1109/AST66626.2025.00007](https://doi.org/10.1109/AST66626.2025.00007)
- [14] X. Guo, C. Li, and T. Tsuchiya, "Boundary Value Test Input Generation Using Prompt Engineering with LLMs: Fault Detection and Coverage Analysis," *arXiv preprint arXiv:2501.14465*, 2025.
- [15] W. Sisomboon, J. Kaewyotha, and W. Songpan, "Automated Software Test Case Generation Using Directional Partially Weighted Ensemble Large Language Models With Retrieval-Augmented Generation (RAG)," *IEEE Access*, vol. 14, pp. 31124–31145, 2026. DOI: [10.1109/ACCESS.2026.3667925](https://doi.org/10.1109/ACCESS.2026.3667925)
- [16] Spring PetClinic REST Project, "Spring PetClinic Sample Application (REST API)," GitHub Repository, 2026. [Online]. Available: https://github.com/spring-petclinic/spring-petclinic-rest [Accessed: 2026-11-15].
