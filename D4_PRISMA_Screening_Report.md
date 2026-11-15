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
