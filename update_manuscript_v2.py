"""Build a manuscript from a completed genuine v2 run; no synthetic result fallback."""
import argparse
from collections import Counter, defaultdict
import json
from pathlib import Path
import shutil

from run_experiment_v2 import CONDITIONS, strict_json


def pct(value):
    return 'Missing' if value is None else f'{100*value:.1f}%'


def build(run):
    manifest = strict_json((run/'manifest.json').read_text())
    status = strict_json((run/'execution_status.json').read_text())
    analysis = strict_json((run/'analysis.json').read_text())
    execution = strict_json((run/'execution.json').read_text())
    summary = strict_json((run/'summary.json').read_text())
    mutation = strict_json((run/'mutation/results.json').read_text())
    if len(manifest['unit_categories']) != 12 or manifest['config']['repeats'] != 5:
        raise ValueError('This manuscript template requires the declared 12-unit, 5-repeat design')
    if not all((run/(job['job_id']+'.json')).exists() for job in manifest['schedule']):
        raise ValueError('Run unfinished; no manuscript generation')
    old = Path('manuscript_draft.md').read_text()
    references = old.split('## References',1)[1]
    related = old.split('## 2. Related Work and Scope',1)[1].split('### 2.2',1)[0]
    if '- [17]' not in references:
        references=references.rstrip()+'\n- [17] Google, "Gemini Developer API pricing," Standard Gemini 3.1 Flash-Lite text pricing, accessed Nov. 20, 2026. [Online]. Available: https://ai.google.dev/gemini-api/docs/pricing#gemini-3.1-flash-lite\n'
    conditions = summary['conditions']
    primary = summary['primary_contrast']
    if primary:
        delta = 100*primary['mean_unit_difference']['value']
        lo,hi = [100*x for x in primary['unit_bootstrap_95_percentile_interval']]
        result_sentence = (f'The conditional paired-unit difference for staged versus multi-technique single-step prompting was '
                           f'{delta:+.2f} percentage points, with an exploratory unit-bootstrap 95% percentile interval '
                           f'[{lo:+.2f}, {hi:+.2f}] across {primary["paired_units"]} paired units.')
    else:
        result_sentence = 'The primary paired quality contrast could not be estimated from the completed outputs.'
    total_tests = sum(c['generated_tests'] for c in conditions.values())
    total_executed = sum(c['executed_tests'] for c in conditions.values())
    total_matched = sum(c['oracle_matches'] for c in conditions.values())
    model = manifest['config']['model']
    returned_versions = sorted({strict_json(p.read_text()).get('model_version') for p in run.glob('attempt-*.json')
                                if strict_json(p.read_text()).get('model_version')})
    text = f'''# Technique-Aware LLM-Assisted Functional Test Design: An Exploratory Executable Evaluation

**Authors:** [Author Names Anonymized for Review]
**Target Venue:** Empirical software testing conference manuscript; exploratory evaluation.

## Abstract

Requirements-based test generation needs concrete stimuli and supported oracles, not merely structured descriptions. We evaluate a workflow that derives technique-labeled candidate rules before generating linked tests. The study compares generic, single-technique, multi-technique single-step, and staged prompting using `{model}` on 12 authored synthetic requirements, with five planned runs per condition and requirement. Unit-specific schemas, deterministic requirement models, and fixed Java adapters separate rule coverage, oracle validity, execution, and structural traceability. {result_sentence} The returned schema-valid suites contained {total_tests} test records; {total_executed} executed without input repair and {total_matched} matched the Java observations. Completion and missing-quality bounds accompany conditional estimates. Mutation testing uses only supported-oracle tests that pass the original subjects, pooling repetitions by condition. An earlier pilot's substring-based coverage is explicitly excluded. The small development-exposed benchmark, single model, additional staged-call budget, and absence of completed independent adjudication prevent general superiority or component-causality claims.

**Keywords:** Software Testing, Large Language Models, Functional Test Design, Rule Coverage, Exploratory Evaluation.

## 1. Introduction

Requirements-driven testing uses input partitions, numeric boundaries, combinations of conditions, and stateful behavior [2], [3]. These structures can coexist in one specification. A generated test must provide an actionable stimulus and an oracle supported by that specification.

LLM test generation is surveyed in [1] and includes code-driven systems [4], [6], empirical prompting comparisons [5], and requirements-based approaches [7], [8]. Prior work already studies staged generation and multiple test-design techniques. Our narrower question is whether an explicit technique-rule artifact before test derivation changes validated coverage relative to a single-response multi-technique prompt under a shared executable interface.

We compare four conditions on a synthetic benchmark and report completion, conditional quality, executable-test outcomes, recorded usage, and pooled-suite mutation results separately. The comparison is exploratory: the benchmark informed development, the staged condition uses an extra call, and the evaluation models are authored within the project. We do not claim the first requirements-based or staged generator, independent expert validation, or universal LLM behavior.

RQ1 asks how staged generation differs from multi-technique single-step prompting in validated rubric coverage. RQ2 asks how completion, executable output, and recorded cost differ across conditions. RQ3 asks how eligible pooled suites differ in mutation killing under a common mutant set. RQ1 is the primary quality comparison; the other outcomes are descriptive and do not isolate component mechanisms.

## 2. Related Work and Scope
{related}
### 2.2 Contribution Boundary

Requirements-to-test generation and two-step acceptance-test generation already exist [7], [8], [13]. Code-aware intermediate guidance also exists [6]. Our evaluated configuration uses specification-grounded EP/BVA/DTT/STT rule descriptions with evidence strings and rule-to-test IDs. Structural references, validated stimulus/oracle coverage, and observed Java execution are distinct measurements. The closest multi-technique comparator [15] still requires a full-text methodological comparison before any exclusivity claim is defensible. This study establishes neither first-ever status nor superiority over systems not directly evaluated.

## 3. Workflow and Experimental Implementation

### 3.1 Rule Derivation and Test Derivation

The staged condition asks for candidate rules with IDs, technique names, descriptions, expected outcomes, and evidence copied from the requirement. Stage 1 must contain unique IDs and contiguous verbatim evidence spans. Violations are recorded as artifact-validation failures; they are not silently repaired. Passing that structural gate does not prove the rules are atomic, complete, or semantically correct. Stage 2 requests tests from those rules, reconciliation of redundant inputs, and references to candidate IDs.

```pipeline
Requirement text and shared executable interface
Stage 1: Candidate rule derivation
Stage 2: Linked concrete tests
Independent checks: Oracle model and Java execution
```
*Figure 1: Staged generation and separate automated checks. The checks are separate implementations, not independent human adjudication.*

### 3.2 Executable Interface and Output Contract

Every condition receives the same unit-specific test schema and interface conventions. Tests contain `id`, `requirement_id`, `rule_ids`, `rule_basis`, typed `inputs`, structured `precondition`, and structured `expected_outcome`. Stateless outcomes are objects; stateful outcomes are ordered snapshots after every explicitly listed event. Each test starts from a fresh constructor state. Declared exceptions are caught and preserve state before subsequent events.

For illustration, the pagination wire shape permits a concrete boundary case as follows. This is an interface illustration, not an additional experimental observation.

```json
{{
  "inputs": {{"page": -1, "size": 20}},
  "precondition": {{}},
  "expected_outcome": {{"status": 400}}
}}
```

The supplemental interface specifies observable defaults, percentage units, event-result fields, and supported domains. R01--R03 status codes adapt Java acceptance or `IllegalArgumentException`; no live HTTP request is implied. Null query fields represent omitted parameters. Known ambiguities such as credit-decision gaps, coupon case, and unconstrained inventory restoration fail closed rather than earning coverage. These conventions narrow an authored benchmark; the task is not unconstrained natural-language-only generation.

### 3.3 Conditions, Repetitions, and Service Policy

B0 requests a comprehensive functional suite. B1 requests only the primary listed technique. B2 requests all applicable EP/BVA/DTT/STT techniques in one response. I is the staged workflow. B0/B1/B2 use empty rule IDs because they have no separately derived rule catalog. Their traceability is not scored as a losing comparator. Primary coverage ignores rule IDs; ID validity is measured separately for I.

All conditions use `{model}`, temperature {manifest['config']['temperature']}, maxOutputTokens {manifest['config']['max_output_tokens']}, and the same per-unit schema. The schedule contains 12 requirements, four conditions, and five repetitions, shuffled using seed {manifest['config']['seed']}. This randomizes order, not provider generation. The staged arm uses an additional request and is not budget-matched. No ablation isolates reconciliation or technique selection.

The internal versioned protocol was written before the main run but was not publicly preregistered. Availability pilots and a schema probe were excluded from the main dataset. A server restart interrupted one request, which remained missing rather than being regenerated. A later service circuit halted unsent jobs after rate-limit errors. Those unsent jobs were resumed with a documented transport amendment: at least five seconds between requests and respect for JSON RetryInfo. Previously completed successes and failures were retained unchanged; prompts, schemas, and the primary evaluator remained frozen. This interruption and mid-run pacing change are operational limitations, not a fully uninterrupted controlled run. Model selection changed after persistent service errors and a listed model's generation-access refusal, not after observing a preferred method win. Every main-run attempt retains prompt, schema, full response, usage when returned, timestamps, and retry decision. At most one retry per stage is permitted, subject to a durable overall request ceiling and circuit breakers. Service and artifact-validation failures have unavailable output, not measured zero quality.

## 4. Benchmark and Assessment

### 4.1 Subjects and Provenance

MTD-12 contains 12 authored synthetic requirements, three per EP/BVA, DTT, STT, and Hybrid category, with {sum(manifest['gold_rule_totals'].values())} gold rubric entries. The Java subjects cover validation, credit and pricing decisions, state machines, withdrawals, checkout, and reservations. The benchmark and prompts were inspected during development; these are not unseen evaluation subjects or a representative sample of production systems.

PC-01 is a separate Spring Petclinic development requirement [16]. Its local record documents HTTP 500 responses on invalid pagination inputs and a handler patch returning the required 400. It did not supply executable MTD-12 test results or a generated-suite mutation score. Development overlap, including similar pagination topics, limits independence from prompt design.

### 4.2 Validated Rule Coverage and Oracle Validity

A rule earns credit only when a concrete test satisfies its input/precondition predicate and its complete oracle agrees with the deterministic requirement model. Textual mentions, claimed IDs, or shared status strings cannot earn credit. Stateful tests replay events from initial states and check every expected snapshot; one unsupported or incorrect step invalidates the test rather than awarding partial credit. Omitted defaults do not count as explicit input boundaries. Distinct credit-rejection causes require isolated conditions.

Coverage is the fraction of the unit's finite rubric entries covered by valid tests, not exhaustive behavior or code coverage. Primary coverage is independent of rule-ID membership. Strict artifact validity and structural reference resolution are additional diagnostics; neither establishes semantic evidence grounding. Unsupported ambiguous cases are classified separately from incorrect oracles.

### 4.3 Java Execution and Mutation Eligibility

A fixed adapter translates structured fields into declared Java constructor and method calls without inventing inputs, preconditions, or expected values. Each test uses a fresh subject instance. Public results/getters provide observations; the ATM daily-limit field uses a test-only reflection observer, not reconstruction from the expected answer. Execution and oracle match are reported separately. Positive and negative evaluator controls and 63 hand-authored Java/JUnit calibration records are engineering checks, not model outputs or completed independent validation.

PIT {manifest.get('config',{}).get('pit_version','1.18.2')} runs in isolated project copies containing only generated eligible JUnit tests. Eligibility requires a supported requirement oracle and passing original-program execution. All excluded outputs remain in generation-quality denominators. Repetitions are pooled within each condition for mutation testing; the resulting scores are descriptive pooled-suite results, not independent replicate effects. Mutant identity sets must match before score comparison. Survived, uncovered, timeout, and error statuses are not counted as confirmed kills; equivalent mutants are not manually adjudicated.

### 4.4 Aggregation and Missingness

Requirement is the paired analysis unit, with repeated generations nested within it. Per-unit means use available repetition ratios; macro means weight available units equally. Contrasts first match repetition IDs within each unit, average the paired differences, then average across units. Exploratory percentile intervals resample unit differences 10,000 times with seed 20261119, not individual tests. No p-value-based superiority claim is made. Group-level patterns have only three authored units per category.

Completion is reported alongside conditional quality. Worst/best-case bounds let missing ratios range from 0 to 1 over the full planned schedule; they are neither imputations nor confidence intervals. Recorded usage excludes unreturned metadata and is not a complete billing record.

## 5. Results

### 5.1 Completion and Executable Outputs

| Condition | Schema-valid jobs / planned | Available units | Generated records | Executed | Java oracle matches |
|---|---|---|---|---|---|
'''
    for c,r in conditions.items():
        text+=f'| {c} | {r["successful_jobs"]}/{r["planned"]} | {r["available_units"]} | {r["generated_tests"]} | {r["executed_tests"]} | {r["oracle_matches"]} |\n'
    text+='\n*Table 1: Completed schema-valid generation jobs and their returned tests. Execution columns are conditional on those jobs; failed jobs are not implicitly successful tests.*\n\n'
    failures = Counter()
    for r in analysis['raw_observations']:
        if r['status']!='ok': failures[r['status']]+=1
    text+='Main-run non-success statuses were '+(', '.join(f'`{s}` ({n})' for s,n in sorted(failures.items())) if failures else 'absent')+'. They remain in the completion report.\n\n'
    text+='Returned successful model-version labels were '+', '.join('`'+v+'`' for v in returned_versions)+'. Provider internals are not pinned beyond these returned labels.\n\n'
    text+='### 5.2 Validated Coverage\n\n| Unit | Category | B0 % (n) | B1 % (n) | B2 % (n) | I % (n) |\n|---|---|---|---|---|---|\n'
    for unit,category in sorted(manifest['unit_categories'].items()):
        cells=[]
        for c in CONDITIONS:
            row=next((r for r in analysis['per_unit'] if r['unit']==unit and r['condition']==c and r['metric']=='metrics.validated_rule_coverage'),None)
            cells.append(f'{100*row["mean_exact_ratio"]["value"]:.1f} ({row["observed_repeats"]})' if row else 'Missing (0)')
        text+='| '+unit[:3]+' | '+category.replace('_','/')+' | '+' | '.join(cells)+' |\n'
    text+='\n*Table 2: Mean validated rubric coverage over available repetitions. Parentheses show the number of observed repetitions, out of five planned.*\n\n'
    text+=result_sentence+' This is an exploratory conditional estimate, not evidence that staging or reconciliation caused the difference.\n\n'
    if all(r['macro_coverage'] is not None for r in conditions.values()):
        coords=' '.join(f'({c},{100*conditions[c]["macro_coverage"]:.4f})' for c in CONDITIONS)
        text+=r'''\begin{figure}[t]
\centering
\begin{tikzpicture}
\begin{axis}[width=\columnwidth,height=4.5cm,ybar,bar width=13pt,
symbolic x coords={B0,B1,B2,I},xtick=data,ymin=0,ymax=105,
ytick={0,20,40,60,80,100},ylabel={Validated coverage (\%)},
tick label style={font=\footnotesize},label style={font=\footnotesize},
axis x line*=bottom,axis y line*=left,ymajorgrids=true,
grid style={gray!20},enlarge x limits=0.2,
nodes near coords,point meta=y,every node near coord/.append style={font=\scriptsize},
nodes near coords style={/pgf/number format/fixed,/pgf/number format/precision=1}]
\addplot[fill=blue!55,draw=blue!65] coordinates {'''+coords+r'''};
\end{axis}
\end{tikzpicture}
\caption{Conditional macro coverage over available units. Missingness and paired uncertainty are reported separately; bars are not a superiority test.}
\end{figure}
'''
    text+='\n| Contrast | Paired units | Difference (pp) | Bootstrap 95% interval (pp) |\n|---|---|---|---|\n'
    for name in ('I minus B2','I minus B0','I minus B1'):
        r=next((r for r in analysis['paired_differences'] if r['contrast']==name and r['metric']=='metrics.validated_rule_coverage'),None)
        if r:
            low,high=[100*x for x in r['unit_bootstrap_95_percentile_interval']]
            text+=f'| {name} | {r["paired_units"]} | {100*r["mean_unit_difference"]["value"]:+.2f} | [{low:+.2f}, {high:+.2f}] |\n'
    text+='\n*Table 3: Exploratory paired-unit contrasts; I minus B2 is primary. Secondary contrasts are descriptive, not additional confirmatory tests.*\n\n'
    text+='Missing-quality bounds for the full planned schedule were '+', '.join(f'{r["condition"]} [{100*r["lower"]["value"]:.1f}%, {100*r["upper"]["value"]:.1f}%]' for r in analysis['missing_quality_bounds'])+'. Bounds are separate from the conditional means and bootstrap intervals.\n\n'
    text+='### 5.3 Pooled-Suite Mutation Results\n\n'
    comparable=mutation['common_mutant_set_verified']
    text+=('The four PIT reports contain the same mutant identities. ' if comparable else 'A common mutant set was not verified for all four conditions; no comparable four-way mutation conclusion is made. ')
    text+='These results pool eligible tests across repetitions and exclude unsupported or reference-failing tests. They do not show per-run mutation variability. Calibration across midnight identified one mutant that replaces an explicit reference date with the wall clock; raw scores are retained, and a uniform labeled sensitivity subset excludes that branch for every condition.\n\n| Condition | Eligible tests | Raw killed / total | Uncovered | Other non-killed | Clock-stable killed / total |\n|---|---|---|---|---|---|\n'
    eligibility=strict_json((run/'mutation/manifest.json').read_text())['eligible_tests']
    for c in CONDITIONS:
        r=mutation['reports'][c]
        if r['status']=='ok':
            statuses=Counter(x['status'] for x in r['mutations'])
            stable=r.get('clock_stable')
            stable_cell=f'{stable["killed"]}/{stable["total"]}' if stable else 'Missing'
            text+=f'| {c} | {eligibility[c]} | {r["killed"]}/{r["total"]} | {statuses["NO_COVERAGE"]} | {r["total"]-r["killed"]-statuses["NO_COVERAGE"]} | {stable_cell} |\n'
        else:
            text+=f'| {c} | {eligibility[c]} | {r["status"]} | Missing | Missing | Missing |\n'
    text+='\n*Table 4: PIT generated-suite results. The last column is a calibration-defined clock-sensitivity subset, not the full score. Invalid tests are not repaired into mutation tests; a killed-mutant fraction is not equivalent to real-world fault detection.*\n\n'
    text+=('The same single clock-dependent mutant was excluded in all four sensitivity reports.\n\n' if mutation.get('clock_stable_subset_verified') else 'A common clock-stable subset was not verified; treat that sensitivity comparison as unresolved.\n\n')
    text+='### 5.4 Recorded Usage and Structural References\n\n| Condition | Attempts including retries | Recorded total tokens | Priceable attempts | Standard-rate estimate (USD) |\n|---|---|---|---|---|\n'
    for r in analysis['costs']:
        tokens=r['observed_token_totals']['totalTokenCount']
        price=r.get('standard_uncached_usd_estimate')
        text+=f'| {r["condition"]} | {r["attempts_including_retries"]} | {tokens if tokens is not None else "Missing"} | {r.get("attempts_with_priceable_usage",0)} | {price:.4f} |\n' if price is not None else f'| {r["condition"]} | {r["attempts_including_retries"]} | {tokens} | Missing | Missing |\n'
    text+='\n*Table 5: Observed main-run usage only. Standard uncached text-rate estimates use pricing checked on 2026-11-20; they are not invoices and do not reconstruct missing usage, discounts, or taxes.*\n\nReference text rates are from Google pricing [17].\n\n'
    links=[r for r in analysis['raw_observations'] if r['condition']=='I' and r['quality'] is not None]
    linked=sum(r['quality']['metrics']['structural_traceability']['numerator'] for r in links)
    denominator=sum(r['quality']['metrics']['structural_traceability']['denominator'] for r in links)
    text+=f'I had {linked}/{denominator} structurally resolvable, nonempty test references among successful outputs. This does not establish semantic correspondence. No 100%-versus-0% traceability claim is made against baselines without a separate rule catalog.\n\n'
    text+='''## 6. Validity, Audit History, and Limitations

An earlier 3.5 Flash-Lite pilot contained 148 records (43 B0, 34 B1, 71 I), all with empty input objects. Its substring coverage evaluator was invalid; the old scores and derived significance tests are excluded, not corrected retrospectively into this dataset. Historical files remain hash-indexed and unchanged. A transient HTTP 429 in that pilot was not evidence of a decision-table reasoning failure.

The new evaluator is still authored within this project. Agreement with Java and engineering controls does not replace independent requirement adjudication. The benchmark is small, synthetic, development-exposed, and incompletely representative. Known ambiguous domains fail closed, and the gold rubric covers a finite subset. Supplemental schema conventions constrain the task and may influence generated suites. Whole-trace oracle checking can penalize longer combined tests more sharply than isolated cases.

Conditional comparisons can be selected by schema, evidence, or service failures; completion and missing-quality bounds must be read with the averages. One model and five runs per unit do not establish transfer across models or production applications. Different request/token budgets confound component-level attribution. No isolated reconciliation mechanism, universal LLM weakness, or first-ever multi-technique workflow is established.

Mutation results use only reference-passing supported-oracle tests and pool repetitions. They therefore need the separate invalid-output and completion denominators; they are not an unbiased stand-in for all generated output. Equivalent mutants, real faults, independent human oracle labels, and a held-out benchmark remain unassessed. A masked annotation packet has blank labels unless a human reviewer actually completes it. Closest-work full-text gaps remain documented in the literature verification record.

## 7. Conclusion and Artifact Status

The study separates structured rule links from validated test behavior and reports an exploratory repeated executable comparison rather than reusing invalid legacy coverage. The observed differences apply to the declared model, interface conventions, rubric, missingness policy, and authored subjects. They do not justify general superiority or causal attribution to staging alone.

Main-run prompts, source snapshots, raw attempts, execution traces, analyses, mutation eligibility, and PIT reports are retained locally under the run manifest. A public archival deposit and completed independent human adjudication are not claimed. The next external-validity step is an independently reviewed held-out evaluation, not selecting favorable reruns from this benchmark.

## References
'''+references.strip()+'\n'
    text=text.replace('Main-run prompts, source snapshots, raw attempts',
                      f'Run identifier is `{run.name}`. Main-run prompts, source snapshots, raw attempts')
    return text


def main():
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument('run',type=Path)
    parser.add_argument('--apply',action='store_true')
    args=parser.parse_args()
    text=build(args.run)
    (args.run/'manuscript_v2_preview.md').write_text(text)
    if args.apply:
        backup=args.run/'prior_manuscript_audit'
        if not backup.exists():
            backup.mkdir()
            for name in ('manuscript_draft.md','manuscript_draft.tex','manuscript_draft.pdf'):
                shutil.copy(name,backup/name)
        Path('manuscript_draft.md').write_text(text)
    print('Applied completed-run manuscript.' if args.apply else 'Preview only; manuscript unchanged.')


if __name__=='__main__':
    main()
