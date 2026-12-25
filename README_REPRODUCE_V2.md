# Reproduce v2

## Status

The legacy 20261115 coverage is invalid and must not be reused as efficacy evidence.
Legacy JSON/CSV are preserved and SHA-256 indexed. The manuscript currently describes
the retrospective audit, not a completed confirmatory v2 evaluation. Existing
`Full_Course_Deliverables_D1_D10.*` and old DOCX bundles are not automatically updated
by the v2 experiment and should not be mistaken for a synchronized new submission.

## Local verification (no model calls)

```sh
python3 -m unittest test_evaluate_v2 test_runner_v2 test_execution_v2
python3 export_ieee.py --selfcheck
python3 export_ieee.py
tectonic manuscript_draft.tex --keep-logs
```

Java integration requires JDK and Maven. Maven may download dependencies if not cached.
Python code otherwise uses the standard library. The typed schemas are in
`benchmark/contracts_v2.json`; `evaluate_v2.interface_notes` defines shared executable
adapter conventions, including limitations where prose and Java disagree. These
conventions narrow a synthetic benchmark, not a live Petclinic API.

`test_execution_v2.py` exercises 63 hand-authored calibration records through real
Java subjects. These are evaluator/bridge controls, **not LLM-generated results**.

## Experiment

Read `EXPERIMENT_PROTOCOL_V2.md` first. A dry-run never reads the API key:

```sh
python3 run_experiment_v2.py --model gemini-3.1-flash-lite --repeats 5 --output experiment_results_v2/main_plan
```

Execution requires `--execute`, an explicit per-run `--max-calls`, and the existing
key file `~/.config/testing-paper/gemini.key`. Never paste or commit the key.
The persistent `experiment_results_v2/request_budget.json` is locked for each request
reservation and enforces **400 total reservations**, including retries and pilot.
Do not delete/reset that ledger to bypass authorization. An interrupted reservation
is conservatively counted. Run folders are new-only and never overwrite prior runs.

Every attempt stores the prompt, schema, full response body, timestamps, usage when
returned, error class and retry decision. Key strings are redacted. Missing usage is
not zero. A circuit breaker halts requests after six consecutive service errors.
Service failures have missing quality, not zero coverage. All job statuses are kept.

## Analysis and actual execution

```sh
python3 analyze_results_v2.py experiment_results_v2/RUN --output experiment_results_v2/RUN/analysis.json
python3 execute_tests_v2.py --run experiment_results_v2/RUN --output experiment_results_v2/RUN/execution.json
python3 mutation_v2.py experiment_results_v2/RUN --output experiment_results_v2/RUN/mutation --execute
python3 prepare_review_v2.py experiment_results_v2/RUN --output experiment_results_v2/RUN/human_review
```

Or run `python3 process_run_v2.py experiment_results_v2/RUN --mutation --human-review`.
Inspect a partial mutation directory before retrying; it is not blindly overwritten.
The selected main-run model is `gemini-3.1-flash-lite` after direct service checks.
Discovery listings alone do not establish generation availability: the attempted
2.5 model returned 404 despite being listed. All such failures remain preserved.

`execute_generated_suite` in `execute_tests_v2.py` executes the exact v2 wire format.
It never repairs missing input/oracle values and records mismatch separately from
execution failure. R01-R03 status is a Java success/exception adapter, not HTTP.
ATM's daily limit is read by a test-only reflection observer, never inferred from
the model oracle. Other fields use public return values/getters.

PIT runs in an isolated project copy with **only generated eligible tests**, not
handwritten benchmark tests. Eligibility requires a requirement-model-valid oracle
and passing original-program Java execution. Reports pool repetitions per condition;
they are not replicate-level mutation effects. Identity sets must match before
comparing scores. Non-killed mutant statuses remain explicit. Equivalent mutants
are not manually adjudicated. Calibration PIT scores are not experiment results.

`prepare_review_v2.py` includes invalid tests in sampling, removes method-identifying
rule artifacts, and leaves annotations blank. Keep `PRIVATE_condition_key.json`
away from human annotators. It is **not** evidence of completed independent review.

## Remaining evidence gates

- Stable service availability and a complete, version-locked repeated run.
- Independent human assessment of a masked sample and ambiguous contracts.
- Closest competitor full text still unavailable where noted in
  `LITERATURE_VERIFICATION_V2.md`; no first/only claims.
- All new results linked to a run manifest; final paper tables generated from them.
- PDF page-by-page QA and synchronized submission formats.

Do not replace absent evidence with synthetic outputs, imputed wins or old coverage.
