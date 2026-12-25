# V2 engineering QA and evidence boundaries

## Verified before main-run launch

- 31 Python test methods passed, including negative evaluator cases, durable global
  request cap, retry logs, circuit breakers, finite JSON parsing, and exact-ratio analysis.
- 63 hand-authored calibration records executed against all 12 Java subjects and
  matched their declared observations without input/oracle repair.
- The same controls were translated into fixed JUnit assertions and passed Maven.
  They are calibration data, never experimental model output.
- A separate PIT calibration generated 216 mutant rows with 216 unique identities.
  Its kills are NOT experimental results and must not enter the paper's efficacy tables.
- 3.1 model pilot generated seven usable suites, 35 tests; all 35 executed and matched
  original Java. The eighth suite failed the explicit evidence-string gate. All pilot
  data stay outside the main-run dataset.
- All 14 legacy source files still match their preservation SHA-256 manifest.
- Legacy raw counts independently recomputed as 43 B0 + 34 B1 + 71 I = **148**.
  An intermediate review draft's 162 was corrected; it was not accepted on reviewer authority.

## Main-run design lock

Main run `experiment_results_v2/main_31_v2_01` uses model 3.1 Flash-Lite,
12 authored units, four conditions, five repetitions, shuffled schedule seed
20261119, and one allowed retry per stage. At launch, 86 of 400 authorized request
reservations had been consumed by discovery, probes, and excluded pilot runs.
The main local ceiling is the remaining 314, never 400 fresh requests.

Generation prompts, evaluator, schemas, source files and protocol are snapshot/hash
recorded before requests. The ledger is shared across all runs and must not be reset.
All model failures and wrong or unsupported oracles remain visible. No favorable
rerun replacement, fabricated result, or old coverage reuse is permitted.

## Downstream harness correction

PIT plugin descriptor inspection showed that the Maven user property is
`reportsDirectory`, not `reportDir`. A calibration caught the ignored directory flag.
The downstream harness was corrected to preserve separate condition XML reports.
This changes report placement, not generation, eligibility, mutators, or score policy.
Mutation manifests record both actual harness SHA-256 and the earlier generation
snapshot's harness SHA-256. The source snapshot is not rewritten to conceal the fix.

A second calibration across midnight exposed one wall-clock-sensitive mutant in
`PetAgeValidator.validateBirthDate`, line 13, NegateConditionalsMutator index 16.
It changes the explicit-reference-date guard so `LocalDate.now()` is used. The same
fixture suite produced 182 then 183 kills, with exactly that mutant changing status;
the 216 identity sets matched. Raw results remain untouched. Before main PIT outcomes,
a uniform labeled sensitivity subset excludes that single branch for all conditions,
alongside the full raw 216-mutant results. This is not an equivalent-mutant adjudication
or an outcome-dependent filter. Original-program behavior still uses the explicit date.
No generation prompt, primary coverage metric, or subject source was changed.

## Completed main-run processing

- Main schedule ended with 219/240 schema-valid jobs; failures and one interrupted call remain explicit. Total global reservations 387/400.
- 1,179 returned tests executed on Java without repair; 1,128 matched Java observations. No requirement-model-valid test disagreed with Java in the verification pass.
- PIT completed for all four conditions on identical 216-mutant sets. B2 killed 180, I 177, B1 168, B0 162. The uniform clock-stable subset contains 215 identities.
- Primary I-minus-B2 paired-unit difference is +6.49 percentage points, exploratory 95% interval [-4.76, +19.83]. This does not establish superiority.
- All 10 deterministic submission checks passed in the run's verification.json. All 34 local test methods passed.
- Main-run paper regenerated as a five-page IEEEtran PDF, all five rendered pages inspected. No overfull hbox/vbox remains; only underfull spacing warnings. Tables and chart are readable, though several two-column tables float later than first discussion.
- Human-review packet has 60 masked records with BLANK annotation fields. No independent labels are invented.

## Still not established

- Completed independent human adjudication. The masked packet generator leaves labels blank.
- A held-out or representative industrial benchmark, multi-model generalization, or causal
  staging/reconciliation attribution.
- Full-text methodology of the inaccessible closest comparator, as listed in the literature audit.
- Public archival deposit or complete synchronization of old D1-D10 bundles.
- Final paper readiness until actual main-run analysis, generated-suite PIT, source/data
  consistency checks and final page-by-page PDF QA complete.
