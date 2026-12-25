# Supplementary methods and reporting record for V3

This supplement accompanies the separate V3 manuscript. Its authoritative
numerical source is the saved main-run analysis, not V2 or the development pilot.
The prospective local design freeze is dated 27 November 2026. It is not a public
preregistration.

## S1. Selection, holdout and context

The three fixed projects are Apache Commons Lang, Math and CLI. Active bugs at
Defects4J commit `8c16da8230843cdc918eaf4ddb449637f02b83c6` were ordered within
project by SHA256 of `v3-defects4j-selection-20261127/<project>/<ID>`. Screening
retained the first twenty eligible bugs per project. Eligibility required
exactly one modified production class, an entire focal source of at most 40,000
characters after removal of the opening license block, and successful
reproduction of every official trigger on both revisions: pass on fixed, fail
on buggy. The raw-size limit was applied before uniform comment removal.

The selected main bugs are:

| Project | Selected IDs, in eligibility order |
|---|---|
| Lang | 52, 65, 43, 22, 62, 32, 9, 46, 10, 53, 28, 4, 13, 44, 8, 55, 19, 63, 23, 49 |
| Math | 102, 33, 86, 58, 70, 42, 92, 36, 90, 74, 44, 88, 85, 97, 56, 78, 27, 9, 40, 104 |
| Cli | 7, 20, 3, 24, 1, 22, 39, 38, 18, 15, 4, 26, 19, 9, 28, 8, 37, 35, 5, 2 |

Screening considered 47 Lang candidates, 30 Math candidates and 21 Cli candidates,
including explicit development-family exclusions. Lang excluded 23 sources
above the size limit and four development-family cases. Math excluded five
multiple-modified-class cases and five over-limit sources. Cli excluded one
multiple-modified-class case. These 98 considered cases are the final manifest's
count; an earlier screening summary counted 95 before the package-family holdout
was tightened. The final selection and code were frozen before main generation.

Development used Lang-64, Lang-17 and Lang-54, with two repetitions per arm.
Their entire focal source families were excluded from main, including the
`lang`/`lang3` and `math`/`math3` package migrations. The main set contains 14,
18 and 11 source families in Lang, Math and Cli, respectively. This is 43
families within three fixed projects, not 240 independent bugs or 43 projects.
Distinct families in the same library may still be dependent.

The model received the complete fixed focal class with every comment removed
uniformly and empty lines removed, plus class/package identification and a
common Java/JUnit scaffold description. The transformed contexts ranged from
689 to 23,025 characters. The sanitizer preserves string and character literals
and executable/declaration tokens; it does not selectively remove patched
lines. Each transformed context has a saved SHA256 hash. No additional dependency
source, separate API documentation, existing test, trigger, patch, buggy source,
issue text, bug identifier or history was supplied to the model.

The comment policy was amended before main because source comments included
tracker IDs and explicit repair markers. Development used the earlier comment
policy, so its detection rate is not treated as an unbiased calibration of the
main event rate. This information-flow check does not establish that the public
benchmark was absent from model training.

A post-freeze compiler diagnostic compared each raw and sanitized focal class
using identical Java 11 options with debug metadata disabled. All sixty compiled
in both forms. Fifty-three produced byte-identical classfile sets; seven lost
Javadoc-derived `Deprecated` attributes. Their `javap` declarations, instructions
and constants matched after constant-pool reference normalization. Verbose views
also matched after declared metadata/header normalization. The exact-byte
differences and raw diagnostics are retained. This is a diagnostic agreement,
not a formal proof of semantic equivalence, and it did not change eligibility,
prompts, generated tests or the original production classes used for evaluation.

## S2. Prompts and generation accounting

B2 has one code-generation stage. I has a planning stage returning one to twelve
records, each containing an ID, goal, concrete inputs and oracle, followed by a
code-generation stage that receives the catalog and the same focal source.
Both prompts request equivalence partitions, boundary values, decision
combinations and state transitions where applicable. The experiment compares
the two workflows as implemented; it does not isolate the causal contribution
of the catalog from the second call or repeated context.

The fixed generation settings are `gemini-3.1-flash-lite`, temperature 0.7,
minimal thinking and structured JSON. Code is requested as one self-contained
JUnit 4 class named `GeneratedRegressionTest`, with at most twelve test methods.
Planning IDs must have the form R1/R2/etc. Schema validation rejects missing or
empty plan fields, duplicate IDs and malformed IDs. Code JSON must contain
exactly `java_source`. The evaluator checks package and class identity before
compilation. Rule-ID comment adherence and test-annotation counts are assessed
descriptively after the run; there is no post-hoc filtering, test repair or
quality-based replacement. A lexical annotation count is not a Java-AST proof
that every requested objective was implemented.

The common per-job cap is 60,000 units, where one input token costs one unit and
one output or thinking token costs six units. At the locked standard text rates
of USD 0.25 and USD 1.50 per million tokens, this is USD 0.015 equivalent. Both
stages of I, including repeated source context, consume the same aggregate cap.
The implementation first counts the full request's prompt tokens and reserves
256 additional prompt tokens. Planning output is capped at 1,200 tokens;
available code-output tokens are computed from the remaining aggregate units.

Each stage permits at most two retries for transient transport/service failures.
Generation requests are serial and separated by at least 6.5 seconds. Stage
requests have a 120-second timeout and each job has a 360-second generation
deadline. Six consecutive transient generation failures open a circuit;
HTTP 400/401/403/404 opens it immediately. Count-token failures do not create
a generation request. Explicit configuration/quota rejections consume no
per-job tokens, but their global reservation remains consumed. Unknown request
consumption is charged at the reserved maximum. No reservation is released.

The fresh V3 global caps are 450 generation attempts and 20,000,000 reserved
units, including probing, development, main and retries. These are conservative
operator-selected execution limits under the user's experiment request, not a
provider quota, an invoice, a previously unused V2 allowance or a user-quoted
dollar authorization. The provider's actual cached/free/billed usage was not
measured. Raw responses, token usage, returned model versions and timestamps
remain available even when parsing or compilation fails.

## S3. Execution endpoint and measurement controls

Suites are compiled without edits against fixed and buggy production revisions
separately, using `javac -proc:none`, a 60-second compiler timeout and a 512 MiB
heap. The runtime classpath contains production output/dependencies, JUnit
4.12/Hamcrest 1.3, the unchanged generated suite and a measurement runner.
Maintainer test output and test-source directories are excluded. Passing
maintainer triggers in preflight does not put them into generated-test runtime.

Each revision runs in three fresh JVMs with 30-second timeouts and 512 MiB heaps.
An accepted candidate requires a nonempty suite, stable executed-test counts,
all three fixed runs passing, all three buggy runs failing with identical
test/exception/message signatures, no linkage/initialization/environment error,
and a recorded connection between the failure and the focal repair. A timeout,
runtime crash, incompatible API, empty suite or intermittent failure is not a
detection. A failing assertion on fixed is never repaired away.

Native macOS confinement denies network access, non-Java child execution,
user-home and unrelated temporary-data reads, and writes outside the evaluation
job. A stripped environment provides Java, locale, timezone and job-local
HOME/TMPDIR. System-runtime access remains necessary. This is process
confinement, not a complete virtual machine or a portable container. The key
is stored outside the project and is not available to generated-test processes.

Before model experimentation, five measurement controls passed: a real Lang-17
trigger, a stable negative suite, an incorrect fixed oracle, an uncompilable
suite and a denied credential read. The trigger passed all three fixed runs and
failed all three buggy runs. Trigger/negative coverage checks reproduced six
covered of twelve focal branches. The pre-main endpoint/statistical suite ran
22 tests with zero failures or errors. A prior in-memory classifier fault
injection caused the expected test failure; it did not modify the main runner.

JaCoCo 0.8.13 measures branch coverage in a separate fourth fixed JVM for eligible
stable suites. Instrumentation never enters the primary endpoint. Scope is the
focal class and its nested classes. Report failures and zero-branch denominators
remain explicit, and conditional coverage means use only observed nonzero
denominators. A suite that passes fixed but cannot compile on buggy can lack
coverage because the evaluator exits at transfer failure; availability is
therefore reported rather than assumed complete.

## S4. Relevance audit and inference

The implementation assistant reviews candidates without editing them, using
the failing assertion/exception and trace, fixed source and complete focal
repair diff. Each decision records suite, fixed/buggy source and repair hashes,
the observed behavior, a relevance rationale, and accept/reject/uncertain.
Condition labels can be visible; this is an automated, unblinded audit by the
implementation agent. No independent human adjudication or inter-rater agreement
is claimed. Uncertain candidates receive zero in the primary delivered-detection
endpoint and enter both arm-favouring sensitivity assignments in the supplement.

Let $Y_{brc}$ denote delivery of an audited detection for bug $b$, repetition $r$ and
condition $c$. Within each bug, average $Y_{brI}-Y_{brB2}$ over the two repetitions.
Within each project, average those bug differences; the overall estimate is
the arithmetic mean of the three project means. All scheduled jobs remain in
the denominator. An undelivered suite represents failure to deliver a detection,
not a claim that the latent quality of an unobserved test is zero.

The primary percentile bootstrap uses 20,000 draws, seed 20261127, resampling
entire source families within each fixed project and retaining every bug and
repetition in a sampled family. Each draw recomputes the bug-weighted project
means and equal-project contrast. It does not resample three projects to imply
a population of projects. The 95% and 90% intervals are both retained. Sparse
or boundary observations can produce degenerate or under-covering intervals.

The conservative guard treats family contributions as independent bounded
variables. For family $g$ with $n_{pg}$ bugs in project $p$ of $n_p$ selected bugs, use
weight $w_{pg}=n_{pg}/(3n_p)$ and radius
$\sqrt{2\log(40)\sum_{p,g}w_{pg}^2}$. Clip the estimate plus/minus this radius to
$[-1,1]$. This is a 95% bound only under its independent-family assumption;
it does not fix residual library-level dependence. Repeated samples cannot
increase the family count.

Practical superiority requires both 95% lower bounds above +0.05, inferiority
requires both upper bounds below −0.05, and equivalence requires the bootstrap
90% interval and conservative 95% bound entirely inside ±0.05. Otherwise the
declared conclusion is insufficient precision. The margin corresponds to one
additional delivered detection per twenty jobs at a USD 0.30 aggregate cap.
It is analyst-selected, not a validated stakeholder utility or a cost per
unique bug. There is one primary contrast; project, coverage, failure and cost
analyses are descriptive. No uncorrected family of confirmatory subgroup tests
or post-hoc stopping rule is used.

## S5. Sample justification and pilot separation

The twelve-job development pilot produced no candidate detections, with four
of six stable fixed-pass suites in each arm. One B2 job was interrupted by an
outer harness timeout; its uncertain request was conservatively charged and
never replaced. Its zero-event rate cannot establish equivalence or reliably
estimate binary-event variance or a family intraclass correlation.

Prospective simulations considered baselines 0.1/0.3, differences 0/0.05/0.15,
latent class ICC parameters 0.2/0.6, 30–960 hypothetical bugs, two repetitions and two bugs per
family, with 1,000 simulated studies per scenario. Families shared beta-distributed
propensities; project baseline offsets were −0.05/0/+0.05 and paired outcomes
shared a uniform variate with probability 0.5. At sixty bugs, baseline 0.3
and a +0.15 difference, a normal-cluster approximation yielded 0.890–0.946 power
for a positive difference but only 0.570–0.661 for exceeding +0.05. The
conservative main decision rule had zero successes in 1,000 simulated studies
in these sixty-bug scenarios. These assumptions are sensitivity scenarios, not
empirical estimates learned from the pilot. The original 90% target was not met.
Main therefore has a resource-based estimation/feasibility justification.

## S6. Availability, AI use and submission boundary

The reproduction README maps every claim to locked data, code and raw outcomes.
The source, sanitized contexts, prompts, raw model outputs, unchanged suites,
compile/run/coverage logs, audit and analyses are available in the local artifact
bundle. No public repository deposit, artifact upload or archival DOI is claimed.
Third-party full texts and tool/checkouts are local dependencies with their
original rights; they are not redistributed as original research outputs.

An AI assistant implemented and checked the pipeline, assisted literature
verification, performed the disclosed automated relevance audit and drafted the
manuscript. Gemini generated experimental test artifacts under the fixed settings.
There is no recorded independent human review of the completed scientific text
or candidate decisions. Human authors must verify interpretation, author details,
institutional requirements, funding and competing interests before submission.
Anonymous rendering does not supply those declarations or imply submission.

## S7. Main-run numerical record

All 240 scheduled jobs finished on 27 November 2026; 230 yielded code artifacts.
All nineteen stable candidates were accepted by the disclosed automated repair
audit, with none rejected or uncertain. Fourteen decisions were completed on
1 December using unchanged suites and saved execution logs. Missing temporary
checkout sources were restored from exact upstream commits and pinned Defects4J
patches in a separate audit cache. Preflight/context hashes and the five earlier
review source/repair hashes matched. No tests or model requests were rerun.

| Project | B2 detections | I detections | B2 fixed pass | I fixed pass |
|---|---:|---:|---:|---:|
| Overall | 12/120 | 7/120 | 45/120 | 49/120 |
| Lang | 5/40 | 2/40 | 19/40 | 16/40 |
| Math | 4/40 | 1/40 | 14/40 | 16/40 |
| Cli | 3/40 | 4/40 | 12/40 | 17/40 |

The equal-project paired I minus B2 estimate was −4.17 percentage points. The
20,000-draw source-family bootstrap 95% interval was [−11.11, +1.46] percentage
points; the independent-family conservative 95% bound was [−51.65, +43.31].
The prespecified decision was insufficient precision. This does not establish
practical superiority, inferiority or equivalence. The two-repetition union
detected eight of sixty bugs for B2 and six for I, using two budgets per bug.
The full-precision 90%/95% bootstrap intervals, guard radius and family weights
remain in `main/analysis/summary.json`; no additional hypothesis tests are claimed.

| Final category | B2 jobs | I jobs |
|---|---:|---:|
| Stable candidate | 12 | 7 |
| Stable, no detection | 32 | 40 |
| Fixed failing | 53 | 40 |
| Compile failure, fixed | 18 | 25 |
| Compile failure, buggy | 1 | 2 |
| Job budget/deadline | 4 | 3 |
| Parse/structure failure | 0 | 3 |

| Resource or measurement | B2 | I |
|---|---:|---:|
| Generation attempts | 120 | 242 |
| Input tokens | 292,180 | 677,281 |
| Output plus thinking tokens | 96,951 | 195,168 |
| Observed standard-price USD equivalent | 0.21847150 | 0.46207225 |
| Conservative USD equivalent | 0.27846850 | 0.51447850 |
| Mean generation API seconds per scheduled job | 8.93 | 17.70 |
| Coverage-observed suites | 44 | 47 |
| Conditional mean branch coverage | 60.9% | 52.1% |

The main run used 362 generation attempts. The cumulative V3 ledger, including
probe and development, ended at 381 of 450 attempts and 15,275,575 of 20,000,000
reserved units. Reservations and unknown-consumption charges are conservative;
the displayed equivalents are not billed invoices.

All twenty-four frozen-data integrity checks passed. The post-run lexical
check found 111 of 114 I code artifacts without a recognizable catalog ID or
with an out-of-catalog ID. Every artifact remained in the analysis. All lexical
test-annotation counts met the requested maximum of twelve. These checks do not
prove objective coverage or semantic adherence. Thus I denotes code delivery
after the catalog stage, with limited verified objective-to-code traceability.

The final `main/analysis/summary.json`, `jobs.csv`, `paired_bugs.json` and
`supplement.json` supply full-precision results and individual observations.
Candidate packs, the audit-source provenance and the reproduction README map
each output to retained evidence. The twenty-two endpoint/statistics unit tests
also passed again during finalization; this repeated code check did not execute
the generated suites again.
