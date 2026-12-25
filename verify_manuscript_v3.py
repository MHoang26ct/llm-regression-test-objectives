"""Verify numerical provenance, all scheduled outcomes and the compiled V3 paper."""
import json
import re
import sys
from pathlib import Path

from v3_common import ROOT, RESULTS, sha256, utc, write_json


def verify():
    d = RESULTS / 'main'
    source = (ROOT / 'manuscript_v3.md').read_text()
    tex = (ROOT / 'manuscript_v3.tex').read_text()
    facts = json.loads((RESULTS / 'verification/manuscript_facts.json').read_text())
    summary = json.loads((d / 'analysis/summary.json').read_text())
    supplement = json.loads((d / 'analysis/supplement.json').read_text())
    schedule = json.loads((d / 'schedule_lock.json').read_text())
    rows = json.loads((d / 'analysis/jobs.json').read_text())
    checks = {
        'completed_audited_main': summary['status'] == 'complete' and not summary['pending_relevance_audits'],
        'frozen_data_integrity': supplement['all_integrity_checks_pass'],
        'all_240_scheduled_jobs_retained': len(rows) == len(schedule['jobs']) == 240,
        'exact_manuscript_hash': sha256(ROOT / 'manuscript_v3.md') == facts['manuscript_sha256'],
        'exact_primary_summary_hash': sha256(d / 'analysis/summary.json') == facts['source_summary_sha256'],
        'exact_supplement_hash': sha256(d / 'analysis/supplement.json') == facts['source_supplement_sha256'],
        'every_numeric_table_row_matches': all(fragment in source for group in facts['required_numeric_fragments'] for fragment in group),
        'no_unfilled_scientific_placeholders': not re.search(r'\b(?:TODO|TBD|AUTHOR_INPUT_NEEDED|PLACEHOLDER)\b|results (?:are )?pending', source, re.I),
        'preserves_anonymous_author_convention': r'\author{Anonymous Author(s)}' in tex,
        'AI_and_audit_disclosure_present': 'automated and unblinded' in source and 'Independent human verification' in source,
        'resource_limited_power_disclosure_present': '90% target was not met' in source,
        'coverage_denominators_disclosed': 'Coverage-observed suites' in source and 'missing coverage is not assigned zero' in source,
        'catalog_comment_adherence_disclosed': str(facts['I_catalog_comment_issues']) + ' of ' in source,
        'effect_and_both_intervals_in_source': all(x in source for x in [
            f'{facts["effect_percentage_points"]:+.2f} percentage points',
            facts['ci95_percentage_points'], facts['conservative95_percentage_points']]),
        'all_expected_sections': all(('## ' + h) in source for h in [
            'Abstract', '1. Introduction', '2. Related Work', '3. Study Design',
            '4. Results', '5. Discussion and Threats to Validity', '6. Conclusion',
            '7. Artifact Availability and AI Disclosure', 'References']),
        'all_four_native_latex_tables': tex.count(r'\begin{tabularx}') == 4,
        'one_data_figure_included': r'\includegraphics{figures_v3/paired_outcomes.pdf}' in tex,
        'V2_not_used_as_main_evidence': 'V2 and the development pilot are preserved separately and are not pooled' in source,
    }
    body, refs = source.split('## References', 1)
    citations = set(re.findall(r'\[(\d+)\]', body))
    numbers = re.findall(r'(?m)^- \[(\d+)\]', refs)
    checks['reference_numbers_complete_unique_and_used'] = citations == set(numbers) and len(numbers) == len(set(numbers)) == 9
    checks['text_and_summary_detection_totals_match'] = all(
        sum(r['detection'] for r in rows if r['condition'] == c) == summary['summaries']['overall'][c]['detections']
        for c in ['B2', 'I'])
    extended = (ROOT / 'SUPPLEMENT_V3.md').read_text()
    checks['supplement_outcome_rows_match_main'] = all(
        f'| {p.capitalize() if p == "overall" else p} | '
        f'{summary["summaries"][p]["B2"]["detections"]}/{summary["summaries"][p]["B2"]["scheduled"]} | '
        f'{summary["summaries"][p]["I"]["detections"]}/{summary["summaries"][p]["I"]["scheduled"]} | '
        f'{summary["summaries"][p]["B2"]["stable_fixed_pass"]}/{summary["summaries"][p]["B2"]["scheduled"]} | '
        f'{summary["summaries"][p]["I"]["stable_fixed_pass"]}/{summary["summaries"][p]["I"]["scheduled"]} |'
        in extended for p in ['overall', 'Lang', 'Math', 'Cli'])
    preservation = json.loads((RESULTS / 'verification/pre_final_preservation.json').read_text())
    checks['prior_manuscript_and_exporter_preserved'] = all(
        sha256(ROOT / n) == expected for n, expected in preservation['hashes'].items())
    context_diagnostics = json.loads((RESULTS / 'verification/context_bytecode/metadata_explanation.json').read_text())
    checks['context_compiler_diagnostics_complete'] = (
        context_diagnostics['total_cases'] == 60 and context_diagnostics['all_nonidentical_explained_by_diagnostics'])
    checks['figure_source_has_all_sixty_bugs'] = sum(
        int(line.split(',')[-1]) for line in (ROOT / 'figures_v3/paired_outcomes.csv').read_text().splitlines()[1:]) == 60
    sys.path.insert(0, str(ROOT / '.tools/python_v3'))
    import fitz
    supplementary_pdf = json.loads((RESULTS / 'verification/supplement_pdf.json').read_text())
    checks['supplement_PDF_verified_and_current'] = (
        supplementary_pdf['all_pass'] and
        supplementary_pdf['source_sha256'] == sha256(ROOT / 'SUPPLEMENT_V3.md') and
        supplementary_pdf['pdf_sha256'] == sha256(ROOT / 'SUPPLEMENT_V3.pdf'))
    figure_collision = json.loads((ROOT / 'figures_v3/paired_outcomes.collision-audit.json').read_text())
    figure_text = json.loads((ROOT / 'figures_v3/paired_outcomes.text-audit.json').read_text())
    checks['figure_rendered_collision_audit_pass'] = (
        figure_collision['auditable'] and figure_collision['verdict'] == 'PASS')
    checks['figure_rendered_glyph_floor_pass'] = (
        figure_text['auditable'] and figure_text['minimum_found_pt'] >= 5 and not figure_text['below_minimum_count'])
    pdf = fitz.open(ROOT / 'manuscript_v3.pdf')
    pdf_text = '\n'.join(p.get_text() for p in pdf)
    checks['PDF_readable_and_nonempty'] = len(pdf) > 0 and len(pdf_text.split()) > 1000
    checks['PDF_has_results_conclusion_and_disclosure'] = all(t in pdf_text for t in ['RESULTS', 'CONCLUSION', 'AI DISCLOSURE'])
    checks['PDF_no_unfilled_placeholders'] = not re.search(r'\b(?:TODO|TBD|AUTHOR_INPUT_NEEDED|PLACEHOLDER)\b', pdf_text)
    clipping = []
    for page_no, page in enumerate(pdf, 1):
        for block in page.get_text('dict')['blocks']:
            for line in block.get('lines', []):
                for span in line.get('spans', []):
                    x0, y0, x1, y1 = span['bbox']
                    if x0 < -.5 or y0 < -.5 or x1 > page.rect.width + .5 or y1 > page.rect.height + .5:
                        clipping.append({'page': page_no, 'text': span['text'], 'bbox': span['bbox']})
    checks['PDF_no_text_outside_page'] = not clipping
    preview = ROOT / '.tools/qa_v3'; preview.mkdir(parents=True, exist_ok=True)
    for n, page in enumerate(pdf, 1):
        page.get_pixmap(matrix=fitz.Matrix(1100 / page.rect.width, 1100 / page.rect.width)).save(preview / f'page-{n}.png')
    log_path = ROOT / 'manuscript_v3.log'
    warnings = [line.strip() for line in log_path.read_text(errors='replace').splitlines()
                if 'Overfull' in line or 'undefined' in line.lower() or 'Missing character' in line] if log_path.exists() else []
    checks['TeX_no_missing_glyphs_or_undefined_references'] = not any('Missing character' in w or 'undefined' in w.lower() for w in warnings)
    checks['TeX_no_overfull_boxes'] = not any('Overfull' in w for w in warnings)
    report = {'verified_utc': utc(), 'all_checks_pass': all(checks.values()), 'checks': checks,
        'PDF_pages': len(pdf), 'PDF_extracted_words': len(pdf_text.split()),
        'PDF_clipping_findings': clipping, 'TeX_warnings_to_review': warnings,
        'section_word_counts': facts['section_word_counts'], 'facts': {k: facts[k] for k in [
            'scheduled_jobs', 'B2_detections', 'I_detections', 'effect_percentage_points',
            'ci95_percentage_points', 'conservative95_percentage_points', 'decision',
            'audit_candidates', 'audit_accepted', 'audit_uncertain', 'I_catalog_comment_issues']},
        'artifact_hashes': {f: sha256(ROOT / f) for f in [
            'manuscript_v3.md', 'manuscript_v3.tex', 'manuscript_v3.pdf', 'SUPPLEMENT_V3.md',
            'SUPPLEMENT_V3.pdf', 'README_REPRODUCE_V3.md', 'figures_v3/paired_outcomes.pdf']},
        'visual_QA': 'Page previews generated; human-readable agent inspection recorded separately in QA_V3.md.'}
    write_json(RESULTS / 'verification/final_verification.json', report)
    print(json.dumps(report, indent=2))
    if not report['all_checks_pass']:
        raise RuntimeError('Manuscript verification failed; see final_verification.json')
    return report


if __name__ == '__main__':
    verify()
