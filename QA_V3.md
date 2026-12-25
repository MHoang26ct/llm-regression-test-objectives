# V3 scientific and document QA

Reviewed on 1 December 2026 by the implementation assistant. This is an
automated assistant audit and visual inspection, not independent human review.

## Outcome and evidence

The main study completed all 240 scheduled jobs on sixty bugs in forty-three
source families from three fixed projects. All nineteen stable candidates have
unchanged suites, triple fixed/buggy results, traces, complete focal repair diffs,
source/suite/repair hashes and explicit relevance rationales. All nineteen were
accepted; none remained uncertain. The five earlier decisions were preserved.

| Quantity | Verified result |
|---|---|
| B2 delivered detections | 12/120 jobs (10.0%); eight distinct bugs across two repetitions |
| I delivered detections | 7/120 jobs (5.8%); six distinct bugs across two repetitions |
| Equal-project paired I minus B2 | −4.17 percentage points |
| Source-family bootstrap 95% interval | [−11.11, +1.46] percentage points; 20,000 draws |
| Independent-family conservative 95% bound | [−51.65, +43.31] percentage points |
| Prespecified decision | Insufficient precision |
| Stable fixed-pass suites | B2 45/120; I 49/120 |
| Frozen-data integrity | All twenty-four checks pass |
| Main analysis status | Complete, no pending relevance audits |

The manuscript does not infer equivalence from sparse events, rank the workflows
as practically superior/inferior, or pool V2 and pilot evidence. Repetitions are
averaged inside bugs; source families are resampled within fixed projects.
The conservative bound's independence assumption and the unmet original 90%
power target are explicit. Coverage is conditional, with denominators44/47,
and is not substituted for detection. Standard-price equivalents are not invoices.

The central implementation limitation is visible in Results and Discussion:
111 of114 I artifacts lacked recognizable valid objective-ID references in the
lexical check. None was excluded or repaired. This is a comparison of code
delivery after a catalog stage, not proof of semantic objective coverage.

## Verification commands and records

- `python3 -m unittest -v test_v3 test_stats_v3`: all22 tests passed again during
  continuation. Pre-main evidence also records22 passed tests; five separate
  measurement controls passed before experimentation. Generated suites were not
  executed again during finalization.
- `python3 analyze_results_v3.py --phase main --bootstrap-draws 20000`: complete
  paired analysis. Source: `experiment_results_v3/main/analysis/summary.json`.
- `python3 supplement_v3.py`: all24 frozen-data integrity checks pass, all240
  rows retained, all context/suite/audit hashes match and both global caps hold.
- `python3 verify_manuscript_v3.py`: final checks cover exact source/analysis
  provenance, numeric table fragments, supplemental outcome agreement, citations,
  disclosures, earlier-artifact preservation and rendered-page geometry. The
  authoritative report is `experiment_results_v3/verification/final_verification.json`.
- Supplement PDF checks are recorded separately in
  `experiment_results_v3/verification/supplement_pdf.json`: all checks pass,
  five readable pages, no text outside page bounds.

The former shared manuscript and `export_ieee.py` still match the saved
pre-final preservation hashes. The frozen runner, evaluator, protocol and
statistical code remain unchanged. Presentation fixes affect only V3 support
code: valid display-math delimiters, proper Times/T1 setup, Unicode minus
rendering and natural figure width in TeX versus PDF point units.

## Figure QA

The Python/Matplotlib figure contains all sixty bugs and shows the exact paired
two-repetition detection-count categories, separately for each project. It
removes no observations and reports no inferential error bars because the bars
are complete observed category counts; the primary intervals are in Results.
The final physical width is252 TeX points (about88.6mm), placed at natural size.

| Panel | Role and unit | Uncertainty | Layout and rendered findings | Result |
|---|---|---|---|---|
| Single panel | Paired differences; bug with two repetitions;20 bugs/project | None for observed category counts; primary bootstrap/bound in main text | Single-panel alignment not applicable; collision audit0FAIL/0WARN; minimum glyph6.5pt | Pass |

Final figure source preflight has19 passes, two warnings and no failures.
One warning is absence of a TIFF raster: PDF/SVG are the intended vector outputs,
and the600-dpi PNG is a preview. The other is a static-parser false positive:
it reads the numerator252 from `252 / 72.27` as inches, reporting6400.8mm.
The final rendered geometry is251.0585 PDF points, or88.57mm, as measured in
the alignment record; the figure fits the actual IEEE column without rescaling
or an overfull box. Both warnings were reviewed. No raster submission format
has been claimed. The PDF glyph audit
has no text below5pt. Collision and font-size reports refer to the final PDF.
The complete chart and its appearance inside the manuscript were inspected:
legend order, colors, category direction, tick counts and labels agree with the
source CSV. Ties are explicitly described as potentially unsuccessful workflows,
with no equivalence interpretation. No biological or photographic image is used.

## Page-by-page visual inspection

Previews were rendered at1100px width and inspected one image at a time.
No clipping, overlapping text, missing glyph, detached caption or unreadable
scientific content was found. The manuscript has no overfull-box warning,
undefined reference or missing-character warning in the final TeX log.

| Document/page | Inspected material | Finding |
|---|---|---|
| Manuscript1 | Title, anonymous author, abstract, introduction, related work | Readable; abstract counts/intervals match the main record |
| Manuscript2 | Selection table, context, model/cap, execution and audit | Readable; commit identifier wraps and remains exact |
| Manuscript3 | Both estimator formulas, primary Results, full figure/caption | Math mode correct; final figure fits the column at natural size |
| Manuscript4 | Outcome/failure/resource tables, relevance example, adherence, discussion | No clipping; all numeric rows match saved analysis |
| Manuscript5 | Validity boundaries, conclusion, AI/availability statement, nine references | Readable; pricing URL and references present |
| Supplement1 | Selection, all selected IDs, holdout, context diagnostic | Readable;98 candidates and43 families explicit |
| Supplement2 | Prompts, budget and execution methods | Readable; caps and unknown-usage policy explicit |
| Supplement3 | Execution controls, inference and assumptions | Readable; units, family clustering and bound displayed |
| Supplement4 | Power, AI boundary, final counts and uncertainty | Readable; long outcome table begins with its header |
| Supplement5 | Repeated table header, remaining failures, resources, integrity and adherence | Readable; standard longtable continuation, no rows lost |

## Reproduction and remaining scientific boundaries

Some temporary checkout/tool files disappeared between sessions. Presentation
packages were restored locally. Candidate sources were fetched into a separate
review cache from exact upstream revisions and pinned Defects4J patches. All ten
candidate-case preflight/context hashes and five prior review source/repair
hashes matched. Provenance and zero-fuzz patch application logs are retained.
No paid generation, generated-test execution, eligibility decision or outcome
was repeated or revised by that restoration. Retained compiler diagnostics
were inspected without claiming a fresh compiler experiment.

The study remains a resource-limited retrospective comparison with fixed-source
input and a known focal class, one model/configuration and three libraries.
Benchmark memorization cannot be excluded. A catalog-specific causal benefit is
not identified because the second call and repeated context change together.
Independent human candidate/scientific review and author/affiliation/funding/
competing-interest information remain necessary before submission. No public
deposit, DOI, submission, upload, commit or push is claimed.
