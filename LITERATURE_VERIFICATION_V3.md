# V3 literature and claim boundaries

Checked 2026-11-27. Full-text source hashes and retrieval records are saved in
`experiment_results_v3/literature/source_downloads.json`. Local full texts are in
`.tools/literature_v3/`; publisher copyright is retained. This is a targeted
comparison, not a systematic review or an exhaustive novelty proof.

| Source | Material actually inspected | Relevance and boundary |
|---|---|---|
| Yang et al., *On the Evaluation of Large Language Models in Unit Test Generation*, ASE 2024, DOI 10.1145/3691620.3695529, arXiv:2406.18181v2 | Author full text, especially §§2.3–2.7, §3.3 and validity discussion | Already studies CoT and fixed-pass/buggy-fail detection on Defects4J. §2.5 targets patched public methods; §2.6 inserts common imports; §2.7 recursively removes uncompilable methods to obtain coverage. V3 instead uses whole known classes, a common aggregate standard-price cap, and preserves unedited suites with non-deliveries in the operational denominator. Do not claim to introduce this detection criterion or to be the first planning comparison. |
| Zhang et al., *Multi-Agent LLM Collaboration for Unit Test Generation via Human-Testing-Inspired Workflows*, arXiv:2607.09101v1 (2026) | Author full text, §§III-D, IV-A5, V-A, V-B | TestAgent already uses a requirement planner, generator and reviewer. It has repository/tool access, retrieves existing tests, and iterates using execution feedback. §IV-A5 states no output-token limit; §V-A compares costs after generation. Its §V-B concerns suspected faults in the current version, with a two-author review. V3 evaluates a narrower, static two-stage workflow under an enforced aggregate cap and isolated historical buggy/fixed execution. This is a methodological contrast, not evidence that V3 outperforms TestAgent. |
| Nan, Guo, Liu and Xia, *Test Intention Guided LLM-Based Unit Test Generation*, ICSE 2025, pp. 1026–1038, DOI 10.1109/ICSE55347.2025.00243 | Publisher abstract/metadata; full-text publisher request returned HTTP 403 | IntUT explicitly represents test intentions including inputs, mock behavior and expected results. This alone rules out novelty claims for explicit intentions before test code. Detailed claims about its budget policy or implementation are withheld because full text was not retrieved. |
| Schäfer et al., *An Empirical Evaluation of Using Large Language Models for Automated Unit Test Generation*, TSE 50(1), 85–105 (2024), DOI 10.1109/TSE.2023.3334955; arXiv:2302.06527 | Author full text, especially §II-B Algorithm 2 and test-generation paragraphs; publisher metadata checked | TestPilot adds implementation/docs/examples to prompts, makes minor syntactic fixes, executes and deduplicates tests, and re-prompts using failure feedback. V3 is an unrepaired Java workflow comparison, not a TestPilot replication or cross-paper score comparison. |
| Just, Jalali and Ernst, *Defects4J: A Database of Existing Faults to Enable Controlled Testing Studies for Java Programs*, ISSTA 2014, pp. 437–440, DOI 10.1145/2610384.2628055 | Official pinned framework README and actual active-bug/trigger metadata; author PDF retrieved and publisher/author citation metadata cross-checked | Benchmark supplies real historical revisions and triggers. The V3 environment and counts come from executed local evidence, not the original paper's historical version counts. |
| Lakens, *Equivalence Tests: A Practical Primer for t Tests, Correlations, and Meta-Analyses* (2017), DOI 10.1177/1948550617697177 | Previously checked methodological source in project direction | A nonsignificant difference does not establish equivalence. V3 must define an operational margin prospectively and retain an insufficient-precision conclusion. Do not mechanically reuse a t-test for nested binary outcomes. |
| Lakens, *Sample Size Justification* (2022), DOI 10.1525/collabra.33267 | Previously checked methodological source in project direction | Sample justification can be precision- or resource-based; simulations and their assumptions must be shown. A small pilot cannot establish population ICCs or guarantee 90% power. |
| Hoeffding, *Probability Inequalities for Sums of Bounded Random Variables*, JASA 58(301), 13–30 (1963), DOI 10.1080/01621459.1963.10500830 | DOI registration metadata cross-checked; bounded-difference formula independently derived in protocol/code and checked on hand-computed unit examples | Independent-family weights yield the declared conservative guard. It does not remove the need for independence across families or turn 43 families into a sample of Java projects. |
| Google, Gemini API pricing, `gemini-3.1-flash-lite` Standard tier, accessed 2026-11-27 | Official page snapshot saved; text input .25USD and output including thinking 1.50USD per million tokens | These are the locked standard-price equivalents. Cached/batch/flex discounts and actual billing are not inferred. |

## Positioning to use in the manuscript

The study evaluates whether an explicit objective catalog is worth its budget
within a restricted historical regression-testing workflow. Its contribution is
the controlled comparison and auditable failure/cost accounting on the selected
benchmark slice. Explicit intentions, planning agents, execution-based evaluation,
and Defects4J bug detection all predate this study.

No cross-paper coverage or detection percentages are treated as direct comparisons
because model, context access, repair policies and units differ. No claim of
uncontaminated data, independent human adjudication, or broad Java generalization
is supported by these sources or by the current experimental design.

Additional retrieval records and SHA256 hashes are in
`experiment_results_v3/literature/additional_source_downloads.json`; Crossref
checks are in `bibliography_verification.json` and individual registration
snapshots. Some parallel Crossref calls returned HTTP429, so a failed registration
lookup is not treated as successful verification. Defects4J was instead verified
against its author PDF and publisher/author metadata; IntUT metadata was checked
against IEEE/ACM search results. A direct IEEE fetch returned HTTP202 with an
empty body, which does not provide full text. The IntUT full-text access limit
therefore remains in force. This record never treats an abstract as a full read.
