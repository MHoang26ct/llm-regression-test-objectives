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
