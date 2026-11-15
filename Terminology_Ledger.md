# Terminology Ledger

| Canonical term | First-use definition | Decision |
|---|---|---|
| Large language model (LLM) | A generative language model used in this study to analyse requirements and propose test artifacts. | Use **LLM** after first expansion. Do not use “AI” as a synonym when a specific model is meant. |
| LLM-assisted test design | A human-verifiable workflow in which an LLM produces intermediate test-design artifacts and candidate tests. | Preferred study framing; does not imply autonomous testing. |
| Equivalence Partitioning (EP) | A black-box technique that divides the input domain into expectedly equivalent classes. | Use **EP**, not “equivalence class analysis.” |
| Boundary Value Analysis (BVA) | A black-box technique that selects values at and around specified input boundaries. | Use **BVA** after first expansion. |
| Decision Table Testing (DTT) | A technique that derives tests from condition–action combinations expressed as decision rules. | Use **DTT** after first expansion. |
| State Transition Testing (STT) | A technique that derives tests from states, events, transitions, and expected outcomes. | Use **STT** after first expansion. |
| Technique-aware workflow | The proposed workflow that explicitly selects, applies, and reconciles EP, BVA, DTT, and STT. | Use this descriptor until a method name is justified and chosen. |
| Requirement unit | One self-contained behavioural statement or feature fragment used as an experimental subject. | This is the primary unit for coverage and paired comparison. |
| Test-design rule | An explicit equivalence class, boundary, decision-table rule, or state transition derived from a requirement unit. | Distinct from a generated test case. |
| Test case | A test artifact containing preconditions, inputs/events, steps where relevant, and expected outcome. | Can be high-level or executable; label the type explicitly. |
| Test oracle | The criterion that determines whether observed behaviour is correct. | Do not equate it with an expected output when an oracle is richer. |
| Mutation score | Proportion of non-equivalent mutants killed by a test suite. | Report surviving, killed, timeout, and excluded mutants separately. |
| Validity | Agreement of a generated test case with the supplied requirement and applicable test-design rule. | Requires human review and/or executable oracle; never infer from fluent wording alone. |
| Traceability completeness | Presence and correctness of links requirement unit → test-design rule → generated test case. | Keep as a separate outcome from coverage. |
