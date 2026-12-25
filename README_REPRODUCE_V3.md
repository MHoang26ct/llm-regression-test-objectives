# Reproducing the V3 study

This directory contains a separate Defects4J experiment. V2 and the synthetic
MTD-12 study are prior exploratory work and are never combined with V3.
The main protocol is `EXPERIMENT_PROTOCOL_V3.md`; the research question and
scope are recorded in `RESEARCH_DIRECTION_V3.md`.

## Evidence and entry points

- `experiment_results_v3/main/design_lock.json`: prospective local freeze,
  exact code hashes, sample size, numerical budget and source-family counts.
- `experiment_results_v3/main/manifest.json`: every selected bug, checkout
  revision, eligibility/trigger evidence, context transformation and hashes.
- `experiment_results_v3/main/schedule_lock.json`: all 240 jobs in their exact
  paired order. This file, not the number of successful suites, defines the
  operational denominator.
- `experiment_results_v3/main/contexts/`: complete focal classes after uniform
  comment removal; no repair-location selection.
- `experiment_results_v3/main/locked_code/`: exact implementation used for main.
- `experiment_results_v3/main/jobs/`: prompts, token counts, raw responses,
  generated suites, compile/run logs and separate coverage results.
- `experiment_results_v3/request_budget.json`: cumulative V3 reservation ledger.
  A reservation is a ceiling, not observed usage or a provider invoice.
- `experiment_results_v3/development/`: pilot, including the unreplaced
  interrupted sample. It is excluded from the main estimator.
- `experiment_results_v3/harness_validation/summary.json`: measurement controls.
- `experiment_results_v3/verification/pre_main_tests.json`: pre-main tests.
- `experiment_results_v3/planning/power_simulations.json`: prospective design
  simulations, including the failure to meet the original 90% power target.
- `LITERATURE_VERIFICATION_V3.md`: inspected sources and boundaries on claims.
- `SUPPLEMENT_V3.md/.pdf`: extended selection, measurement, budget and inference
  methods. `MANUSCRIPT_EVIDENCE_V3.md` maps claims and terminology.
- `QA_V3.md` and `experiment_results_v3/verification/final_verification.json`:
  final scientific/numerical and rendered-document checks.
- `ARTIFACTS_V3_SHA256.json`: final local checksum inventory, created after QA.

## Environment

The recorded execution uses macOS, Python 3, Java 11.0.33.1, Perl/Ant prerequisites
required by Defects4J, timezone `America/Los_Angeles`, JUnit 4.12/Hamcrest 1.3,
and JaCoCo 0.8.13. Defects4J is pinned to commit
`8c16da8230843cdc918eaf4ddb449637f02b83c6`.
Exact environment records are under `experiment_results_v3/environment/`.

`.tools` and `.work_v3` are local symlinks to paths without spaces. Defects4J
upstream commands must receive the resolved paths. These directories contain
downloaded dependencies and built checkouts and are not portable source code.
Provision them locally, run the official Defects4J initialization, verify Java
and JaCoCo artifacts, and adapt the `JAVA_HOME` constant in a **new study copy**
if necessary. Never alter the archived main implementation to disguise a change
of environment. The native confinement uses `/usr/bin/sandbox-exec`; the runner
fails closed when that mechanism is unavailable. It is not a Linux/Windows
container implementation or a complete virtual machine.

## Recheck the existing evidence without paid requests

From the project directory:

```sh
python3 -m unittest -v test_v3 test_stats_v3
python3 prepare_audit_v3.py
python3 analyze_results_v3.py --phase main --bootstrap-draws 20000
python3 supplement_v3.py
NATURE_FIGURE_SCRIPTS=/path/to/nature-figure/scripts python3 figure_v3.py
python3 write_manuscript_v3.py
python3 export_v3.py
python3 verify_manuscript_v3.py
python3 seal_artifacts_v3.py
```

Analysis requires a final record for every scheduled job and a relevance decision
for every candidate before its report can be described as complete. The evidence
collector never assigns decisions. The audit discloses an automated assistant
review with condition labels potentially visible, not independent human review.
The supplementary script provides audit sensitivity bounds and integrity checks
without changing the prospectively frozen primary analysis.

The audit-evidence collector uses original checkouts when available and the
retained `main/audit_sources/` cache otherwise. That cache was restored after
temporary checkout files disappeared, using the exact upstream fixed commits
and pinned Defects4J source patches. Every restored source matched both its
preflight and generation-context hashes; source/repair hashes for the five
earlier reviews also matched. The provenance file records URLs, checksums,
decoding and patch application. This restored review material only; it did not
rerun tests, revise outcomes or change eligibility. If both checkouts and cache
are absent, inspect the retained `audit_evidence/` directly or explicitly run
`python3 restore_audit_sources_v3.py` to retrieve the pinned public sources.
`record_relevance_review_v3.py` preserves fourteen specific assistant decisions;
it records a completed unblinded review and is not a general relevance classifier.
Reanalysis of saved outcomes does not require model access. The primary analysis
uses the Python standard library. Install the optional presentation/PDF packages
with `python3 -m pip install -r requirements_v3.txt` in a project environment.
`NATURE_FIGURE_SCRIPTS` points to the installed `nature-figure` audit helpers;
the provided final figure and its source CSV can be inspected without redrawing.
Rendered figure QA uses `validate_figure.py`, `audit_pdf_text.py --min-pt 5`,
and `audit_figure_collisions.py` from those helpers. The single-panel alignment
check records not applicable. These presentation dependencies do not change
the locked experimental runner or estimator.

The extended-methods PDF was rendered with:

```sh
pandoc SUPPLEMENT_V3.md --standalone --pdf-engine=tectonic \
  -V geometry:margin=1in -V fontsize=10pt -o SUPPLEMENT_V3.pdf
```

The optional post-freeze compiler check compiled all sixty raw/sanitized context
pairs. Fifty-three had identical classfile bytes; seven differed in
Javadoc-derived `Deprecated` metadata while the disassembled code, declarations
and constants agreed. Both the exact-byte comparison and normalized diagnostic
explanation are retained under `verification/context_bytecode/`. This check
requires built production dependencies/checkouts; a copied artifact can inspect
the retained diagnostic logs directly. It is not formal semantic equivalence.
Do not run `verify_contexts_v3.py` or `inspect_context_metadata_v3.py` unless those
dependencies have been restored. The saved diagnostic records suffice for the
manuscript verifier; the final continuation did not repeat compiler experiments.

`export_v3.py` imports the existing IEEE renderer read-only and writes only the
V3 `.tex/.pdf`. Pandoc and Tectonic are required. Author details have not been
provided; the PDF therefore uses the renderer's anonymous-author label. No
author identity, affiliation, funding or competing-interest declaration is
invented. Human authors must verify these before submission.

## Rerun generation only as a new study

The following describes the executed sequence; it is **not** an instruction to
overwrite the existing main run. Reuse the locked raw evidence for deterministic
analysis. A new model run is stochastic, may incur charges, and must use a new
results directory and a fresh authorization/cap rather than resetting a ledger.

```sh
python3 validate_harness_v3.py
python3 screen_v3.py --per-project 20
python3 simulate_design_v3.py --draws 1000
python3 freeze_main_v3.py
python3 -u run_experiment_v3.py --phase main --repetitions 2 --execute --evaluate
```

The last command uses an existing Gemini key from
`~/.config/testing-paper/gemini.key`. Keep the file outside the repository; never
include its contents in logs or an artifact package. Model calls have no web,
repository-history or hidden-test tools. The main cap is 60,000 weighted token
units per job, including both stages of I; the fresh overall V3 cap is 450
generation attempts and 20,000,000 reserved units. These are operator-selected
limits under the experiment request, not a quoted provider quota. No billing
settings were changed. Standard-price equivalents are not actual charges.

No output-quality retry, suite repair, assertion deletion or replacement of an
uncertain interrupted sample is permitted. Preserve all transport/count/parse,
compile, fixed-failing, unstable, environment and no-detection outcomes. Existing
terminal records are skipped; a `started` record requires explicit recovery of
the retained attempt evidence, not blind regeneration. The pilot's earlier
comment policy differs from main and is fully disclosed in the amendment log.

## Interpretation

The target is known-class retrospective regression detection from fixed source.
The official triggers validate eligibility; their success is not evidence that
generated tests find unknown defects or beat human testers. Coverage is
conditional on available stable suites and is measured in a separate JVM.
Mutation and human-suite-union measurements are omitted unless an actual saved
execution establishes them. Public benchmark contamination remains possible.

The primary contrast is equal-project mean I minus B2, with repetitions averaged
inside each bug and source families resampled inside the three fixed projects.
Strong practical/equivalence conclusions require the independent-family
conservative bound as well as bootstrap intervals. Zero events and a collapsed
bootstrap never establish equivalence. The analyst-selected margin of five
percentage points is an operational planning threshold, not validated utility.
