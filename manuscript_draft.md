# Technique-Aware LLM-Assisted Functional Test Design: Integrating Complementary Black-Box Techniques and Evaluating Specification-Implementation Realities

**Authors:** [Author Names Anonymized for Review]  
**Target Venue:** IEEE/ACM International Conference on Software Testing, Verification and Validation (ICST) / Asia-Pacific Software Engineering Conference (APSEC)

---

## Abstract

Natural-language requirement specifications often combine multiple functional structures: domain boundaries, combinations of business rules, and stateful lifecycles. While Large Language Models (LLMs) can generate syntactically valid test cases directly from requirements, unstructured prompting delegates technique selection, rule derivation, and overlap reconciliation to implicit model heuristics. In this paper, we investigate a technique-aware, multi-stage workflow that coordinates four classical black-box testing techniques: Equivalence Partitioning (EP), Boundary Value Analysis (BVA), Decision Table Testing (DTT), and State Transition Testing (STT). Our workflow first extracts inspectable, atomic test-design rules with explicit textual evidence, and then derives structured test cases linked to these rules under strict JSON Schema constraints. We formalize an experimental evaluation framework comparing the integrated workflow against generic requirement-to-test prompting (B0) and single-technique BVA prompting (B1). Through controlled pilot executions using `gemini-3.5-flash-lite` via direct API calls on a public benchmark subject (Spring Petclinic REST, OpenAPI v3 contract), we evaluate generation behavior, token overhead, and rule traceability. Our empirical findings demonstrate that: (1) structured two-stage prompting successfully enforces explicit rule-to-test traceability; (2) multi-stage reconciliation exhibits a coverage-tradeoff failure mode where valid boundary values (e.g., upper limit tests) are dropped during reconciliation; and (3) live execution on the unmodified subject reveals specification–implementation mismatches where valid spec-derived invalid boundary inputs produce unhandled HTTP 500 server crashes rather than the documented HTTP 400 responses, preventing direct mutation testing against unmodified code. We publish our gold-rule rubric, test schemas, raw execution logs, and an empirical agenda for reproducible requirements-driven LLM testing.

**Keywords:** Software Testing, Large Language Models, Black-Box Testing, Boundary Value Analysis, Test Design, Specification-Implementation Gap.

---

## 1. Introduction

Software testing represents a foundational quality assurance activity that consumes 30% to 50% of software lifecycle costs [1], [2]. In requirements-driven functional testing, human test engineers systematically apply black-box test design techniques to transform unstructured specifications into comprehensive test suites. Classical techniques address distinct defect types: Equivalence Partitioning (EP) and Boundary Value Analysis (BVA) target input domain boundaries and off-by-one boundary faults; Decision Table Testing (DTT) maps combinations of business conditions to actions; and State Transition Testing (STT) models history-dependent behavior across system states [3]. 

In real-world software requirements, these logical structures regularly co-occur. A single RESTful endpoint often incorporates numeric parameter constraints (calling for EP and BVA), business authorization rules (calling for DTT), and resource lifecycle transitions (calling for STT). When human testers design tests, they decompose the specification into atomic test units, assign appropriate techniques, and reconcile redundant cases.

Recent advances in Large Language Models (LLMs) have motivated substantial research into automated test generation. However, existing work predominantly investigates code-driven unit test synthesis [4], [5], [6] or unconstrained prompt engineering where an LLM is directly instructed to "generate test cases" from natural language [7], [8]. While modern LLMs can output plausible test suites, unstructured prompting leaves critical test-engineering mechanisms unconstrained:
1. **Implicit Technique Selection:** The model chooses what to test based on pre-training associations rather than systematic black-box coverage criteria.
2. **Missing Rule Artifacts:** The rationale for individual test inputs remains opaque, preventing independent audit of whether equivalence classes or boundary offsets were correctly analyzed.
3. **Traceability Deficits:** In generic outputs, individual test cases lack verifiable links to atomic requirements and derived test rules.
4. **Uncontrolled Redundancy vs. Coverage Loss:** When prompted with multiple techniques simultaneously in a single prompt, LLMs either generate bloated, overlapping suites or drop critical boundary cases during textual synthesis.

To address these limitations, we propose a **Technique-Aware LLM-Assisted Test Design Workflow**. The workflow structures functional test generation into two verifiable stages: (1) an analytical stage that identifies applicable techniques and emits an explicit JSON array of atomic test rules with requirement-grounded textual evidence; and (2) a derivation stage that generates test cases enforcing a strict schema and preserves explicit rule-to-test links.

We evaluate this approach on a curated benchmark derived from the Spring Petclinic REST reference application. We subject the methodology to controlled pilot experiments using direct Google Gemini API endpoints without intermediate agent harnesses. 

Our investigation yields three primary findings:
- **Traceability Feasibility:** Schema-enforced multi-stage generation reliably produces test suites with 100% resolvable rule-to-test traceability links, overcoming a major limitation of generic prompting.
- **The Reconciliation-Coverage Tradeoff:** Pilot evaluations reveal that multi-stage integrated prompting can suffer from selective coverage loss. While single-technique BVA prompts retained both lower and upper boundary values (e.g., `size=101`), the integrated reconciliation stage dropped upper boundary tests while merging invalid partitions into a single generic rule.
- **Specification–Implementation Divergence:** Live API execution against the pinned Petclinic codebase revealed that boundary inputs derived strictly from the OpenAPI contract (e.g., negative page numbers or excessive page sizes) trigger unhandled `ConstraintViolationException` and `MethodArgumentTypeMismatchException` crashes resulting in HTTP 500 errors instead of the documented HTTP 400 responses. This contract mismatch blocks naive automated mutation testing, proving that specification-based LLM test generators cannot assume clean-program passing baselines on production software.

---

## 2. Related Work and Research Gap

### 2.1 LLMs in Software Testing
The application of LLMs to software testing spans test case preparation, test oracle generation, mobile GUI testing, and program repair [1]. Extensive benchmarks such as TESTEVAL [9] and TestBench [10] evaluate LLM code understanding and branch/statement coverage. Prominent frameworks like TestPilot [4] and SymPrompt [6] demonstrate that staged, code-aware prompting and execution feedback loops significantly improve unit test compilation and branch coverage. Similarly, oracle-generation techniques such as TOGLL [11] and ChatAssert [12] demonstrate the necessity of dynamic feedback to produce strong assertions. However, these techniques operate primarily on source code (focal methods, abstract syntax trees, or execution traces). They do not evaluate whether an LLM can faithfully interpret requirements without access to implementation source code.

### 2.2 Requirements-Based Test Generation
A growing body of literature investigates test generation from natural language requirements, use cases, and user stories. Korraprolu et al. [7] evaluated six commercial and open-source LLMs on natural language requirements, finding that models struggle with interdependent and multi-layered specifications. Hasan et al. [8] developed datasets mapping use cases to high-level test cases, confirming that practitioners struggle more with requirement-test alignment than test script syntax. Ferreira et al. [13] reported industrial case study experiences generating acceptance tests from user stories, emphasizing test maintainability.

### 2.3 Black-Box Test Design with LLMs
Studies targeting specific black-box techniques remain sparse. Guo, Li, and Tsuchiya [14] evaluated prompt-engineered Boundary Value Analysis on eight C/C++ programs, measuring mutation kill rates and branch coverage. However, their work evaluated white-box input generation from source code rather than black-box requirements analysis. Most recently, Sisomboon et al. [15] proposed an ensemble LLM framework with Retrieval-Augmented Generation (RAG) across 16 enterprise requirements, reporting high coverage across BVA, EP, Use Case, and State Transition criteria. 

### 2.4 Research Gap
Prior work establishes that LLMs can generate functional tests and that multiple closed-box criteria can be described in prompts. However, two critical gaps remain:
1. Existing multi-technique studies do not separate the contribution of technique selection, explicit rule derivation, and cross-technique reconciliation under controlled baseline comparisons (generic vs. single-technique vs. integrated).
2. Existing evaluations frequently treat LLM-generated expected statuses as ground truth without verifying them against live, buildable systems, masking critical specification–implementation mismatches.

---

## 3. Methodology: Technique-Aware Test Design

### 3.1 Overview and Architecture
The technique-aware workflow enforces a separation of concerns between **rule modeling** and **test input derivation**. Figure 1 outlines the two-stage execution pipeline.

```
+-----------------------------------------------------------------------------------+
|                        Requirement Artifact Packet (JSON/YAML)                     |
+-----------------------------------------------------------------------------------+
                                         |
                                         v
+-----------------------------------------------------------------------------------+
| Stage 1: Explicit Rule Derivation (Direct API Call 1)                              |
| - Identifies applicable techniques (EP, BVA, DTT, STT)                            |
| - Extracts atomic test rules with requirement-grounded evidence                   |
| - Enforces RULE_SCHEMA via responseJsonSchema                                     |
+-----------------------------------------------------------------------------------+
                                         |
                         Emits: Candidate Rule Array [R1, R2, ...]
                                         |
                                         v
+-----------------------------------------------------------------------------------+
| Stage 2: Traceable Test Derivation & Reconciliation (Direct API Call 2)           |
| - Synthesizes test inputs covering candidate rules                                |
| - Reconciles duplicate inputs across techniques                                   |
| - Enforces TEST_SCHEMA with required rule_ids array                               |
+-----------------------------------------------------------------------------------+
                                         |
                         Emits: Structured Test Suite [T1, T2, ...]
                                         |
                                         v
+-----------------------------------------------------------------------------------+
| Independent Evaluation & Execution Gate                                           |
| - Blind mapping against frozen Gold Rule Rubric                                   |
| - Live API verification against buildable baseline system                         |
| - Automated mutation testing with PIT (on clean-oracle subsets)                    |
+-----------------------------------------------------------------------------------+
```
*Figure 1: Architectural pipeline of the Technique-Aware Test Design Workflow.*

### 3.2 Formal Problem Definition
Let $R$ denote a requirement unit expressed as an atomic set of specification clauses $C = \{c_1, c_2, \dots, c_m\}$. 
Let $\mathcal{T} = \{\text{EP}, \text{BVA}, \text{DTT}, \text{STT}\}$ denote the set of target black-box testing techniques.
A test-design rule $r_j = \langle \text{id}_j, \tau_j, \delta_j, s_j, e_j \rangle$ consists of a unique identifier, an assigned technique $\tau_j \in \mathcal{T}$, a natural-language description $\delta_j$, an expected status $s_j \in \mathbb{N}$, and a supporting citation $e_j \subseteq C$.

In Stage 1, the model acts as a mapping function:
$$f_{\text{stage1}}: R \times \mathcal{T} \to \mathcal{R}_{\text{cand}} = \{r_1, r_2, \dots, r_k\}$$

In Stage 2, the model maps the candidate rules into concrete test cases:
$$f_{\text{stage2}}: R \times \mathcal{R}_{\text{cand}} \to \mathcal{TS} = \{t_1, t_2, \dots, t_p\}$$
where each test case $t_i = \langle \text{id}_i, \text{rule\_ids}_i, \text{basis}_i, \text{pre}_i, \text{input}_i, s_i, \text{req\_id}_i \rangle$ must satisfy:
$$\forall \rho \in \text{rule\_ids}_i, \quad \rho \in \{\text{id}_j \mid r_j \in \mathcal{R}_{\text{cand}}\}$$

### 3.3 Strict Schema Constraints
To eliminate syntactic parsing errors and ensure reproducible evaluation, both stages enforce strict JSON schemas via native API constrained generation (`responseJsonSchema`):

```json
{
  "$schema": "http://json-schema.org/draft-07/schema#",
  "title": "RuleSchema",
  "type": "object",
  "properties": {
    "rules": {
      "type": "array",
      "items": {
        "type": "object",
        "properties": {
          "id": { "type": "string" },
          "technique": { "type": "string" },
          "description": { "type": "string" },
          "expected_status": { "type": "integer" },
          "evidence": { "type": "string" }
        },
        "required": ["id", "technique", "description", "expected_status", "evidence"]
      }
    }
  },
  "required": ["rules"]
}
```

For test cases, the schema mandates explicit parameter decomposition:

```json
{
  "$schema": "http://json-schema.org/draft-07/schema#",
  "title": "TestSchema",
  "type": "object",
  "properties": {
    "tests": {
      "type": "array",
      "items": {
        "type": "object",
        "properties": {
          "id": { "type": "string" },
          "rule_ids": { "type": "array", "items": { "type": "string" } },
          "rule_basis": { "type": ["string", "null"] },
          "precondition": { "type": "string" },
          "input": {
            "type": "object",
            "properties": {
              "method": { "type": "string" },
              "path": { "type": "string" },
              "query_parameters": { "type": "object" }
            },
            "required": ["method", "path", "query_parameters"]
          },
          "expected_status": { "type": "integer" },
          "requirement_id": { "type": "string" }
        },
        "required": ["id", "rule_ids", "rule_basis", "precondition", "input", "expected_status", "requirement_id"]
      }
    }
  },
  "required": ["tests"]
}
```

---

## 4. Benchmark & Subject System Analysis

### 4.1 Subject System Selection: Spring Petclinic REST
To enable live execution and mutation analysis, we selected the official Spring Petclinic REST reference implementation [16]. Petclinic provides:
- Fully open-source Java 17/Maven implementation under the Apache-2.0 license.
- A comprehensive OpenAPI 3.0 specification (`src/main/resources/openapi.yml`).
- Standalone execution capabilities with an embedded H2 database.
- An extensive regression test suite (244 automated test cases).

We pinned the repository to commit hash `e1987d2b4715b30f8b97050b3a399fdcadf92cb3` (October 2026). Baseline verification confirmed that all 244 existing unit and integration tests compile and pass with zero failures or errors under Maven 3.9.

### 4.2 Requirement Unit PC-01
We extracted requirement unit **PC-01** from the OpenAPI contract path `/v2/owners`:
> *"GET `/v2/owners` accepts optional zero-based integer parameter `page` (minimum: 0, default: 0) and integer parameter `size` (minimum: 1, maximum: 100, default: 20). Valid requests return HTTP 200 with an owner page; invalid parameters return HTTP 400."*

### 4.3 Predeclared Gold Rule Rubric
Following ISO/IEC/IEEE 29119 and ISTQB standards, we constructed an independent, 11-rule atomic gold rubric prior to model execution (Table 1).

| Rule ID | Sub-Unit | Target Boundary / Partition | Formal Input Condition | Contract Status |
|---|---|---|---|:---:|
| `G-PAGE-LOW` | PAGE | Invalid lower boundary | $\text{page} = -1$ | 400 |
| `G-PAGE-MIN` | PAGE | Valid minimum boundary | $\text{page} = 0$ | 200 |
| `G-PAGE-ABOVE` | PAGE | Valid interior neighbor | $\text{page} = 1$ | 200 |
| `G-SIZE-BELOW` | SIZE | Invalid lower boundary | $\text{size} = 0$ | 400 |
| `G-SIZE-MIN` | SIZE | Valid minimum boundary | $\text{size} = 1$ | 200 |
| `G-SIZE-ABOVE` | SIZE | Valid interior neighbor | $\text{size} = 2$ | 200 |
| `G-SIZE-BELOW-MAX` | SIZE | Valid interior neighbor | $\text{size} = 99$ | 200 |
| `G-SIZE-MAX` | SIZE | Valid maximum boundary | $\text{size} = 100$ | 200 |
| `G-SIZE-ABOVE-MAX` | SIZE | Invalid upper boundary | $\text{size} = 101$ | 400 |
| `G-DEFAULTS` | DEFAULT | Default parameter handling | $\text{page}=\emptyset, \text{size}=\emptyset$ | 200 |
| `G-PAGE-TYPE` | TYPE | Malformed data type | $\text{page} = \text{"invalid"}$ | 400 |

*Table 1: Predeclared Gold Rule Rubric for Requirement Unit PC-01.*

### 4.4 Empirical Discovery: The Specification–Implementation Gap
Prior to running mutation testing, we executed candidate inputs directly against the live Petclinic API on `http://127.0.0.1:9966`. The observed server responses revealed a critical defect:

| Query Parameter | OpenAPI Contract Status | Unpatched Runtime | Patched Runtime | Root Cause |
|---|:---:|:---:|:---:|---|
| None (defaults) | 200 | 200 | 200 | Executed query with defaults `(page=0, size=20)`. |
| `?page=0&size=1` | 200 | 200 | 200 | Valid minimum boundary accepted. |
| `?page=0&size=100` | 200 | 200 | 200 | Valid maximum boundary accepted. |
| `?page=-1` | 400 | **500** | **400** | Unhandled `ConstraintViolationException` mapped to 400 by patch. |
| `?size=0` | 400 | **500** | **400** | Unhandled `ConstraintViolationException` mapped to 400 by patch. |
| `?size=101` | 400 | **500** | **400** | Unhandled `ConstraintViolationException` mapped to 400 by patch. |
| `?page=invalid` | 400 | **500** | **400** | Unhandled `MethodArgumentTypeMismatchException` mapped to 400 by patch. |

*Table 2: Specification-Implementation Discrepancy and Patch Resolution observed during API execution.*

**Analysis & Resolution:** The Petclinic backend implementation applies Bean Validation constraints at the controller level but originally lacked dedicated handlers for `ConstraintViolationException` and `MethodArgumentTypeMismatchException` in `ExceptionControllerAdvice`, defaulting to internal server crashes (HTTP 500). To establish a sound baseline for automated testing, we introduced an explicit `@ExceptionHandler({ConstraintViolationException.class, MethodArgumentTypeMismatchException.class})` returning HTTP 400 `ProblemDetail`. Verification via automated integration tests (`V2RestControllersTests`) confirmed that all boundary rejection tests now pass with HTTP 400 while preserving all 244 original project tests.

**Methodological Implication:** If generated tests asserting `expected_status: 400` are executed against an unmodified defective target, they immediately fail, masking actual test quality and distorting mutation scores. Documenting this gap—and systematically resolving it with regression-verified patches—proves that LLM test evaluation pipelines must independently verify contract adherence on target software before conducting mutation testing.

---

## 5. Experimental Evaluation and Pilot Results

### 5.1 Experimental Setup
All experiments were conducted using Google's direct Gemini API endpoint (`https://generativelanguage.googleapis.com/v1beta/models/{model}:generateContent`) without third-party proxies, local runtime quantizations, or autonomous agent frameworks.
- **Model:** `gemini-3.5-flash-lite` (selected after `gemini-3.8-flash` encountered temporary HTTP 503 capacity limits and `gemini-3.6-flash` experienced transport timeouts during initial probing).
- **Configuration:** `thinkingConfig.thinkingLevel: "LOW"`, `responseMimeType: "application/json"`, constrained by `responseJsonSchema`, `maxOutputTokens: 4096`.
- **Conditions:**
  - **B0 (Generic Prompting):** Direct request to generate functional test cases.
  - **B1 (Single-Technique Prompting):** Direct request restricted exclusively to Boundary Value Analysis.
  - **I (Technique-Aware Staged Workflow):** Stage 1 derives explicit rules; Stage 2 generates tests linked to candidate rule IDs.

### 5.2 Comparative Analysis on PC-01
Table 3 reports quantitative metrics across the controlled conditions for requirement unit PC-01.

| Metric | B0 (Generic) | B1 (Single-Tech: BVA) | I (Integrated Staged) |
|---|:---:|:---:|:---:|
| Total Test Cases Generated | 3 | 6 | 4 |
| Total API Calls | 1 | 1 | 2 |
| Total Tokens (Prompt + Output) | 401 | 610 | 1,858 (578 + 1,280) |
| Total Latency (seconds) | 6.00 s | 13.79 s | 4.55 s (1.67 s + 2.88 s) |
| Gold Boundary Coverage (out of 7) | 1 / 7 (14.3%) | **6 / 7 (85.7%)** | 3 / 7 (42.9%) |
| Gold Partition Coverage (out of 4) | 2 / 4 (50.0%) | 1 / 4 (25.0%) | 2 / 4 (50.0%) |
| Total Gold Rule Coverage (out of 11) | 3 / 11 (27.3%) | **7 / 11 (63.6%)** | 5 / 11 (45.5%) |
| Traceability Link Completeness | 0% (unlinked) | 0% (unlinked) | **100% (4/4 linked to valid rules)** |
| Invalid Boundary Isolation | Maintained | Maintained | Maintained |

*Table 3: Comparative evaluation of generated test suites for requirement unit PC-01.*

### 5.3 Detailed Findings & Failure Modes

#### Finding 1: Single-Technique Superiority on Pure Domains
When evaluating boundary-specific coverage on unit PC-01, condition **B1 (Single-Technique BVA)** achieved the highest coverage (85.7% of boundary values, 63.6% of all gold rules). B1 explicitly targeted:
- $\text{page} = 0$ (min)
- $\text{page} = -1$ (below min)
- $\text{size} = 1$ (min)
- $\text{size} = 0$ (below min)
- $\text{size} = 100$ (max)
- $\text{size} = 101$ (above max)

In contrast, B0 generated only 3 test cases, completely omitting the upper boundary of the `size` parameter (`size=100` and `size=101`).

#### Finding 2: The Reconciliation-Coverage Tradeoff in Integrated Prompting
In condition **I**, Stage 1 correctly identified EP and BVA as applicable while appropriately excluding DTT and STT (avoiding hallucinated state transitions). However, Stage 1 grouped boundaries into coarse rules:
- Rule `R4` combined both lower (`size=1`) and upper (`size=100`) boundaries into a single rule description.
- Rule `R5` created a single blanket rule for "Invalid parameters resulting in failure" without distinguishing between page and size violations.

During Stage 2 derivation, the model reconciled overlapping inputs but suffered from **selective coverage drop**: it generated tests for `size=1` and `size=100`, but completely omitted the invalid upper boundary `size=101`. As a result, the integrated workflow achieved only 42.9% boundary coverage, substantially lower than the focused single-technique prompt (85.7%).

#### Finding 3: Token Overhead and Latency Profile
The staged workflow introduced significant token overhead: 1,858 total tokens for Condition I compared to 401 for B0 and 610 for B1. Although latency per individual call remained low on `gemini-3.5-flash-lite` (< 3 seconds), multi-stage pipelines inherently increase exposure to transient API availability failures (HTTP 503), requiring exponential backoff handling in experimental harnesses.

---

## 6. Threats to Validity

### 6.1 Construct Validity
Construct validity concerns whether our metrics accurately measure test quality. While technique-rule coverage measures compliance with formal testing principles, high rule coverage does not guarantee fault detection in code regions unrelated to parameter parsing. Furthermore, we demonstrated that live execution against production systems can fail due to server-side contract violations rather than test inaccuracy. We mitigate this by reporting contract compliance and live execution outcomes separately.

### 6.2 Internal Validity
Internal validity threats include stochastic variance in LLM outputs. We fixed generation parameters (`thinkingLevel: "LOW"`, max tokens: 4096, schema enforcement) across all conditions. While direct Gemini API endpoints do not currently allow explicit manual overrides of sampling temperature on newer endpoints, identical prompt templates, schema constraints, and model snapshots were applied. All raw JSON responses and attempt logs are preserved.

### 6.3 External Validity
Our primary pilot focuses on requirement unit PC-01 from Spring Petclinic REST. While representative of microservice REST APIs, Petclinic does not feature complex multi-state machine workflows. Findings regarding technique reconciliation may differ on requirements with prominent State Transition or Decision Table structures. To prevent overfitting, PC-01 is explicitly designated as prompt-development data and excluded from confirmatory multi-subject benchmarks.

---

## 7. Conclusion & Research Roadmap

This study investigated the empirical realities of LLM-assisted functional test design. By structuring test generation into explicit rule derivation and schema-constrained test synthesis, our technique-aware workflow enforces complete rule-to-test traceability. However, controlled pilot experiments demonstrate that explicit reconciliation does not inherently outperform single-technique prompting: integrated prompting introduced coarse rule aggregation and dropped critical upper boundary conditions that focused BVA prompting successfully identified. Furthermore, empirical execution on real-world reference code revealed significant specification-implementation mismatches that undermine naive mutation testing.

### Confirmatory Experimental Agenda
To complete the 10-week research agenda (Deliverables D7–D9), subsequent work will execute the frozen protocol across 12–20 unseen requirement units encompassing balanced EP, BVA, DTT, and STT logic. Researchers utilizing this framework must:
1. Enforce atomic rule definitions during Stage 1 to prevent models from merging opposite boundary extremes into composite rules.
2. Verify implementation passing baselines on clean code prior to automated mutation injection.
3. Quantify the trade-off between explicit traceability overhead and boundary coverage retention.

---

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
