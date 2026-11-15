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
