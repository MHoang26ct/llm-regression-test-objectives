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
