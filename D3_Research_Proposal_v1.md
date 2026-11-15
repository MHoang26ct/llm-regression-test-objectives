# D3 — Research Proposal v1

## Working title

**Technique-Aware LLM-Assisted Functional Test Design: A Controlled Evaluation of Integrated Black-Box Testing Techniques**

## 1. Motivation and problem

Requirement-driven functional test design is commonly performed with complementary black-box techniques. Equivalence Partitioning (EP) and Boundary Value Analysis (BVA) address input-domain constraints; Decision Table Testing (DTT) represents combinations of business conditions and actions; State Transition Testing (STT) represents history-dependent behaviour. A requirement may require more than one of these techniques. For example, an account-locking requirement can contain boundary constraints on failed-login attempts, decision conditions on user status, and transitions among active, locked, and reset states.

Recent studies show that LLMs can generate tests from natural-language requirements and high-level test artifacts (D2: P02–P08). However, the resulting test cases must still be evaluated for validity, coverage, traceability, and fault-revealing capability. A generic prompt does not require the model to identify which test-design structures occur in a requirement, to record its intermediate reasoning in reusable artifacts, or to reconcile duplicated cases across techniques. Conversely, applying multiple techniques without rules for applicability and reconciliation may inflate a test suite without improving its quality.

This study will therefore evaluate a technique-aware LLM-assisted workflow. It will identify applicable techniques for each requirement unit, derive explicit test-design rules, generate candidate test cases, reconcile overlapping cases, and retain links from requirements to test-design rules and test cases. The study concerns tester assistance, not autonomous replacement of human judgement.

## 2. Research objective

To determine whether an explicit workflow that integrates EP, BVA, DTT, and STT produces more complete, valid, traceable, and fault-revealing requirement-driven functional tests than generic or single-technique LLM prompting.

## 3. Research questions

- **RQ1 — Coverage:** To what extent does the integrated workflow improve requirement coverage and technique-rule coverage compared with generic and single-technique LLM prompting?
- **RQ2 — Quality:** How does the workflow affect test-case validity, traceability completeness, and redundancy?
- **RQ3 — Fault revelation:** For executable subject systems, how does the workflow affect mutation score and detection of selected seeded or historical faults?
- **RQ4 — Failure modes:** Which recurrent errors arise during technique identification, test-rule derivation, test generation, reconciliation, and oracle construction?
- **RQ5 — Practical cost:** What are the latency, recorded token usage, and human-review effort associated with each condition under the chosen hosted access route?

## 4. PICOC

| Element | Definition |
|---|---|
| **Population** | Publicly available executable software features with behavioural requirements or equivalent documentation. |
| **Intervention** | A technique-aware LLM-assisted workflow that selects and combines EP, BVA, DTT, and STT, then preserves requirement → rule → test traceability. |
| **Comparison** | B0: generic requirement-to-test prompt; B1: one applicable technique at a time; optional B2: human-authored or project tests when a fair mapping is available. |
| **Outcomes** | Requirement coverage, technique-rule coverage, validity, traceability completeness, redundancy, mutation score, compilation/execution success, latency, token usage, and review effort. |
| **Context** | Requirement-driven black-box functional testing. Java/JUnit/PIT is the provisional execution environment. |

## 5. Study design

### 5.1 Subject-selection protocol

The benchmark will be a curated set of approximately 12–20 requirement units from public, locally executable systems. A candidate must provide:

1. source code with a reproducible build;
2. a behavioural artifact that supports a defensible requirement unit, such as an OpenAPI contract, user workflow documentation, acceptance criterion, or issue with an accepted behavioural specification;
3. a runnable test oracle or a practical route to implement tests;
4. a suitable open-source license; and
5. behaviour that exercises at least one target technique.

The corpus should deliberately contain EP/BVA-only, DTT-only, STT-only, and hybrid requirements. The system list will be frozen before prompt evaluation. A feature log will document why each requirement was included and which source artifact supports it.

### 5.2 Experimental conditions

| Condition | Prompting/design protocol | Purpose |
|---|---|---|
| **B0 — Generic** | Provide the requirement and request functional test cases. | Represents unstructured LLM use. |
| **B1 — Single-technique** | Prompt for the primary applicable technique only; use a predeclared technique-selection rubric. | Tests the value of explicit integration over focused prompting. |
| **I — Integrated** | Identify technique applicability; derive explicit EP/BVA classes, DTT rules, and/or STT transitions; generate tests; reconcile overlap; attach traceability links. | Proposed workflow. |

All conditions will receive the same requirement artifact and a matched output schema. The model, model version, decoding settings, maximum output budget, auxiliary context, date, and rerun policy will be fixed and reported. Generated content will be stored before human correction.

### 5.3 Evaluation

Two reviewers will independently label generated tests against a predeclared rubric where feasible. Disagreements will be adjudicated and reported. The rubric will separate:

- requirement coverage;
- coverage of explicit test-design rules;
- validity of preconditions, input/event, steps, and expected outcomes;
- traceability to the requirement and derived rule;
- duplicate or subsumed tests; and
- execution status and mutation outcome when tests are executable.

For the executable subset, candidate tests will be transformed into JUnit tests only under a documented, uniform implementation protocol. PIT will generate mutants. Mutation score will report killed, surviving, timeout, no-coverage, and excluded mutants separately. The experiment will not treat fluent natural-language output as valid without rubric or execution evidence.

### 5.4 Analysis plan

The primary experimental unit is a **requirement unit × experimental condition**. Since the same requirement is evaluated under each condition, comparisons will be paired. For small and potentially non-normal samples, the primary analysis will use paired permutation tests or bootstrap confidence intervals, accompanied by effect sizes and paired plots. Mutation outcomes will be analysed at the test-suite/requirement level, not by incorrectly treating each mutant as an independent requirement observation. Multiple runs per condition will be used if model variability remains material after deterministic settings are selected.

## 6. Candidate contribution and boundary

The candidate contribution is not the generic use of an LLM for test generation. It is a reproducible, traceable workflow for selecting and reconciling complementary black-box test-design techniques, evaluated against matched prompting baselines on executable public subjects.

This claim remains conditional. The closest records in the initial collection, especially P08, will be compared in full text before the final novelty statement is fixed. The study excludes direct code-driven unit-test generation as its primary task, non-functional testing, security testing, and unsupported claims of universal LLM correctness.

## 7. Provisional hypotheses

- **H0-1:** Integrated prompting does not differ from B0 or B1 in technique-rule coverage.
- **H1-1:** Integrated prompting has higher technique-rule coverage than B0 and B1.
- **H0-2:** Integrated prompting does not differ from B0 or B1 in test-case validity or traceability completeness.
- **H1-2:** Integrated prompting improves validity and/or traceability completeness compared with B0 and B1.
- **H0-3:** For the executable subset, integrated prompting does not differ from B0 or B1 in mutation score.
- **H1-3:** For the executable subset, integrated prompting achieves a higher mutation score than B0 and B1.

## 8. Assumptions to verify

- **Execution default:** Java, JUnit 5, Maven or Gradle, and PIT mutation testing are the provisional defaults because they support a clear executable evaluation path.
- **Primary model locked by author (2026-11-15):** `gemini-3.5-flash-lite` via direct Gemini API Free Tier. Smoke and pilot calls returned the requested model version; intermittent HTTP 503s occurred and are logged/retried. See `Pilot_PC01_Gemini.md`. No OpenCode harness or local inference is used.
- **Evidence boundary:** no claim of novelty, superiority, or statistical effect will be made until the benchmark, generated outputs, and analyses exist.
