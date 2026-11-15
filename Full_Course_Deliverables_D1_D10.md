# Complete Research Deliverables (10-Week Engineering Curriculum)

**Topic:** Technique-Aware LLM-Assisted Functional Test Design  
**Evaluation Model:** Google Gemini 3.5 Flash-Lite (Direct REST API)  
**Benchmark:** Multi-Technique Test Design Benchmark (MTD-12, 12 Executable Java Units)  

---



\newpage

# D1. Problem Statement

# D1 — Problem Statement

## Working title

**Technique-Aware LLM-Assisted Functional Test Design: Integrating Equivalence Partitioning, Boundary Value Analysis, Decision Tables, and State Transition Testing**

## Problem statement

Functional test design translates behavioural requirements into test conditions, test cases, expected outcomes, and execution steps. In practice, a single requirement may contain several test-design structures at once. Input constraints call for Equivalence Partitioning (EP) and Boundary Value Analysis (BVA), combinations of business conditions call for Decision Table Testing, and behaviour that depends on previous events or system status calls for State Transition Testing. Treating these structures independently can leave gaps at their interactions, whereas applying every technique without coordination can create duplicate or inconsistent test cases.

Large language models (LLMs) can assist with transforming natural-language requirements into test cases. However, a generated test suite is only useful when its cases are valid with respect to the specification, cover the relevant test-design rules, remain traceable to the requirement, and can reveal faults when executed. A generic request to generate test cases does not require the model to identify which black-box testing techniques apply, represent their rules explicitly, reconcile overlapping outputs, or distinguish valid tests from unsupported assumptions. Consequently, it is not yet established whether an explicit multi-technique workflow improves test-design quality over generic LLM prompting or prompts that apply only one technique at a time.

This study investigates a technique-aware LLM-assisted workflow for functional test design. Given a natural-language or semi-structured requirement, the workflow will: (1) identify applicable test-design techniques; (2) derive equivalence classes and boundary values, decision rules, and/or states and transitions as appropriate; (3) generate test cases from these intermediate artifacts; and (4) reconcile duplicates while preserving a link from every test case to its source requirement and test-design rule. The workflow is intended as decision support for testers, not as an autonomous replacement for test-engineering judgement.

The study will evaluate the workflow on a curated, reproducible benchmark of publicly available executable systems and associated behavioural artifacts. Each selected system or feature must provide a buildable execution environment, a usable behavioural specification such as API documentation, user-facing workflow documentation, or acceptance criteria, and a permissive license for research reuse. The benchmark will contain requirement units that exercise EP/BVA, Decision Table Testing, State Transition Testing, and hybrid cases. The exact systems will be selected using predefined eligibility criteria and documented before experimentation.

The proposed workflow will be compared with two baselines: generic LLM prompting for test-case generation and single-technique LLM prompting. Where an executable oracle is available, generated test cases will be implemented or mapped to executable tests and assessed using mutation analysis or known seeded faults. The main outcomes will be requirement coverage, technique-rule coverage, test-case validity, traceability completeness, redundancy, fault-revealing capability, generation cost, and latency. All model versions, prompt templates, decoding settings, executions, and human validation decisions will be preserved for reproducibility.

The central question is therefore not whether an LLM can produce plausible-looking tests, but whether explicit coordination of complementary black-box techniques produces test suites that are more complete, valid, traceable, and fault-revealing under a controlled evaluation. The study is bounded to requirement-driven black-box functional testing. It does not claim to evaluate source-code unit-test generation, security testing, performance testing, or unrestricted autonomous testing agents.

## Research objective

To design and empirically evaluate an LLM-assisted workflow that integrates EP, BVA, Decision Table Testing, and State Transition Testing for requirement-driven functional test design, compared with generic and single-technique LLM prompting.

## Provisional research questions

- **RQ1:** To what extent does the integrated workflow improve requirement and technique-rule coverage compared with generic and single-technique prompting?
- **RQ2:** How does the integrated workflow affect the validity, traceability, and redundancy of generated test cases?
- **RQ3:** Where executable systems are available, how does the integrated workflow affect fault-revealing capability compared with the baselines?
- **RQ4:** What failure modes arise when an LLM applies and combines multiple black-box testing techniques?

## Scope and boundary

- **Included:** requirement-driven black-box functional test design; EP, BVA, Decision Table Testing, and State Transition Testing; public and reproducible executable systems.
- **Excluded:** direct source-code unit-test generation, non-functional testing, security testing, proprietary systems, and claims that LLM output is correct without human or executable validation.

## Evidence note

The literature-backed statement of the research gap, the exact benchmark selection, and any claim of novelty will be finalized only after D2–D6. This document is a problem framing, not a claim that no prior integrated approach exists.


---


\newpage

# D2. Search Strategy

# D2 — Initial Literature Search Strategy (Draft)

## Purpose

Identify 15–20 relevant and verifiable primary studies for scoping the topic, then expand the retained set for the PRISMA-based review in D4–D6.

## Research-concept blocks

| Block | Terms |
|---|---|
| LLM | "large language model*" OR LLM OR ChatGPT OR "generative AI" |
| Test-generation task | "test case generation" OR "test design" OR "test generation" OR "requirements-based testing" OR "requirements-based test generation" |
| Requirement input | requirement* OR "use case*" OR "user stor*" OR specification* |
| Black-box technique | "equivalence partition*" OR "boundary value analysis" OR "boundary value testing" OR "decision table testing" OR "state transition testing" |
| Evaluation | evaluation OR benchmark OR coverage OR validity OR traceability OR "mutation testing" OR "fault detection" |

## Core queries

1. `("large language model*" OR LLM OR ChatGPT OR "generative AI") AND ("test case generation" OR "test design" OR "requirements-based testing")`
2. `("large language model*" OR LLM OR ChatGPT) AND ("boundary value analysis" OR "equivalence partition*") AND testing`
3. `("large language model*" OR LLM OR ChatGPT) AND ("decision table testing" OR "state transition testing")`
4. `("requirements-based test generation" OR "requirements-based testing") AND ("decision table" OR "state transition" OR "boundary value")`
5. `("LLM-based test generation" OR "large language model" AND testing) AND (benchmark OR evaluation OR coverage OR mutation OR "fault detection")`

## Sources and order

1. **CrossRef / publisher metadata:** peer-reviewed software-engineering papers and DOI verification.
2. **arXiv:** recent CS preprints; retained papers will be clearly labelled as preprints.
3. **Semantic Scholar / Google Scholar:** citation chaining and discovery only; metadata will be verified at publisher or DOI source.
4. **ACM Digital Library, IEEE Xplore, SpringerLink, ScienceDirect:** full-text and venue verification where accessible.

## Initial inclusion criteria

- Published or preprinted in English from 2020 onward.
- Studies LLMs or related generative models for software-test generation, test design, requirements analysis, or test evaluation.
- Gives a method, dataset/subject systems, evaluation, or directly relevant conceptual treatment of at least one target black-box technique.
- Has accessible bibliographic metadata and full text or a sufficiently detailed abstract.

## Initial exclusion criteria

- Purely promotional tool pages, tutorials, patents, or non-scholarly blog posts.
- Studies about code completion that do not produce or assess tests.
- Studies limited to security, performance, or fuzz testing without a requirement-driven functional-test component.
- Duplicates, inaccessible records with unverifiable metadata, or studies lacking enough methodological detail to classify.

## Screening fields for the Initial Paper Collection Sheet

`ID | citation | DOI/arXiv | venue | year | peer-review status | input artifact | testing technique(s) | LLM/model | baseline | subject systems/dataset | metrics | key finding | stated limitation | include decision | reason`

## Benchmark eligibility criteria for experimental phase

A subject system/feature must have all of the following:

1. Publicly available source code and a reproducible local build/run path.
2. Behavioural artifacts that can support defensible requirements, such as API specification, workflow documentation, or acceptance criteria.
3. Functional behaviour suitable for at least one target technique; the full benchmark should contain both single-technique and hybrid cases.
4. A viable test oracle, existing tests, or a way to assess mutants/seeded faults.
5. License terms compatible with research reuse and publication of derived test artifacts.
6. Reasonable setup cost for a ten-week project.

**Important:** Defects4J may be useful as a fault/mutation reference, but it is not by itself a requirements-source benchmark. It will not be used unless paired with adequate behavioural artifacts.


---


\newpage

# D2. Initial Paper Collection

# D2 — Initial Paper Collection Sheet

**Search date:** 2026-10-26  
**Workflow:** multi-source discovery; Crossref metadata verification followed by publisher/DOI checking.  
**Target:** initial scoping set of 18 studies. This is not yet the final PRISMA corpus.

## Search and verification note

An OpenAlex search was attempted first but returned HTTP 429 (rate limited). Discovery therefore continued with Crossref metadata, arXiv discovery, and publisher-result pages. Every included record below has a DOI or arXiv identifier. Full-text eligibility, detailed methods, and final inclusion will be assessed in D4.

## Initial collection

| ID | Verified record | Venue/year | Main relevance | Initial decision |
|---|---|---|---|---|
| P01 | Wang, J. *et al.* **Software Testing With Large Language Models: Survey, Landscape, and Vision.** DOI: [10.1109/TSE.2024.3368208](https://doi.org/10.1109/TSE.2024.3368208) | *IEEE Transactions on Software Engineering*, 2024 | Field-level survey; maps testing tasks, models, prompts, challenges. | Include — background/snowballing |
| P02 | Korraprolu, B. R., Pinninti, P., & Reddy, Y. R. **Test Case Generation for Requirements in Natural Language – An LLM Comparison Study.** DOI: [10.1145/3717383.3717389](https://doi.org/10.1145/3717383.3717389) | ISEC, 2025 | Directly evaluates LLM-generated tests from natural-language requirements. | Include — core |
| P03 | Ferreira, M., Viegas, L., Faria, J. P., & Lima, B. **Acceptance Test Generation with Large Language Models: An Industrial Case Study.** DOI: [10.1109/AST66626.2025.00007](https://doi.org/10.1109/AST66626.2025.00007) | IEEE/ACM AST, 2025 | Acceptance-test generation and industrial evaluation. | Include — core |
| P04 | Hasan, N. B. *et al.* **Automatic High-Level Test Case Generation using Large Language Models.** DOI: [10.1109/MSR66628.2025.00105](https://doi.org/10.1109/MSR66628.2025.00105) | IEEE/ACM MSR, 2025 | High-level tests from requirement-related artifacts. | Include — core |
| P05 | Koziolek, H. *et al.* **Automated Control Logic Test Case Generation using Large Language Models.** DOI: [10.1109/ETFA61755.2024.10711016](https://doi.org/10.1109/ETFA61755.2024.10711016) | IEEE ETFA, 2024 | LLM-assisted control-logic testing; potentially relevant to decision/state structures. | Include — core pending full text |
| P06 | Karmouda, O., Ghaouat, M., & Feuilloley, G. **Automated Test Case Generation from Natural Language Requirements Using Large Language Models.** DOI: [10.1007/978-3-032-07995-4_18](https://doi.org/10.1007/978-3-032-07995-4_18) | FTC / LNNS, 2025 | Direct requirement-to-test generation. | Include — core pending full text |
| P07 | Wang, W. *et al.* **TESTEVAL: Benchmarking Large Language Models for Test Case Generation.** DOI: [10.18653/v1/2025.findings-naacl.197](https://doi.org/10.18653/v1/2025.findings-naacl.197) | Findings of NAACL, 2025 | Benchmark and evaluation-design evidence. | Include — evaluation/benchmark |
| P08 | Sisomboon, W., Kaewyotha, J., & Songpan, W. **Automated Software Test Case Generation Using Directional Partially Weighted Ensemble Large Language Models With Retrieval-Augmented Generation (RAG).** DOI: [10.1109/ACCESS.2026.3667925](https://doi.org/10.1109/ACCESS.2026.3667925) | *IEEE Access*, 2026 | Uses BVA, EP, use-case and state-transition criteria; close competitor. | Include — priority full-text comparison |
| P09 | Chang, H.-F. & Shokrolah Shirazi, M. **A Systematic Approach for Assessing Large Language Models’ Test Case Generation Capability.** DOI: [10.3390/software4010005](https://doi.org/10.3390/software4010005) | *Software*, 2025 | Benchmark design; reports boundary-related strengths/limits. | Include — evaluation |
| P10 | Schaefer, M., Nadi, S., Eghbali, A., & Tip, F. **An Empirical Evaluation of Using Large Language Models for Automated Unit Test Generation.** DOI: [10.1109/TSE.2023.3334955](https://doi.org/10.1109/TSE.2023.3334955) | *IEEE Transactions on Software Engineering*, 2024 | Strong baseline for LLM testing; source-code unit-test scope differs from this study. | Include — contextual/baseline design |
| P11 | Ouedraogo, W. C. *et al.* **LLMs and Prompting for Unit Test Generation: A Large-Scale Evaluation.** DOI: [10.1145/3691620.3695330](https://doi.org/10.1145/3691620.3695330) | ASE, 2024 | Model and prompt comparisons at scale. | Include — contextual/baseline design |
| P12 | Ryan, G. *et al.* **Code-Aware Prompting: A Study of Coverage-Guided Test Generation in Regression Setting using LLM.** DOI: [10.1145/3643769](https://doi.org/10.1145/3643769) | *Proceedings of the ACM on Software Engineering*, 2024 | Multi-stage prompting and fair baseline construction. | Include — methodological comparison |
| P13 | Hossain, S. B. & Dwyer, M. B. **TOGLL: Correct and Strong Test Oracle Generation with LLMs.** DOI: [10.1109/ICSE55347.2025.00098](https://doi.org/10.1109/ICSE55347.2025.00098) | ICSE, 2025 | Oracle strength and mutation/real-bug evaluation. | Include — fault-detection protocol |
| P14 | Hayet, I., Scott, A., & d’Amorim, M. **ChatAssert: LLM-Based Test Oracle Generation With External Tools Assistance.** DOI: [10.1109/TSE.2024.3519159](https://doi.org/10.1109/TSE.2024.3519159) | *IEEE Transactions on Software Engineering*, 2025 | Validation, oracle correctness, use of tools/feedback. | Include — validity/oracle protocol |
| P15 | Wang, G. *et al.* **Mutation-Guided Unit Test Generation With a Large Language Model.** DOI: [10.1109/TSE.2026.3682975](https://doi.org/10.1109/TSE.2026.3682975) | *IEEE Transactions on Software Engineering*, 2026 | Mutation-guided test-generation evaluation. | Include — fault-detection protocol |
| P16 | Haldar, S. & Capretz, L. F. **Automated test plan generation using large language models.** DOI: [10.1007/s11219-026-09744-9](https://doi.org/10.1007/s11219-026-09744-9) | *Software Quality Journal*, 2026 | Test-planning layer; may inform test-design artifacts. | Include — contextual |
| P17 | Zhang, Q. *et al.* **Large Language Model-Enhanced Test Case Generation.** DOI: [10.1109/CBASE67452.2025.11335495](https://doi.org/10.1109/CBASE67452.2025.11335495) | CBASE, 2025 | RAG and structured prompting for test generation. | Include — contextual pending quality assessment |
| P18 | Wang, J. *et al.* **Boundary Value Test Input Generation Using Prompt Engineering With LLMs: Fault Detection and Coverage Analysis.** arXiv: [2501.14465](https://arxiv.org/abs/2501.14465) | arXiv preprint, 2025 | BVA-specific LLM study; directly relevant but not peer-reviewed at this stage. | Include — core, label as preprint |

## Provisional synthesis, not a final gap claim

1. The set contains substantial work on LLM-generated unit tests, prompts, coverage, and test oracles.
2. It also contains requirement-driven and high-level test-generation studies, so the proposed paper must not claim that this area is unexplored.
3. P08 is especially important: it already combines several closed-box criteria. The proposed study must compare its exact scope, technique set, artifacts, baseline design, and availability of code/data before asserting any novelty.
4. The defensible candidate contribution is currently narrower: **an explicitly traceable, per-requirement technique-selection and reconciliation workflow, evaluated against generic and single-technique prompting on public executable systems.** This is only a candidate contribution until full-text screening is complete.

## Next screening actions

- Retrieve and read P02–P09 in full first; extract input artifacts, target test level, techniques, model settings, baselines, metrics, subjects, reproducibility artifacts, and limitations.
- Use backward and forward citation chaining from P01, P02, P03, P05, P08, and P18.
- Separate requirement-driven functional testing from code-driven unit-test generation in the Literature Matrix.
- Search explicitly for `("decision table" OR "state transition") AND (LLM OR "large language model") AND test` to determine whether direct competitors exist.


---


\newpage

# D3. Research Proposal v1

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


---


\newpage

# D4. PRISMA Screening Report

# D4 — PRISMA Screening Report

**Status:** preliminary, reproducible title/abstract screening. Full-text screening is in progress and will be completed before D6.  
**Review question:** What empirical evidence exists on LLM-assisted generation of requirement-driven/high-level functional tests, especially where black-box test-design techniques or evaluation of coverage, validity, traceability, and fault revelation are explicit?

## 1. Sources and search record

| Source | Role | Search date | Result used in this report |
|---|---|---:|---|
| Crossref | Metadata discovery and DOI verification | 2026-10-26 | Primary bibliographic source for the 18-record initial set |
| arXiv | CS preprint discovery and accessible full text | 2026-10-26 | One BVA-focused preprint, P18 |
| ACM DL / IEEE publisher pages | Venue confirmation and abstract/full-text access where available | 2026-10-26 to 2026-10-30 | Confirmed metadata and selected abstracts |
| OpenAlex | Planned discovery source | 2026-10-26 | Not used after HTTP 429 rate limiting; failure recorded |

Search strings and eligibility rules are preserved in `D2_Search_Strategy_Draft.md`.

## 2. Eligibility criteria

### Include in the core evidence corpus

A paper must:

1. report an LLM or generative-model approach to creating high-level, acceptance, or functional test artifacts from requirements, use cases, workflow models, or equivalent behavioural specifications;
2. evaluate the approach with a defined subject set, benchmark, human assessment, executable oracle, or explicit test-quality metrics; and
3. provide enough method detail to extract input artifact, generated artifact, baseline or comparator, and at least one outcome.

### Retain as contextual evidence, but exclude from the core corpus

- Surveys and benchmark papers used for terminology, search chaining, or evaluation design.
- Code-driven unit-test or test-oracle generation, where source code rather than requirements is the primary input.
- White-box BVA studies with useful mutation methodology but a different testing scope.
- Test-planning papers that do not generate or assess requirement-derived functional tests.

### Exclude entirely

- Promotional material, tutorial/blog posts, incomplete records, duplicates, and papers outside software testing.

## 3. Screening process and consistency controls

- A structured decision log assigns one reason to every non-core record.
- Decisions use the paper's stated **input artifact**, **generated artifact**, and **evaluation**, rather than keywords in its title alone.
- Ambiguous records are labelled `full-text pending`, never treated as proof of a research gap.
- For the final D4 version, two independent screeners should classify the core candidates. Agreement and the adjudication procedure will be reported. At this stage, one screener performed reproducible preliminary screening.

## 4. Current flow

```mermaid
flowchart TD
    A[Records identified from Crossref, arXiv and publisher records\nn = 18] --> B[Duplicates removed\nn = 0]
    B --> C[Title and abstract screened\nn = 18]
    C --> D[Excluded from core corpus\nn = 8]
    C --> E[Reports retained for full-text assessment\nn = 10]
    E --> F[Core empirical candidates\nn = 8]
    E --> G[Contextual candidate\nn = 2]
    D --> H[Contextual evidence retained separately\nn = 8]
```

The flow represents the **initial 18-record collection only**, not a claim of exhaustive systematic-review retrieval. Citation chaining and targeted technique queries will expand the search before the final PRISMA count is frozen.

## 5. Decision log

| ID | Preliminary decision | Reason |
|---|---|---|
| P01 | Contextual | Field survey; not a primary requirement-to-test experiment. |
| P02 | Core candidate | Natural-language requirements are the stated input; LLM test generation is evaluated. |
| P03 | Core candidate | Acceptance-test generation and industrial case-study scope. |
| P04 | Core candidate | High-level test-case generation from requirement-related artifacts. |
| P05 | Core candidate | Control-logic test generation; must verify artefact and technique scope in full text. |
| P06 | Core candidate | Natural-language requirement-to-test focus; full text pending. |
| P07 | Contextual candidate | Test-generation benchmark; contributes evaluation design rather than the target workflow. |
| P08 | Core candidate, priority | Multi-technique requirement-driven generation; possible closest comparator. |
| P09 | Contextual candidate | LLM test-generation assessment, but code/control-flow input rather than requirements. |
| P10 | Contextual | Source-code unit-test generation. |
| P11 | Contextual | Unit-test and prompting evaluation, not requirement-driven functional testing. |
| P12 | Contextual | Code-aware coverage-guided regression test generation. |
| P13 | Contextual | Test-oracle generation from code/test context. |
| P14 | Contextual | Test-oracle generation from code/test context. |
| P15 | Contextual | Mutation-guided unit-test generation. |
| P16 | Contextual | Test-plan generation; requirement-to-functional-test evidence unclear. |
| P17 | Core candidate | LLM-assisted test-case generation; full technique/input scope pending. |
| P18 | Contextual | Full text confirms white-box BVA over C/C++ code, not requirements-driven black-box test design. |

## 6. Important evidence boundary

P18 confirms that LLMs have already been evaluated for BVA-style test-input generation using coverage and fault detection. Its scope is **white-box C/C++ input generation** and therefore does not establish that the proposed requirement-driven black-box workflow is novel. Conversely, it prevents us from claiming novelty for “LLM-assisted BVA with mutation evaluation” alone.

P08 remains the highest-priority full-text comparison because its metadata/abstract identify multiple closed-box criteria. The final contribution statement will be changed or narrowed if P08 already contains equivalent technique selection, cross-technique reconciliation, traceability, public executable artifacts, and fair baselines.

## 7. Next actions to finalize D4

1. Obtain and extract full text for P02–P08 and P17.
2. Run backward/forward citation chaining from P02, P03, P05, P08, and P18.
3. Search targeted DTT/STT queries, then deduplicate and update this flow.
4. Apply the eligibility criteria to full text and publish the final counts, reasons, and inter-reviewer agreement.


---


\newpage

# D5. Literature Review Matrix

# D5 — Literature Matrix

**Legend:** `NR` = not reported in metadata/abstract inspected so far. `Core candidate` means the study is undergoing full-text screening, not that it is already accepted into the final review corpus.

| ID | Input artifact | Generated artifact / task | Techniques or guidance | Model / approach | Evaluation subjects | Metrics / evidence | Main limitation or relevance to this study | Screening role |
|---|---|---|---|---|---|---|---|---|
| P01 | Literature corpus | Survey / taxonomy | Broad testing tasks | Review of 102 studies | 102 studies | Landscape, task/model/prompt analysis | Maps the field but supplies no primary requirement-to-test result. | Contextual |
| P02 | Natural-language technical requirements | Test cases | NR from retrieved abstract | Six general-purpose LLMs | Requirements linked to a Simulink model | Coverage; adequacy discussion | Direct input match. Reported limitations on complex, interdependent requirements motivate rule-level modelling. | Core candidate |
| P03 | Acceptance-level requirements, industrial case | Acceptance tests | NR pending full text | LLM-based generation | Industrial case study | NR pending full text | High relevance to realistic acceptance-test workflow and external validity. | Core candidate |
| P04 | Use cases / requirement-related data | High-level natural-language test cases | NR pending full text | Multiple LLMs; human evaluation reported in abstract | Use-case → high-level test-case dataset | Human evaluation; alignment effectiveness | Relevant to high-level testing, but its exact use of EP/BVA/DTT/STT must be checked. | Core candidate |
| P05 | Control-logic specification, pending verification | Test cases | Control logic; exact technique mapping pending | LLM approach | NR | NR | Could overlap with DTT/STT-like behaviour; requires full-text extraction. | Core candidate |
| P06 | Natural-language requirements | Test cases | NR | LLMs | NR | NR | Directly aligned by title, but venue/method quality and reproducibility must be assessed. | Core candidate |
| P07 | Test-generation benchmark | Benchmark / model evaluation | NR | Multiple LLM benchmark | Benchmark tasks | Benchmark scores | Useful for evaluation design, but not necessarily requirement-driven functional test design. | Contextual candidate |
| P08 | 16 structured enterprise requirements | Acceptance test cases | BVA, EP, Use Case, STT; abstract does not mention DTT | Five-LLM ensemble + RAG | 16 requirement cases from finance, logistics, education | 16 criteria; coverage and cross-validation claims | Closest identified competitor. Must check public data, decision-table scope, baselines, traceability and reproducibility before novelty claims. | Core candidate — priority |
| P09 | Program/control-flow and variable-usage compositions | Unit tests | Boundary values in simple conditions noted | GPT-4o and GPT-3.5-Turbo using GBCV benchmark | Generated programs | Capability assessment | Useful benchmark evidence but code/control-flow rather than requirements input. | Contextual candidate |
| P10 | Function code, signatures, usage examples | Executable unit tests | Context-rich adaptive prompting | GPT-3.5-turbo; TestPilot | 25 npm packages / 1,684 API functions | Statement/branch coverage, similarity | Strong LLM-test baseline design but code-driven JavaScript unit testing. | Contextual |
| P11 | Java code/classes | Unit tests | Prompt engineering variants | Four LLMs, five prompting techniques | 690 Java classes; 216,300 tests | Correctness, readability, coverage, bug detection | Supports fair prompt/model controls, not requirement-driven testing. | Contextual |
| P12 | Source code, dependencies, execution paths | Regression unit tests | Multi-stage, path-guided prompting | SymPrompt | Challenging methods from Python projects | Correct generation, coverage | Supports staged prompting rationale but uses code/path information. | Contextual |
| P13 | Code/test context | Test assertions/oracles | Oracle refinement | Fine-tuned code LLMs; TOGLL | 110 Java projects + 25 unseen projects | Correctness, diversity, mutant and real-bug detection | Strong mutation/oracle protocol; different input and output task. | Contextual |
| P14 | Code summaries, examples, static/dynamic feedback | Test oracles | External tool assistance | ChatAssert | Public oracle dataset | Oracle correctness and repair outcomes | Shows value of validation feedback; not requirement-to-test generation. | Contextual |
| P15 | Code + mutation feedback | Unit tests | Mutation-guided iteration | LLM-based | NR from metadata | Mutation outcomes | Relevant only for optional feedback-loop extension, not core baseline. | Contextual |
| P16 | NR | Test plans | NR | LLMs | NR | NR | May help distinguish test planning from test-case generation; full text needed only if scope overlaps. | Contextual |
| P17 | Prototype/interface or requirements, pending verification | Test cases | RAG and structured prompting, pending verification | LLM-enhanced generation | Real-world modules, per abstract | Coverage, pass rate, generation efficiency | Potentially relevant; need to assess requirement provenance and baseline fairness. | Core candidate |
| P18 | C/C++ source code | Test inputs | White-box BVA | GPT-4o with four prompt variants | Eight small programs; manually injected mutants | Kill rate, statement coverage, branch coverage; three runs | Useful BVA and mutation-method evidence. Explicitly outside the requirement-driven black-box scope. | Contextual |

## Cross-study comparison: what is known and what remains open

| Dimension | Evidence observed | Status for the proposed study |
|---|---|---|
| Requirement-to-test generation | P02–P08 and P17 show that the general task is already studied. | Do not claim task-level novelty. |
| Single-technique BVA with LLMs | P18 evaluates prompt-engineered BVA test inputs and mutation outcomes. | Keep BVA as a component only; do not market it as a standalone novelty. |
| Multi-technique generation | P08 explicitly lists BVA, EP, Use Case and STT. | Compare full method closely; DTT and rule reconciliation need evidence-based differentiation. |
| Staged prompting | P12 shows staged, guided prompting can improve code-driven tests. | The proposed stages must be tied to inspectable black-box rules, not only chain-of-thought style output. |
| Fault detection and test oracles | P13–P15 establish strong protocols for executable evaluation. | Use comparable reporting: compilation/execution status, mutant categories, and reproducible scripts. |
| Traceability | No retrieved abstract yet establishes requirement → explicit technique rule → test-case traceability as its evaluated outcome. | Candidate contribution only; verify in P02–P08/P17 full texts. |
| Public executable requirement benchmark | Evidence not yet established in the retained records. | Build a curated benchmark only if public artifacts and selection protocol are released. |

## Extraction rules for the final version

- Replace every `NR` only after reading the paper or a verified artifact.
- Quote no performance number without recording the exact dataset, metric definition, comparator, and experimental condition.
- Distinguish a paper’s reported claim from the present study’s inference.
- Mark preprints and non-peer-reviewed records clearly in all later prose.


---


\newpage

# D6. Literature Review Report

# D6 — Literature Review Report

## LLM-Assisted Functional Test Design: From Generic Generation to Technique-Aware, Traceable Evaluation

**Review status:** Draft based on the preliminary screened corpus in `D4_PRISMA_Screening_Report.md` and the evidence matrix in `D5_Literature_Matrix.md`. Citation keys such as P02 refer to `D2_Initial_Paper_Collection.md`. The final manuscript version must replace these keys with verified reference-list citations after full-text extraction.

## 1. Scope and review question

Large language models (LLMs) have become an active topic in software testing because they can transform natural-language descriptions, code, examples, and execution feedback into candidate test artifacts. The relevant research landscape is broad: it includes unit-test generation, test-oracle generation, test input generation, acceptance testing, high-level test design, mobile GUI testing, and fuzzing. This review narrows the scope to a more specific question: **what evidence supports LLM-assisted generation of requirement-driven functional tests, and what remains unresolved when multiple black-box test-design techniques must be coordinated?**

The review treats a requirement-driven functional test as an artifact derived primarily from a behavioural requirement, use case, workflow, API contract, or comparable specification. This boundary is important. Source-code unit-test generation may provide valuable evidence about prompts, executable evaluation, or mutation analysis, but it does not by itself demonstrate that an LLM correctly interprets stakeholder-facing behaviour. Similarly, a model may generate fluent test descriptions without establishing that the tests are valid, cover the intended rule, or reveal faults.

The initial search identified 18 records. Eight studies are currently core empirical candidates because they report or appear to report LLM-assisted high-level, acceptance, control-logic, or requirements-based test generation (P02–P08 and P17). The remaining records are retained as contextual evidence on evaluation, test oracles, prompting, and mutation testing. This distinction prevents code-driven findings from being misrepresented as direct evidence for requirement-driven black-box testing.

## 2. The broad LLM-for-testing landscape

The survey by Wang *et al.* (P01) shows that LLM use in software testing spans multiple tasks and is shaped by model selection, prompt engineering, available context, and validation strategy. Across this literature, the central methodological issue is not merely generation. A practical test artifact must satisfy at least four conditions: it must be meaningful for the system behaviour, be executable or reviewable, expose an oracle or expected result, and contribute useful coverage or fault-revealing power.

Code-driven research illustrates both the potential and the limitation of general-purpose LLM test generation. TestPilot (P10), large-scale prompting studies (P11), and code-aware staged prompting approaches (P12) evaluate tests generated from implementation context, focal methods, dependencies, execution paths, or feedback. These studies provide mature practices for recording model configuration, applying matched baselines, and reporting correctness and coverage. However, their input is source code or source-derived context. Their results therefore cannot answer whether a model has faithfully transformed a natural-language requirement into a test-design model.

Research on LLM-based oracle generation offers a second relevant lesson. ChatAssert (P14) combines LLM output with static and dynamic feedback to improve candidate oracles, while TOGLL (P13) evaluates oracle correctness, diversity, mutants, and real bugs. These studies make clear that a test's apparent plausibility is not an adequate quality metric. The proposed study should preserve this principle by validating each generated test against the source requirement and an explicit test-design rule, and by executing a subset of tests against mutant programs where feasible.

## 3. Requirement-driven and high-level test generation

A small but growing literature addresses tests generated from requirements rather than code. Korraprolu *et al.* (P02) compare six general-purpose LLMs for test-case generation from technical requirements written in natural language. Their study is directly aligned with the proposed input setting and indicates that coverage can be incomplete when requirements are complex, interdependent, or multi-layered. This evidence supports a focus on requirement structure rather than a generic instruction to “generate test cases.”

Other work examines higher-level test artifacts. Ferreira *et al.* (P03) present an industrial acceptance-test generation case study, and Hasan *et al.* (P04) address automatic high-level test-case generation using LLMs. These studies are important because acceptance and high-level tests are normally defined in behavioural language and must remain understandable to testers and stakeholders. They also motivate metrics beyond code coverage, such as requirement alignment, validity of expected outcomes, and human assessment. The exact model configurations, input formats, and reproducibility artifacts of these studies remain subject to full-text extraction before they are used for detailed claims.

Control-logic and requirements-to-test research may be especially relevant to multi-technique test design. Koziolek *et al.* (P05) address control-logic test-case generation, while Karmouda *et al.* (P06) explicitly target natural-language requirements. These papers must be inspected in full to determine whether they model conditional business rules, states, and transitions explicitly or rely primarily on textual prompting. That distinction matters because the present study's candidate contribution depends on explicit intermediate artifacts rather than hidden model reasoning.

The closest identified study is Sisomboon *et al.* (P08), which reports a retrieval-augmented ensemble approach evaluated on 16 enterprise requirements across finance, logistics, and education. Its abstract identifies Boundary Value Analysis (BVA), Equivalence Partitioning (EP), use-case testing, and State Transition Testing (STT). This result rules out a simplistic novelty claim that LLMs have never been used with more than one black-box technique. Before finalizing the current paper's contribution, P08 must be compared on five dimensions: (1) whether technique applicability is selected explicitly per requirement; (2) whether it uses Decision Table Testing (DTT), not only use-case testing; (3) whether it produces inspectable test-design rules; (4) whether generated tests preserve requirement-to-rule-to-test traceability; and (5) whether its data, prompts, baselines, and executable subjects are publicly reproducible.

## 4. Technique-specific evidence and the need for integration

Classical black-box techniques do different jobs. EP divides the input space into representative classes; BVA targets values at and around boundaries; DTT makes condition-action combinations explicit; and STT models legal and illegal behaviour following events from different states. A requirement can contain one technique's structure or several simultaneously. For example, an API workflow may specify a parameter range, distinct actions under role and status combinations, and a sequence of state changes. A generic test-generation prompt has no requirement to distinguish these structures or explain why a particular case belongs in the suite.

Existing BVA-focused LLM evidence reinforces this concern. Guo, Li, and Tsuchiya (P18) evaluate prompt-engineered boundary-value test input generation on eight C/C++ programs. They compare boundary-focused and general prompts using fault detection, statement coverage, and branch coverage, with three runs per prompt. Their results show that boundary wording alone did not consistently improve fault detection, particularly when general prompts also generated boundary-like cases. They further find that increasing the number of generated inputs did not guarantee improved effectiveness. The study is useful for experimental design because it separates test quantity from test quality and evaluates mutants. Its scope, however, is white-box input generation from code, not black-box testing from requirements.

This evidence suggests that merely naming BVA, EP, DTT, and STT in a prompt is not a sufficient intervention. A stronger workflow should require the model to first expose a technique-specific representation: equivalence classes and boundaries for EP/BVA, a rule table for DTT, and states/transitions for STT. Candidate tests should then be derived from these representations, reconciled across techniques, and linked to their source. Such an approach is not automatically superior; it must be tested against a generic prompt and a single-technique prompt under comparable information, output budget, model settings, and reviewer protocol.

## 5. Evaluation practices and methodological implications

The literature identifies several necessary layers of evaluation. First, generation must be assessed for **validity**: whether a test's preconditions, actions or inputs, and expected outcome follow from the requirement. Second, **coverage** must be defined at the requirement and test-design-rule level, not solely through code coverage. Third, **traceability** is needed to make the suite reviewable: a reader should be able to identify the requirement and EP/BVA class, decision rule, or state transition represented by a test. Fourth, executable subjects permit **fault-revealing evaluation** through seeded or tool-generated mutants, although mutation score should not be interpreted as a complete proxy for real-world defect detection.

The proposed study combines these layers. The primary unit will be a requirement unit under each experimental condition. The integrated condition will identify applicable techniques, derive explicit rules, generate tests, and reconcile overlap. It will be compared with a generic requirement-to-test prompt and a single-technique prompt. Human review will assess requirement coverage, rule coverage, validity, traceability, and redundancy. For an executable subset, test suites will be implemented under a common protocol and evaluated with PIT mutation testing in a Java/JUnit environment.

A curated benchmark is justified only if its construction is transparent. Each selected feature must have publicly available source code, an executable build, a behavioural artifact such as an API contract or workflow documentation, a license permitting reuse, and a feasible oracle. Spring Petclinic REST is a promising candidate because it is Apache-2.0 licensed, has a Maven build, an OpenAPI specification, a locally runnable H2 configuration, and existing API/non-regression tests. Its current public commit must be pinned before use. Nevertheless, its OpenAPI specification primarily supplies API and input constraints; it may provide limited DTT or STT behaviour. The final benchmark should therefore include multiple feature types or clearly report that the external-validity claim is limited to the available requirement structures.

## 6. Provisional gap and contribution boundary

The initial synthesis supports a narrow, testable research question rather than a field-wide novelty claim. Requirement-to-test generation and multi-technique LLM evaluation already exist. BVA-specific LLM generation with mutation-based outcomes also exists. The unresolved issue is whether a requirement-driven workflow that **explicitly selects, derives, and reconciles EP, BVA, DTT, and STT artifacts** produces better rule coverage, validity, traceability, redundancy, and fault-revealing results than matched generic and single-technique prompting.

This statement is provisional until the closest full texts, especially P08, are extracted and compared. If those studies already provide the same technique selection, artifact-level reconciliation, traceability, public executable benchmark, and controlled baselines, the proposed paper must change direction. Possible alternatives would be a replication study, a benchmark/resource paper, or a focused investigation of a specific unresolved dimension such as DTT–STT interaction or traceability-aware human review.

## 7. Limitations of the current review

This report is not yet a completed systematic review. The current corpus began with 18 verified records, and several candidate papers require full-text assessment. OpenAlex rate limiting constrained one discovery route, although Crossref, arXiv, and publisher sources were used as fallbacks. The literature is also evolving rapidly, which increases the risk that a close competitor may appear between search and submission. The final D4–D6 package will therefore document search dates, exact queries, source-specific retrieval, deduplication, full-text exclusions, citation chaining, and all decisions that change the contribution framing.

## References to verify and format

See `D2_Initial_Paper_Collection.md` for verified DOI/arXiv identifiers and `D5_Literature_Matrix.md` for source-to-claim mapping. No paper should be cited in the final manuscript until its metadata and the specific supporting claim have been checked against the source text.


---


\newpage

# D7. Variable Definition Sheet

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


---


\newpage

# D8. Hypothesis Statement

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


---


\newpage

# D9. Research Proposal v2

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


---


\newpage

# D10. Model Lock and Pilot Protocol

# D10 — Model Lock and Pilot Record

## Model decision

**Primary model:** `gemini-3.5-flash-lite` through Google's direct Gemini API Free Tier.

- User selected and locked model on 2026-11-15.
- No OpenCode model, agent harness, or local inference participates in experimental generation.
- Record every response's `modelVersion`; it must match `gemini-3.5-flash-lite` for the primary comparison.
- Free Tier has quota/rate limits and may use submitted data to improve Google products. Inputs used so far are public Petclinic OpenAPI material only.
- Key stays outside workspace at `~/.config/testing-paper/gemini.key` (`0600`). Never log, copy, or commit key contents.
- HTTP 503 is an API availability failure. Retry at most once under current pilot script; log every attempt. Do not score failed requests as zero-quality outputs.

## Access/model smoke tests

| Model | Call | Result | Decision |
|---|---|---|---|
| `gemini-3.8-flash` | Model metadata | HTTP 200 | Model exists for key/project. |
| `gemini-3.8-flash` | Inference | HTTP 503 (high demand), then timeout | Not selected. |
| `gemini-3.6-flash` | Minimal inference | HTTP 200, output `OK` | Runs were variable; B0/B1 timed out in one later pilot. Not selected. |
| `gemini-3.5-flash-lite` | Minimal inference and pilot calls | HTTP 200 with returned version; intermittent HTTP 503 | Selected by user; retry/log availability errors. |

## Pilot evidence

All pilots use requirement PC-01 from Spring Petclinic REST OpenAPI at source commit `e1987d2b4715b30f8b97050b3a399fdcadf92cb3`. PC-01 is development data, not confirmatory benchmark data.

| Run | Model | B0 | B1 | I | Interpretation |
|---|---|---|---|---|---|
| `pilot_results/20261113T144214Z/` | `gemini-3.5-flash-lite` | 3 tests, 401 tokens | 6 tests, 610 tokens | 4 tests, 1,525 tokens across rule + test calls | I omitted `size=101`; B0/B1/I one run each. Explicit rule links did not ensure complete coverage. |
| `pilot_results/20261115T053602Z/` | `gemini-3.5-flash-lite` | — | — | I: 5 proposed rules + 4 tests, 1,858 tokens total | Structured JSON succeeded. Rule derivation merged invalid partitions; generation omitted `size=101` and default behavior. Explicit links resolved but were incomplete. Development-only.
| `pilot_results/20261113T143830Z/` | `gemini-3.5-flash-lite` | 3 tests | 6 tests | Rule-derivation call failed twice with HTTP 503 | Demonstrates intermittent availability, not quality failure. |

Pilot scripts and artifacts:

- `pilot_gemini.py` — direct REST API runner; two-call integrated condition; shared JSON schema; usage metadata; one retry for HTTP 429/503; request excludes API key.
- `pilot_results/` — all raw successful responses, errors, request bodies, timestamps, token counts and durations.
- `Pilot_PC01_Gemini.md` — manual interpretation and method limitations.

## Protocol decisions from pilot

1. **B0:** Generic requirement-to-test prompt. Output may optionally identify rule basis, but self-reported rule IDs are not the primary coverage measure.
2. **B1:** BVA-only prompt. Earlier pilot erroneously asked for both EP and BVA; script now instructs BVA only. Historical run remains marked invalid for B1 comparison.
3. **I:** Two direct API calls: (a) derive explicit applicable technique rules in JSON; (b) generate tests from those candidate rules, linking to rule IDs. Rules are model-generated candidates, not gold labels. Independent validation needed.
4. **Common evaluation:** Freeze an atomic gold-rule set before generation on each unseen requirement. Reviewers map all B0/B1/I cases to this same gold set. Compare validated rule coverage, validity and redundancy. Report I's explicit link correctness separately.
5. **Availability:** Preserve 503, timeouts, malformed outputs, schema failures, model version, request settings and token counts. Never treat outages as failed tests or exclude them silently.
6. **Fairness:** Same model, requirement artifact, allowed context, test schema, output-token ceiling, decoding controls where supported, and retry rule. I necessarily uses an extra call; report total calls, tokens and latency. Add a common test-budget analysis where feasible.
7. **Execution:** Generated expected results are hypotheses until tested. Run candidates on the clean subject. Keep specification–implementation mismatches as separate observed findings. Do not compute mutation score from tests that already fail the unmodified program.
8. **No confirmatory claims yet:** One public requirement cannot support generalization, inferential statistics, model ranking or superiority claims. PC-01 is excluded from confirmatory sample because it shaped the prompts.

## Next gate

- Finish a stable staged I pilot on PC-01 only as development data.
- Freeze gold-rules/rubric and output protocol.
- Select at least 12 unseen requirement units from oracle-clean, executable subjects, with DTT and STT evidence, before confirmatory calls.
- Then predeclare paired analysis unit, endpoint, exclusion rules, and retry limits.


---
