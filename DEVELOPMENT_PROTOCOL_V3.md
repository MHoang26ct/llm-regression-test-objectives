# V3 development pilot protocol

Frozen for first pilot generation: 2026-11-27. This is a development protocol,
not a preregistration or a claim that the main protocol is already frozen.

## Question and scope

Compare direct JUnit generation (B2) against an explicit objective catalog followed
by JUnit generation (I), using the same fixed focal class and total per-job budget.
The task is historical regression detection with known focal classes, not fault
localization or unknown-bug discovery.

## Data and selection

- Defects4J commit `8c16da8230843cdc918eaf4ddb449637f02b83c6`.
- Java 11.0.33.1, timezone `America/Los_Angeles`.
- Active bugs only; exactly one modified production class; complete focal source
  at most 40,000 characters after removing its opening license comment only.
- Order candidates by SHA-256 of
  `v3-defects4j-selection-20261127/<project>/<bug ID>`.
- Require checkout/build and **every** official triggering test to pass fixed and
  fail buggy. Record every inspected exclusion in preflight results.
- Development: first three eligible Lang bugs: Lang-64, Lang-17 and Lang-54.
  Exclude their focal classes entirely from main, including other bug IDs.
- Two repetitions per bug and both conditions: 12 scheduled jobs, nominally 18
  generation calls. Preserve every scheduled job regardless of delivery status.
- Bug IDs, trigger tests, patches, history, buggy source and evaluation outcomes
  are absent from generation prompts. The model has no browsing/tools access.
- The positive harness control uses the maintainer's Lang-17 trigger; it is kept
  outside generation prompts and all LLM result denominators.

## Generation and budget

- Model: `gemini-3.1-flash-lite`, temperature 0.7, minimal thinking. Record the
  returned model version. No fallback model, repair or quality-based retry.
- Equal cap: **60,000 cost units per job**, where one input token costs one unit
  and each generated or thinking token costs six units. I includes both input
  contexts, the catalog, and its final suite. Limit catalog output to 1,200 tokens.
- This equals USD 0.015 at the published standard text rates of USD 0.25 and
  USD 1.50 per million input/output tokens, checked 2026-11-27 at
  <https://ai.google.dev/gemini-api/docs/pricing>. Report this as a standard-price
  equivalent, not an invoice or evidence that billing is enabled.
- Query `countTokens` with the full generation request before each stage; allow
  a 256-token input safety reserve when allocating the remaining output limit.
  Verify actual usage, including thinking tokens, after each response.
- Fresh V3 global ceilings: 450 generation attempts and 20,000,000 reserved cost
  units (USD 5 standard-price equivalent). These are conservative execution limits
  selected under the user's request to conduct V3, not a quoted numeric allowance
  or remaining V2/provider quota. No billing settings are changed.
- Global reservations consume worst-case stage units, including crashes and
  failed attempts. Explicit HTTP quota/config rejections consume zero per-job
  token units; unknown server consumption consumes its full stage reservation.
- At most two transport retries per stage for transient statuses, common policy;
  6.5 seconds between generation requests, bounded 15/30-second retry delays,
  maximum 120 seconds per request and 360 seconds generation time per job.
- Up to 12 JUnit methods per suite for both conditions. Save raw response, prompt,
  request configuration, returned source, usage, failure status and latency.
- Pair the conditions within bug/repetition; deterministic hash order randomizes
  pair order and condition order. Do not rerun failed or low-quality generations.

## Execution and classification

- No test source, assertions or inputs are edited after generation.
- Compile separately against each revision with Java 11 and annotation processing
  disabled. Runtime includes production classes, production libraries, JUnit and
  this suite; maintainer test classes are absent.
- Execute each revision in three fresh JVMs, 30 seconds and 512 MiB per JVM.
  Require nonzero executed test count, all fixed runs passing, and identical
  buggy failure signatures (test/exception/message) across all three runs.
- Build, API, parse, transfer, runtime, fixed-failing and flaky cases remain
  separate failure categories. No environment/compilation error counts as detection.
- Stable differences are **candidate detections** until a recorded relevance
  audit connects their failing behavior to the historical repair. This automated
  assistant audit is not independent human adjudication; disclose its limits.
- macOS native confinement denies network, shell execution, user-home/other
  temporary data reads, and writes outside the current evaluation job. Environment
  variables are replaced with a minimal nonsecret set. This is not VM isolation.
- Branch coverage: one additional, separate fixed JVM with JaCoCo 0.8.13,
  measured only for suites stable on fixed. Denominator is the focal class and
  nested classes. Instrumentation failure does not change the primary endpoint.
- Development outcomes are for pipeline feasibility and prospective design
  simulation. No superiority/equivalence claim is based on this pilot.

## Main-run decision

Use the pilot and sensitivity simulation to determine feasible independent bug
count/repetitions. Aim for 90% planning power in explicitly stated scenarios;
report shortfall. A budget-limited main study may be inconclusive. Freeze its
manifest, schedule, practical margin, estimator, interval, code hashes and stopping
rule **before** main generation. Do not use main outcomes to tune prompts or add
samples. Coverage and optional mutation/incremental-suite analyses cannot replace
the historical-detection primary endpoint.
