# Direct Gemini API pilot — PC-01

**Status:** exploratory only. Not a confirmatory experiment, not an executable test run, and not evidence of mutation-score improvement.

## Access checks

- Key stored outside workspace at `~/.config/testing-paper/gemini.key` with permissions `0600`; key contents are never copied into this repository or run logs.
- `GET /v1beta/models/gemini-3.8-flash`: HTTP 200; model exists for this project. Inference: HTTP 503/high demand via Interactions API; subsequent `generateContent` requests timed out. This is a capacity/availability observation, not an access denial.
- `gemini-3.5-flash-lite`: direct `generateContent` smoke request HTTP 200, output `OK`.
- `gemini-3.6-flash`: direct `generateContent` smoke request HTTP 200, output `OK`, `modelVersion=gemini-3.6-flash`.

## PC-01 preliminary run

Source: Spring Petclinic REST OpenAPI revision `e1987d2b4715b30f8b97050b3a399fdcadf92cb3`. Requirement: GET `/v2/owners` pagination, page ≥ 0, 1 ≤ size ≤ 100, optional defaults page=0/size=20, response 200 for valid and 400 for invalid parameters. Requests were sent directly to Google's `generateContent` API with no tools, search grounding, or OpenCode agent harness.

Raw request and response, including model version, generation settings and usage metadata: `pilot_results/20261113T023737Z/`.

| Condition | Generated cases | Input tokens | Output tokens | Elapsed seconds | Preliminary observation |
|---|---:|---:|---:|---:|---|
| B0 generic | 7 | 168 | 585 | 35.711 | Valid and invalid parameter examples; no technique-rule IDs. |
| B1 labelled single-technique | 10 | 178 | 850 | 4.456 | **Invalid comparator definition:** prompt asked for both EP and BVA. Exclude this pilot from inferential analysis. |
| I integrated instruction | 9 | 216 | 804 | 4.629 | Model emits EP/BVA rule IDs but does not define rules as separate checkable artifacts. |

## Protocol defects found in pilot

1. B1 contained **two techniques** (EP and BVA), contradicting the intended single-technique baseline. The script was corrected to request BVA only for the next exploratory run. Historical raw prompt remains unchanged in the saved JSON.
2. I emitted rule IDs such as `BVA-01` but did not publish rule definitions. A label is not traceability evidence. The next pilot asks for a `rule_basis` per test; a confirmatory integrated workflow will require independently inspectable rule artifacts.
3. B0/B1 were allowed to return `rule_id=null`; therefore raw self-reported rule-link completeness cannot be used as a fair outcome. Independent reviewers must map **all conditions** to the same frozen gold rules for comparable coverage. Explicit traceability and reviewer effort may be reported separately as intervention-specific outputs.
4. All three prompts were **single-call instructions**. They do not yet validate the proposed staged workflow (technique selection → rule derivation → reconciliation). Do not call this a pipeline experiment.
5. Test counts, token counts and times are unpaired descriptive facts from **one requirement and one run**, not performance claims. B0 latency includes possible load/cold-start effects; run order was not randomized.
6. No returned test was executed against Petclinic, no human adjudication was done, and no mutation analysis was run. HTTP 200/400 outcomes listed in the generated tests still require executable validation.

## Follow-up exploratory runs

- `pilot_results/20261113T023909Z/`: `gemini-3.6-flash` with corrected B1 and per-test `rule_basis`; B0 and B1 timed out at 90 seconds each; I returned eight tests after 83.572 seconds. These are availability failures, not zero-quality test suites.
- `pilot_results/20261113T143413Z/`: `gemini-3.5-flash-lite` answered B0 (six tests) and I (seven tests) in under four seconds each; B1 returned HTTP 503. B0 used wrong `requirement_id=REQ-01` in a visible test, illustrating need for schema validation.
- `pilot_results/20261113T143527Z/`: corrected B1 (`BVA` only) succeeded on a bounded second attempt after one HTTP 503; six tests. Its output must not be paired as a simultaneously randomized condition with the previous run.
- `pilot_results/20261113T143830Z/`: common `rule_ids` pilot: B0 and B1 returned structured tests; integrated rule-derivation stage received HTTP 503 twice and stopped. Network availability is not test quality.
- A subsequent `I`-only attempt returned a top-level list rather than the requested `{ "rules": [...] }` object and crashed before saving the response. This exposed a logging bug, now fixed: parser failures preserve raw API responses. The runner now uses a shared JSON Schema for test outputs and a separate JSON Schema for intermediate rules.
- `pilot_results/20261113T144214Z/`: schema-constrained two-call pilot on `gemini-3.5-flash-lite`. B0 returned **3 tests**, B1 **6 tests**, I **4 tests**. I stage 1 returned four rules and one transient HTTP 503 before success; I stage 2 linked all four tests to listed rules. **I omitted `size=101`**, despite the requirement's upper bound, while B1 included it. I also omitted the default-parameter test B0/B1 produced. I used 421 + 1,104 = **1,525 tokens** across both successful calls; B0 used 401, B1 610. I also incurred a failed HTTP 503 attempt and backoff; its stage-2 latency of 2.983 seconds is **not** total workflow latency. These are one-run pilot observations, not effect estimates. DTT and STT were not selected for this pagination requirement, appropriately avoiding invented state behaviour. A later API-level smoke check on the pinned Petclinic revision found specification–implementation disagreement: valid inputs returned 200, but `page=-1`, `size=0`, and `size=101` returned **500 rather than the OpenAPI's 400**. See `Benchmark_Candidate_Petclinic.md`. This does not make model-generated expected 400 invalid against the written specification; it blocks naïve mutation scoring on the unmodified system.

## Corrected schema-constrained staged I rerun — 2026-11-15

Artifact: `pilot_results/20261115T053602Z/`; model version `gemini-3.5-flash-lite`; no retry/error in this run.

- Stage 1 generated five candidate rules, 178 prompt tokens + 400 output tokens.
- Stage 2 generated four tests, 524 prompt tokens + 756 output tokens.
- Total for I: **1,858 tokens** across two successful requests, excluding retries from other runs.
- JSON Schema enforced object/list shapes and `requirement_id=PC-01`; all generated links resolved to one of the stage-1 rule IDs.
- Rule derivation was still coarse: one broad invalid-parameter rule merged distinct page/size invalid classes; BVA size rule listed 1 and 100 together rather than atomic boundaries.
- Test generation missed `size=101` and omitted the optional-parameter default test. Thus rule-linked output was not complete against `Gold_Rules_PC01_Development.md`.
- Stage 2 elapsed 2.879 s; this omits stage 1 latency. Combined successful-call time was 4.550 s, before any failed retry/wait. Compare total workflow latency, not stage 2 alone.

**Pilot lesson:** The staged workflow can improve explicit rule linkage yet still lose coverage during reconciliation. Do not claim integrated prompting is better. Freeze an independent **atomic** gold-rule set on unseen requirements before confirmatory runs; PC-01 has already influenced prompt design and must be excluded from them.

## Next gate

Inspect the staged pilot; freeze a shared gold-rule rubric, machine-check output format, and independent reviewer protocol before running a multi-requirement experiment. A second reviewer and multiple subject systems remain necessary for stronger validity/generalization claims.
