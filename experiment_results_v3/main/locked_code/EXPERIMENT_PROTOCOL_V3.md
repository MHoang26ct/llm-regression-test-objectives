# V3 main experiment protocol

Written before main generation on 2026-11-27. Local prospective lock, not public
preregistration. `experiment_results_v3/main/design_lock.json` records the actual
freeze time, hashes, selected IDs and numerical schedule. No main result exists
when this protocol is written.

## 1. Question, estimand and conditions

Does an explicit test-objective catalog improve historical regression detection
over direct JUnit generation under the same total standard-price-equivalent cap?
B2 generates one suite directly; I first generates at most12 objective records
(ID, goal, inputs, oracle), then generates one suite from that catalog. Both use
the same model/configuration, focal source, scaffold, suite limit and cap. There
is no repair, coverage feedback, browsing, existing-test retrieval or fallback.

The primary operational endpoint is delivery of a stable historical detection by
one scheduled bug × repetition × condition job. A generated suite must compile
on both revisions, pass three fresh fixed JVMs and fail three fresh buggy JVMs
with identical failure signatures; an audit must link that behavior to the repair.
Infrastructure errors, timeouts and uncompilable transfers are not detections.
This is known-class retrospective regression testing, not unknown-bug discovery.

## 2. Data, holdout and context

- Pin Defects4J `8c16da8230843cdc918eaf4ddb449637f02b83c6`, Java11.0.33.1 and
  timezone `America/Los_Angeles`. Reproduce all official triggers before generation.
- Active bugs only; exactly one modified production class; complete raw focal
  source at most40,000 characters after opening license removal. No outcome-based
  eligibility. Exclusions and interrupted preflights are retained.
- Development was Lang-64/17/54, each with2 repetitions and both arms. Exclude
  their source families from main, including `lang`/`lang3` and `math`/`math3`
  package migrations. Development results are never pooled with main.
- For each of Lang,Math,Cli take the first20 eligible bugs in SHA256 order of
  `v3-defects4j-selection-20261127/<project>/<ID>`, after holdout exclusions.
  Main target:60 bugs,2 repetitions,240 jobs,360 nominal generation calls.
  IDs and all95 screened eligibility records are provided by the freeze manifest;
  the final screened count may increase under the pre-main source-family exclusion.
- Focal class is selected from official modified-class metadata. Do not expose
  modified methods/lines, patches, buggy source, trigger tests, issue descriptions,
  bug IDs, test oracles, histories or previous detections to the model.
- Remove ALL comments from the focal source uniformly, preserving strings,
  characters, declarations and executable tokens; remove empty lines. This hides
  source-embedded tracker IDs and explicit repair markers without selecting edited
  lines. Both arms receive the same transformed complete class, with no additional
  dependency source or separate API docs. Record original and transformed hashes.
- Public benchmark contamination cannot be excluded. No claim of an uncontaminated
  holdout or generalization to unseen Java projects is supported.

## 3. Model, common budget and execution

Use `gemini-3.1-flash-lite`, temperature.7, minimal thinking, no tools, structured
JSON. Preserve returned version metadata. At most12 JUnit methods per suite.
Budget per job is60,000 units = input tokens +6×(generated+thinking tokens), including
both I stages and re-supplied context. At verified standard prices .25/1.50USD per
million text tokens, this is .015USD equivalent/job. Report equivalent cost, not
an invoice. No billing setting is changed. Implicit caching discounts, if any,
are not claimed in this standard-price accounting.

Count full-request input tokens before each stage, reserve256 additional prompt
tokens, then allocate output from the remaining aggregate cap. I planning output
is capped at1200 tokens. Verify actual token use and report any cap violation.
Every raw response is retained, including parse/structure failures. No semantic
repair, test removal, assertion edit or quality-based regeneration is permitted.

At most2 transport retries per stage for transient failures. Generation calls
are serial and at least6.5s apart. Request timeout120s; generation budget360s/job.
Count-token failures are retained without a generation request. Six consecutive
transient generation failures open a circuit; configurationHTTP400/401/403/404
opens it immediately. Subsequent scheduled jobs remain recorded as undelivered.
Unknown request consumption charges its full reservation; explicit quota/config
HTTP rejection consumes no per-job token units. Global reservations are never
released. Fresh overall caps450 generation attempts and20,000,000 reserved units
(5USD equivalent), including probe/development/main/retries.

Compile unchanged suites separately with `javac -proc:none`, 60s/512MiB compiler
limit. Runtime classpath contains production classes/libraries, JUnit4.12/Hamcrest1.3,
the generated suite and the measurement runner. H classes are absent. Run each
revision in3 fresh JVMs, each30s/512MiB. Native macOS confinement and stripped
environment protect credentials and prohibit network/non-Java child execution.
Its system-runtime access is not a claim of complete VM isolation.

## 4. Schedule, stopping and missingness

Two conditions are paired within bug/repetition. Deterministic hash ordering
permutes bug/repetition pairs and condition order, with saved schedule. Run once
to completion or the declared global/resource/circuit limits. Do not add samples,
tune prompts, switch endpoint or inspect significance to decide when to stop.
Any interrupted uncertain request is never reissued to replace that sample.

Keep every scheduled job in the operational denominator. API, count, parse,
structure, compile-fixed/buggy, fixed-failing, flaky, timeout, transfer/environment,
stable-no-detection and detected outcomes are separate categories. Non-delivery
is zero delivery of detection, not an assertion about nonexistent tests' latent
quality. Report conditional quality among actual usable suites separately.

## 5. Relevance audit and uncertainty

Every stable candidate is reviewed against its failing assertion/exception,
trace, fixed/buggy focal source and repair. Record suite hash, repair hash,
failing behavior, connection to the modified behavior, decision and rationale.
Accept only directly attributable behavior; reject transfer/environment artifacts;
mark unresolved candidates uncertain. This is an automated assistant audit by
the implementation agent, not independent human adjudication. Condition labels
may be known and rule comments may disclose I; do not claim blinding. Report
candidate counts separately and sensitivity bounds assigning all uncertain
candidates to either arm. No candidate repair is allowed.

Let d_b be the average paired I−B2 delivery difference across2 repetitions for
bug b. Estimate the mean of within-project mean d_b, weighting the3 fixed projects
equally. Repetitions are not independent bugs. Normalize `lang3`→`lang` and
`math3`→`math` for source-family clusters; do not normalize `cli2`→`cli`.

Compute20,000 deterministic percentile bootstrap draws (seed20261127), sampling
whole source families within each fixed project, retaining all their bugs and
repetitions. Report95% and90% intervals; no bootstrap over the3 projects or claim
about a population of projects. With small or boundary samples these intervals
can under-cover or degenerate. Also compute an independent-family Hoeffding95%
bound: for each family g in project p, weight w_pg=n_pg/(3n_p), and half-width
sqrt(2 log(40) Σ w_pg²). Differences lie in[-1,1]. This bound assumes independent
families within the fixed strata and may be very conservative.

Operational margin δ=.05: one additional delivered detection per20 jobs is the
analyst-selected minimum effect to distinguish at this .015USD/job cap (20 jobs
have a .30USD cap). This is a transparent planning threshold, not a validated
stakeholder utility or a per-unique-bug cost estimate. Do not change it after main.

Practical superiority requires both95% lower bounds above+δ; inferiority requires
both95% upper bounds below−δ. A practical-equivalence statement requires bootstrap
90% AND conservative95% intervals entirely inside±δ. Otherwise report insufficient
precision, retaining point estimates and observed differences. A nonsignificant
contrast, zero-event pilot, or collapsed bootstrap does not establish equivalence.
There is one primary I−B2 contrast; secondary project/coverage/cost analyses are
descriptive/exploratory, with no uncorrected inferential claims.

## 6. Sample justification and scope of conclusions

Pilot:12 jobs, no detections, with one outer-harness interruption,4/6 stable fixed
suites per arm. It cannot estimate a binary detection variance/ICC reliably.
`planning/power_simulations.json` explores baseline.1/.3, differences0/.05/.15,
classICC.2/.6 and30–960 hypothetical bugs with1000 simulations/scenario. The
normal-cluster approximation can have .890–.946 power for any positive+15pp effect
at60 bugs/baseline.3, but only .570–.661 for exceeding+5pp; the conservative main
decision rule has0/1000 power in those60-bug scenarios. The90% target is NOT met.

Therefore main is a resource-limited, prospectively locked estimation and workflow
feasibility study. Its observed delivery/cost/failure evidence remains useful;
it cannot promise a decisive practical classification or a universal benefit.
The candidate pool, model and cap are fixed by feasible execution resources.
No post-hoc sample extension is allowed to chase a favorable result.

## 7. Secondary results and reporting

Measure focal+nested-class branch coverage on a separate JaCoCo.8.13 fixed run
for suites already stable on fixed; instrumentation failures and zero branch
denominators remain explicit. Report coverage availability and conditional mean,
not a synthetic quality score for absent suites. Save all counters/XML.

Report token usage including thinking, generation-attempt latency and observed
standard-price equivalent separately from conservative uncertain-call charges.
Generation-call latency excludes count-token and compilation/execution time;
wall timestamps remain available. H trigger tests validate environment and form
a descriptive benchmark reference. H's historical detection is built into
eligibility; no fair human-versus-LLM ranking or incremental historical-detection
claim follows. Mutation and H-union measurements are not primary and are omitted
if not actually performed, with this omission disclosed.

Write the paper from saved main evidence. Disclose limited projects/model,
class-size selection, fixed-code retrospective oracle, public contamination risk,
no repair/context retrieval, automated unblinded audit, finite repetitions,
conservative inference and all interruptions/deviations. Preserve V2 separately.
