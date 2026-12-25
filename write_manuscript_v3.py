"""Build a separate V3 paper from completed audited evidence, never V2 numbers."""
import json
from pathlib import Path

from v3_common import ROOT, RESULTS, sha256, utc, write_json


def pct(value):
    return f'{100 * value:.1f}%'


def interval(values):
    return '[' + ', '.join(f'{100 * x:+.2f}' for x in values) + ']'


def write():
    d = RESULTS / 'main'
    a = json.loads((d / 'analysis/summary.json').read_text())
    s = json.loads((d / 'analysis/supplement.json').read_text())
    design = json.loads((d / 'design_lock.json').read_text())
    if a['status'] != 'complete' or not s['all_integrity_checks_pass']:
        raise RuntimeError('Paper requires complete audited analysis and passing data-integrity checks')
    overall = a['summaries']['overall']
    b, i = overall['B2'], overall['I']
    bm, im = s['metrics']['B2'], s['metrics']['I']
    effect = 100 * a['point_estimate_I_minus_B2']
    ci = interval(a['bootstrap']['ci95'])
    conservative = interval(a['independent_class_conservative_bound']['ci95'])
    uncertain = s['audit_sensitivity']['uncertain_jobs']
    decisions = s['audit_decisions']
    accepted = decisions.get('accept', 0)
    candidates = sum(decisions.values())
    id_issues = s['instruction_adherence']['catalog_id_issues_count']
    method_violations = len(s['instruction_adherence']['lexical_annotation_limit_violations'])
    method_ranges = {c: ('unavailable' if m['lexical_test_annotation_count_range'] is None else
        '–'.join(str(v) for v in m['lexical_test_annotation_count_range']))
        for c,m in [('B2', bm), ('I', im)]}
    if a['decision'] == 'insufficient_precision':
        judgement = ('The prespecified decision was insufficient precision: these data do not establish practical '
                     'superiority, practical inferiority or equivalence at the five-percentage-point margin.')
        abstract_end = ('The prespecified practical decision remained inconclusive. This experiment quantifies '
                        'delivery and budget trade-offs for the selected workflow, while leaving a decisive '
                        'benefit of explicit catalogs unresolved.')
        conclusion_end = ('The uncertainty does not support a practical ranking or equivalence claim. '
                          'The resulting evidence supports a bounded account of workflow delivery and resource '
                          'use, rather than a general recommendation to add or remove planning.')
    else:
        raise RuntimeError('A decisive outcome requires an evidence-specific interpretation, not automatic boilerplate')
    outcome_rows = []
    for project in ['overall', 'Lang', 'Math', 'Cli']:
        pb, pi = a['summaries'][project]['B2'], a['summaries'][project]['I']
        diff = 100 * (pi['detections'] / pi['scheduled'] - pb['detections'] / pb['scheduled'])
        outcome_rows.append(f'| {project.capitalize() if project == "overall" else project} | '
            f'{pb["detections"]}/{pb["scheduled"]} | {pi["detections"]}/{pi["scheduled"]} | '
            f'{pb["stable_fixed_pass"]}/{pb["scheduled"]} | {pi["stable_fixed_pass"]}/{pi["scheduled"]} | {diff:+.2f} |')
    categories = sorted(set(b['failure_breakdown']) | set(i['failure_breakdown']))
    labels = {'candidate_detection': 'Stable candidate', 'stable_no_detection': 'Stable, no detection',
        'fixed_failing': 'Fixed failing', 'compile_failure_fixed': 'Compile failure, fixed',
        'compile_failure_buggy': 'Compile failure, buggy', 'flaky': 'Unstable',
        'parse_or_structure_failure': 'Parse/structure failure', 'token_count_failure': 'Token-count failure',
        'artifact_structure_error': 'Artifact identity error', 'job_budget_exhausted': 'Job budget/deadline',
        'global_budget_exhausted': 'Global cap reached', 'runtime_timeout': 'Runtime timeout',
        'runtime_environment_failure': 'Runtime environment failure', 'transfer_or_environment_failure': 'Transfer/environment',
        'api_or_network_failure': 'API/network failure', 'service_circuit_open': 'Service circuit open',
        'configuration_circuit_open': 'Configuration circuit open', 'harness_interrupted': 'Harness interrupted'}
    failure_rows = [f'| {labels.get(c, c.replace("_", " "))} | {b["failure_breakdown"].get(c, 0)} | {i["failure_breakdown"].get(c, 0)} |' for c in categories]
    selection_rows = [f'| {p} | {s["screening"][p]["considered"]} | 20 | {design["project_source_family_counts"][p]} |' for p in ['Lang', 'Math', 'Cli']]
    coverage_b = 'Unavailable' if b['conditional_branch_coverage_mean'] is None else pct(b['conditional_branch_coverage_mean'])
    coverage_i = 'Unavailable' if i['conditional_branch_coverage_mean'] is None else pct(i['conditional_branch_coverage_mean'])
    if uncertain:
        sensitivity_text = (f'{uncertain} candidates remained uncertain. Assigning every uncertain candidate in '
            f'turn against and in favour of I yielded point-estimate sensitivity endpoints '
            f'{interval([s["audit_sensitivity"]["point_estimate_lower"], s["audit_sensitivity"]["point_estimate_upper"]])} '
            'percentage points. These are audit assignments, not sampling intervals.')
    else:
        sensitivity_text = 'No candidate remained uncertain, so the prespecified audit-assignment sensitivity endpoints equal the primary point estimate.'
    estimator_math = r'''
$$
\begin{aligned}
d_b &= \frac{1}{2}\sum_{r=1}^{2}(Y_{brI}-Y_{brB2}),\\
\widehat{\Delta} &= \frac{1}{3}\sum_{p=1}^{3}\frac{1}{n_p}\sum_{b\in p}d_b.
\end{aligned}
$$
'''
    guard_math = r'''
$$
\begin{aligned}
w_{pg} &= \frac{n_{pg}}{3n_p},\\
h_{.95} &= \sqrt{2\log(40)\sum_{p,g}w_{pg}^{2}}.
\end{aligned}
$$
'''
    # Build Results first; framing below follows these saved observations.
    results = f'''## 4. Results

### 4.1. Delivered historical detections

I delivered {i['detections']} audited detections in {i['scheduled']} scheduled jobs ({pct(i['detections']/i['scheduled'])}), compared with {b['detections']}/{b['scheduled']} ({pct(b['detections']/b['scheduled'])}) for B2. The equal-project paired I−B2 estimate was {effect:+.2f} percentage points, with a source-family bootstrap 95% interval of {ci}. The conservative independent-family 95% bound was {conservative} percentage points. {judgement} The bootstrap 90% interval, full family counts and guard calculation are retained in the companion numerical record.

| Project | B2 detections | I detections | B2 fixed pass | I fixed pass | I−B2 (pp) |
|---|---:|---:|---:|---:|---:|
{chr(10).join(outcome_rows)}

*Table 2: Accepted detections and stable fixed-pass suites per scheduled job. Each project has twenty bugs and two repetitions per condition. Fixed pass requires all three fixed JVMs to pass and can include a later buggy-transfer failure. The overall contrast gives each project equal weight.*

The two-repetition descriptive union covered {bm['unique_detected_bugs_in_two_repetitions']}/60 distinct bugs for B2 and {im['unique_detected_bugs_in_two_repetitions']}/60 for I. This union spends two job budgets per bug and is not a replacement for the per-job primary endpoint. Figure 1 retains the paired bug-level differences without counting repetitions as independent bugs.

\\begin{{figure}}[t]
\\centering
\\includegraphics{{figures_v3/paired_outcomes.pdf}}
\\caption{{Observed paired detection counts over two repetitions per bug. A label such as I +1 means I delivered one more accepted detection than B2 across the two repetitions; B2 labels reverse that direction. All twenty bugs in each project are included. A tie can include two unsuccessful workflows and does not establish equivalence. These are descriptive observed counts; primary uncertainty is reported in the text.}}
\\label{{fig:paired}}
\\end{{figure}}

### 4.2. Relevance and delivery failures

The execution rule identified {candidates} stable candidates; the automated repair audit accepted {accepted}, rejected {decisions.get('reject', 0)} and left {uncertain} uncertain. {sensitivity_text} The audit was unblinded and was performed by the implementation assistant, so it is evidence of explicit repair linkage rather than independent human confirmation. Every candidate has a suite hash, repair hash, trace and written rationale.

For example, both workflows produced an accepted candidate for Cli-3 in repetition 1. Its repair replaced a generic numeric parser with explicit Long and Double returns. The I suite asserted the return types directly; the B2 suite exercised the same behavior through createValue. Both passed all fixed runs and failed consistently on buggy because the old code returned Integer or Float. This example illustrates attribution to changed behavior; it is not an additional independent bug or a ranking of the workflows.

Non-delivery remained visible in the denominator. B2 produced {b['generated_suites']} code artifacts and {b['stable_fixed_pass']} stable fixed-pass suites; I produced {i['generated_suites']} and {i['stable_fixed_pass']}, respectively. Table 3 separates the observed failure stages. A compile or fixed-oracle failure was never repaired, removed or relabelled as a historical detection.

| Final execution category | B2 jobs | I jobs |
|---|---:|---:|
{chr(10).join(failure_rows)}

*Table 3: All scheduled jobs by final execution category. Stable candidate is the pre-audit execution label; accepted detections are reported in Table 2. Categories sum to 120 jobs per condition.*

The post-run lexical adherence check found {id_issues} of {i['generated_suites']} I code artifacts without any recognizable catalog ID or with an ID outside the supplied catalog. The frozen evaluator did not enforce comment-level traceability. These suites were retained without repair or post-hoc exclusion. Therefore, I denotes delivery of code after a catalog stage, not verified implementation of every catalog objective.

Lexical test-annotation counts were {method_ranges['B2']} for B2 and {method_ranges['I']} for I; {method_violations} artifacts exceeded the requested twelve-method limit by this check. This descriptive check does not replace Java/JUnit execution or establish complete objective coverage.

### 4.3. Resource use and conditional coverage

Table 4 reports the generation resources actually observed. I's accounting includes both stages and repeated source context. Observed standard-price equivalents use returned token counts; conservative equivalents additionally include unknown-consumption charges. Neither value is an invoice or a measurement of cached/free-tier billing. Generation API time excludes token counting, compilation and JVM execution.

| Metric | B2 | I |
|---|---:|---:|
| Generation attempts | {bm['generation_attempts']} | {im['generation_attempts']} |
| Input tokens | {bm['input_tokens']:,} | {im['input_tokens']:,} |
| Output + thinking tokens | {bm['output_and_thinking_tokens']:,} | {im['output_and_thinking_tokens']:,} |
| Observed USD equivalent, total | {b['observed_price_equivalent_usd']:.4f} | {i['observed_price_equivalent_usd']:.4f} |
| Conservative USD equivalent, total | {b['conservative_price_equivalent_usd']:.4f} | {i['conservative_price_equivalent_usd']:.4f} |
| Mean API seconds / scheduled job | {bm['mean_api_seconds_per_scheduled_job']:.2f} | {im['mean_api_seconds_per_scheduled_job']:.2f} |
| Coverage-observed suites | {b['coverage_observed_suites']} | {i['coverage_observed_suites']} |
| Conditional mean branch coverage | {coverage_b} | {coverage_i} |

*Table 4: Descriptive resources and focal-class coverage. Output includes thinking tokens. Conditional coverage uses only stable suites with a successful separate JaCoCo measurement and a nonzero branch denominator; missing coverage is not assigned zero.*

Coverage and usability describe different selected subsets and are not interchangeable with fault detection. The conditional coverage means do not estimate the quality of suites that were never delivered or could not execute. Mutation and human-suite-union measurements were not performed and are not substituted with coverage or maintainer-trigger outcomes.
'''
    manuscript = f'''# Explicit Test-Objective Catalogs Under a Fixed Budget: A Paired Study of LLM-Generated Regression Tests

## Abstract

Explicit test objectives can organize generated tests, but producing a catalog also consumes the budget available for code generation. We compared direct JUnit generation (B2) with an objective-catalog-then-code workflow (I) under the same aggregate cap. A prospectively locked, resource-limited experiment used sixty historical Defects4J bugs from three fixed projects, two repetitions and 240 scheduled jobs. Both workflows received the complete comment-stripped fixed focal class and used the same model, without test repair or execution feedback. Historical detection required stable fixed-pass/buggy-fail behavior and a disclosed automated repair audit. I delivered {i['detections']}/{i['scheduled']} detections and B2 {b['detections']}/{b['scheduled']}; the paired equal-project difference was {effect:+.2f} percentage points (source-family bootstrap 95% interval {ci}). The independent-family conservative bound was {conservative} percentage points. {abstract_end}

**Keywords:** large language models; unit test generation; test objectives; regression testing; Defects4J; fixed budget.

## 1. Introduction

An executable test must do more than resemble a plausible example: its assertions must hold on the intended implementation and distinguish relevant faulty behavior. Source-conditioned large language models (LLMs) can generate unit tests, while execution feedback can help identify unusable outputs [1]. For historical regression testing, a controlled buggy/fixed pair makes that distinction directly measurable [2], [3]. The resulting task differs from finding an unknown defect in a repository whose faulty location is not supplied.

An explicit intermediate catalog offers one way to organize test generation. It can specify concrete inputs, expected results and boundary conditions before code is written. However, planning consumes tokens and usually repeats source context in a second request. Under a fixed total budget, any benefit must compensate for that resource use and for failures introduced by the extra stage. The relevant question is whether the complete workflow delivers more detections, rather than whether its best usable suites look more systematic.

Prior work already represents test intentions and assigns planning roles to agents. IntUT explicitly uses test intentions to guide unit-test generation [4], and TestAgent combines requirement planning, generation and review with repository tools and feedback [5]. Yang et al. evaluate prompting strategies and historical bug detection on Defects4J [2]. These precedents motivate a narrower empirical comparison: whether a concrete objective catalog improves delivered historical detection when both workflows share an enforced aggregate generation cap and receive no repair feedback. We make no claim to introduce planning, test intentions or the fixed-pass/buggy-fail criterion.

We compare one-stage direct generation with a two-stage catalog workflow on sixty eligible bugs from Lang, Math and Cli. All 240 scheduled jobs contribute to the operational denominator, including unsuccessful deliveries. The study contributes a locally frozen paired comparison, a retained execution/relevance record, and explicit accounting of resource use and uncertainty. Its interpretation is restricted to a known focal class, fixed-source input, one model/configuration and three selected projects. The design is a resource-limited estimation study; its prospective simulations did not meet the original 90% power target.

## 2. Related Work

### 2.1. Source context and executable tests

TestPilot constructs prompts from implementation, documentation and examples, executes candidate JavaScript tests, and re-prompts using failures; its generation procedure also applies small syntactic fixes [1]. Yang et al. compare LLM and prompt configurations for Java unit tests, target patched methods for bug detection, and use preprocessing such as common-import insertion and removal of uncompilable methods in their evaluation pipeline [2]. Our comparison retains entire generated suites without such repair. Consequently, its all-scheduled delivery rates should not be compared numerically with coverage among repaired or surviving tests in those studies.

### 2.2. Intentions and planning workflows

IntUT describes intentions containing inputs, mock behavior and expected results [4]. We verified its publisher abstract and metadata, but did not obtain its complete text; we therefore make no detailed claim about its budget policy. TestAgent's planner, generator and reviewer can use repository information and execution feedback, and its reported setup does not impose an output-token limit [5]. Our static catalog has no retrieval, tools or reviewer loop, and its two stages share a cap. This controlled restriction distinguishes the experimental question without establishing a broader gap in the existence of planning approaches.

### 2.3. Benchmark and inference boundaries

Defects4J provides reproducible historical faults and corresponding revisions [3]. Passing fixed and failing buggy is useful evidence, but a stable difference still requires review for relevance and transfer artifacts. We preserve that distinction. We also distinguish absence of evidence from practical equivalence [6]. Sample justification can depend on available resources, provided that precision and assumptions are explicit [7]; the present study adopts that limited justification rather than claiming adequate power from a zero-event pilot.

## 3. Study Design

### 3.1. Question, sample and holdout

The research question is whether I increases the probability that a scheduled job delivers an audited historical detection relative to B2 under the same generation cap. A job is one bug × repetition × condition. The content unit is a historical bug, repetitions are repeated measurements, and related focal classes form source-family clusters within fixed projects.

We pinned Defects4J to commit `8c16da8230843cdc918eaf4ddb449637f02b83c6`, used Java 11.0.33.1 and set timezone America/Los_Angeles. Within each project, active bugs were ordered by a saved SHA256 selection seed. Eligibility required one modified production class, complete raw focal source at most 40,000 characters after opening-license removal, and reproduction of every official trigger on fixed and buggy. We selected the first twenty eligible bugs per project (Table 1). The three development focal families were excluded, including package migrations. Selection did not use generated-test outcomes.

| Project | Considered | Selected bugs | Source families |
|---|---:|---:|---:|
{chr(10).join(selection_rows)}

*Table 1: Main selection, including explicit holdout exclusions. The 98 considered candidates yielded sixty bugs in 43 source families. The projects are fixed strata, not a random sample of Java projects.*

The model received the entire fixed focal class after uniform removal of all comments and empty lines. This pre-main amendment removed tracker IDs and explicit repair markers embedded in comments. Both workflows received the same transformed context and scaffold, with no separate dependency source or API documentation. No buggy code, patch, trigger, maintainer test, issue text, bug ID or history entered generation. Source/context hashes and all selection exclusions are retained. These controls do not rule out memorization of public benchmark material.

A post-freeze compiler diagnostic found matching declarations, instructions and constants across the sixty input pairs. Seven pairs differed in Javadoc-derived Deprecated metadata, as detailed in Supplementary Methods S1. This check did not alter the original production classes or provide generation feedback.

### 3.2. Conditions and common cap

B2 generates one JUnit suite directly. I first generates one to twelve objective records, each with an ID, goal, concrete inputs and oracle, then generates one suite from that catalog. Both prompts request applicable partitions, boundaries, decision combinations and state transitions. Both use `gemini-3.1-flash-lite`, temperature 0.7, minimal thinking, JSON output, Java 11/JUnit 4.12/Hamcrest 1.3 and a requested maximum of twelve test methods. There is no semantic repair, test deletion, coverage feedback, quality retry, model fallback or existing-test retrieval.

The aggregate job cap is 60,000 weighted units: input tokens plus six times output and thinking tokens. At the locked standard rates of USD 0.25/1.50 per million tokens [9], this is USD 0.015 equivalent per job, including both I stages and repeated source context. Full-request token counting precedes each stage, with a 256-token framing reserve. Planning output is limited to 1,200 tokens; code output uses the remaining cap. We retain observed usage separately from conservative charges for unknown consumption.

At most two transient transport retries are allowed per stage, with serial generation calls at least 6.5 seconds apart. Stage timeout is 120 seconds and the generation deadline is 360 seconds per job. The fresh overall cap, including development and probing, is 450 generation attempts and twenty million reserved units. It is an operator-selected execution ceiling, not an observed provider quota. Configuration/service circuits and all undelivered jobs remain recorded. The exact schedule and hashes were locally frozen before main generation; no public preregistration is claimed.

### 3.3. Stable execution and relevance

We compile each unchanged suite separately against both revisions using a 60-second compiler limit, then run three fresh JVMs per revision with 30-second/512 MiB limits. The runtime contains production classes and libraries, the suite and the measurement runner; maintainer tests are absent. Native macOS process confinement denies network and unrelated user-data access. It is not complete VM isolation. Five positive/negative/environment controls and twenty-two endpoint/statistical tests passed before main.

A candidate must pass every fixed run, fail every buggy run with identical failure signatures, execute a stable nonzero test count, and avoid transfer/environment errors. Compilation failures, fixed failures, timeouts, empty suites and unstable outcomes never count as detections. Each candidate is then checked against its failing behavior and focal repair. The implementation assistant records accept/reject/uncertain with source, repair and suite hashes. This audit is automated and unblinded; it is not independent human adjudication. Uncertain cases are excluded from accepted detections and retained in two arm-favouring sensitivity assignments.

Branch coverage is a secondary descriptive measure from a separate fixed JVM using JaCoCo 0.8.13 over the focal and nested classes. We report successful measurement denominators and conditional means. Instrumentation does not affect primary classification. Maintainer triggers validate eligibility and are a descriptive reference, not a fair human-versus-LLM comparator.

### 3.4. Estimator, uncertainty and sample justification

For bug b, average the paired I−B2 binary detection difference across its two repetitions. Let Y denote delivery of an audited detection and n_p the number of bugs in project p. The primary estimate is the mean of the three within-project bug means:

{estimator_math}

The saved-outcome analysis used Python 3.9.6 and the standard library. All scheduled non-deliveries remain zero delivered detections; we do not impute the latent quality of an absent suite. The bootstrap resamples complete source families within each fixed project, retaining all constituent bugs and repetitions, for 20,000 draws with seed 20261127. It reports percentile 95% and 90% intervals without treating repetitions or projects as an independent project population.

Sparse-event bootstrap intervals can collapse or under-cover. We therefore require corroboration by an independent-family Hoeffding bound [8]. For a family g containing n_pg bugs in project p, the family weight and 95% half-width are:

{guard_math}

The estimate plus/minus this half-width is clipped to the feasible difference range. This guard assumes independent families; it does not eliminate residual dependence between classes in one library.

The analyst-selected practical margin is five percentage points, corresponding to one additional delivered detection per twenty jobs at a USD 0.30 cap. It is not validated stakeholder utility. Practical superiority/inferiority requires both 95% intervals beyond the respective margin. Equivalence requires the bootstrap 90% interval and conservative 95% bound inside both margins; otherwise the outcome is insufficient precision. This is one primary contrast; other analyses are descriptive.

The twelve-job pilot had zero candidates and cannot estimate event variance or cluster dependence reliably. Prospective sensitivity simulations explored baselines, effects, cluster dependence and larger hypothetical samples. At sixty bugs with a +15-point effect, baseline 0.3 and the stated scenarios, power to exceed a five-point margin was 0.570–0.661 under a normal approximation, while the conservative main rule succeeded in zero of 1,000 simulated studies. The original 90% target was not met. We therefore fixed a feasible sixty-bug study before observing main outcomes and did not extend it to seek a favorable result. Full assumptions and exclusions are in Supplementary Methods S1–S5.

{results}
## 5. Discussion and Threats to Validity

The study measures whether adding an objective catalog pays for itself within a constrained delivery workflow. Its observed contrast is a workflow-level quantity. A second call, repeated context, catalog instructions and code allocation change together, so the comparison cannot identify a planning mechanism in isolation. A same-budget two-call non-catalog control would be needed to distinguish those explanations. Likewise, this experiment does not establish the behavior of TestAgent or IntUT under their own richer settings [4], [5].

The combination of the delivery table and resource record is more informative than coverage among successful suites alone. A workflow can devote more of its cap to elaborating objectives yet fail later at compilation or assertions. Conversely, a low conditional coverage mean need not imply fewer historical detections. The retained failure stages make these possibilities observable, but do not by themselves show why a particular catalog succeeded or failed. Missing ID comments further limit claims about objective-to-code traceability.

The inferential boundary is substantial. Forty-three source families from three selected libraries provide limited independent information, and distinct families may still share behavior or dependencies. The conservative guard intentionally prevents sparse observations or collapsed bootstrap intervals from establishing equivalence. Its width also makes practical classification unlikely at this sample size. That is a precision limitation, not evidence that the workflows are equally effective. The five-point margin remains an explicit operational choice whose relevance should be evaluated with developers before a deployment decision.

External validity is restricted by one model/configuration, a small whole-class size limit, three related Java libraries and only two repetitions. Larger classes, repository retrieval, repair loops, alternative caps and other models may change the trade-off. Fixed-code input and known-class selection make this retrospective regression testing, not unknown-bug discovery. Assertions derived from fixed implementation can detect historical changes without validating an independent specification. Public benchmark contamination remains possible despite hiding bug metadata and stripping comments.

Endpoint attribution also has limits. Three fresh JVMs reduce observed instability but cannot prove the absence of flakiness. The assistant that implemented the pipeline performed the relevance audit with labels potentially visible; explicit hashes and rationales support inspection but do not supply independent adjudication. A follow-up should independently review the preserved candidates and use additional source families selected prospectively for the required precision. It should also compare a two-call control under multiple caps to test whether any catalog-specific benefit persists after separating call structure and budget allocation.

## 6. Conclusion

We evaluated direct and objective-catalog test generation under one aggregate cap using sixty historical buggy/fixed pairs, a paired schedule and unchanged generated suites. The main record retains detection, failure and resource outcomes for all 240 jobs. {conclusion_end} Independent candidate review and a prospectively powered comparison across additional source families would be needed to resolve the practical effect beyond this setting.

## 7. Artifact Availability and AI Disclosure

The local companion artifact contains the frozen protocol/code, manifest, all scheduled jobs, prompts, raw responses, unchanged suites, execution logs, relevance decisions and analyses. `README_REPRODUCE_V3.md` documents deterministic reanalysis and distinguishes it from a new paid stochastic run. The main artifact has not been deposited publicly and has no claimed archival DOI. V2 and the development pilot are preserved separately and are not pooled with main.

An AI assistant implemented and checked the pipeline, assisted source verification, performed the disclosed automated audit and drafted the text. Gemini generated the experimental test artifacts. Independent human verification of the final scientific interpretation and candidate audit has not been recorded. Human authors remain responsible for reviewing the complete record and supplying author, affiliation, funding and competing-interest information before submission. The anonymous author label is a drafting convention.

## References

- [1] M. Schäfer, S. Nadi, A. Eghbali, and F. Tip, “An Empirical Evaluation of Using Large Language Models for Automated Unit Test Generation,” IEEE Transactions on Software Engineering, vol. 50, no. 1, pp. 85–105, 2024. DOI: 10.1109/TSE.2023.3334955.
- [2] L. Yang et al., “On the Evaluation of Large Language Models in Unit Test Generation,” in Proceedings of the 39th IEEE/ACM International Conference on Automated Software Engineering, pp. 1607–1619, 2024. DOI: 10.1145/3691620.3695529. Author version: arXiv:2406.18181v2.
- [3] R. Just, D. Jalali, and M. D. Ernst, “Defects4J: A Database of Existing Faults to Enable Controlled Testing Studies for Java Programs,” in Proceedings of the International Symposium on Software Testing and Analysis, pp. 437–440, 2014. DOI: 10.1145/2610384.2628055.
- [4] Z. Nan, Z. Guo, K. Liu, and X. Xia, “Test Intention Guided LLM-Based Unit Test Generation,” in Proceedings of the IEEE/ACM International Conference on Software Engineering, pp. 1026–1038, 2025. DOI: 10.1109/ICSE55347.2025.00243.
- [5] Q. Zhang, Y. Shang, S. Gu, J. Zhou, C. Fang, Z. Chen, and L. Xiao, “Multi-Agent LLM Collaboration for Unit Test Generation via Human-Testing-Inspired Workflows,” arXiv:2607.09101v1, 2026. DOI: 10.48550/arXiv.2607.09101.
- [6] D. Lakens, “Equivalence Tests: A Practical Primer for t Tests, Correlations, and Meta-Analyses,” Social Psychological and Personality Science, vol. 8, no. 4, pp. 355–362, 2017. DOI: 10.1177/1948550617697177.
- [7] D. Lakens, “Sample Size Justification,” Collabra: Psychology, vol. 8, no. 1, article 33267, 2022. DOI: 10.1525/collabra.33267.
- [8] W. Hoeffding, “Probability Inequalities for Sums of Bounded Random Variables,” Journal of the American Statistical Association, vol. 58, no. 301, pp. 13–30, 1963. DOI: 10.1080/01621459.1963.10500830.
- [9] Google, “Gemini API pricing,” Gemini 3.1 Flash-Lite, Standard text input/output rates, https://ai.google.dev/gemini-api/docs/pricing, accessed November 27, 2026. Official page snapshot and hash are retained in the companion artifact.
'''
    target = ROOT / 'manuscript_v3.md'
    target.write_text(manuscript)
    facts = {'created_utc': utc(), 'source_summary_sha256': sha256(d / 'analysis/summary.json'),
        'source_supplement_sha256': sha256(d / 'analysis/supplement.json'),
        'manuscript_sha256': sha256(target), 'scheduled_jobs': a['scheduled_jobs'],
        'B2_detections': b['detections'], 'I_detections': i['detections'],
        'effect_percentage_points': effect, 'ci95_percentage_points': ci,
        'conservative95_percentage_points': conservative, 'decision': a['decision'],
        'audit_candidates': candidates, 'audit_accepted': accepted, 'audit_uncertain': uncertain,
        'I_catalog_comment_issues': id_issues,
        'required_numeric_fragments': [outcome_rows, failure_rows, selection_rows],
        'section_word_counts': {}}
    import re
    parts = re.split(r'(?m)^## ', manuscript)
    for part in parts[1:]:
        heading, _, text = part.partition('\n')
        facts['section_word_counts'][heading] = len(text.split())
    write_json(RESULTS / 'verification/manuscript_facts.json', facts)
    print(json.dumps({k:v for k,v in facts.items() if k not in ['required_numeric_fragments']}, indent=2))


if __name__ == '__main__':
    write()
