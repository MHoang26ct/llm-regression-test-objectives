"""One descriptive paired-outcome panel, drawn exclusively from final V3 data."""
import csv
import json
import os
import sys
from collections import Counter
from pathlib import Path

ROOT = Path(__file__).resolve().parent
sys.path.insert(0, str(ROOT / '.tools/python_v3'))
os.environ.setdefault('MPLCONFIGDIR', str(ROOT / '.tools/matplotlib_cache'))
import matplotlib
matplotlib.use('Agg')
import matplotlib.pyplot as plt


def draw():
    d = ROOT / 'experiment_results_v3/main/analysis'
    if json.loads((d / 'summary.json').read_text())['status'] != 'complete':
        raise RuntimeError('Figure requires the final audited main analysis')
    bugs = json.loads((d / 'paired_bugs.json').read_text())
    if any(r['repetitions'] != 2 for r in bugs):
        raise RuntimeError('Figure labels require exactly two repetitions per bug')
    projects = ['Lang', 'Math', 'Cli']
    scores = [-1, -.5, 0, .5, 1]
    counts = {p: Counter(r['difference'] for r in bugs if r['project'] == p) for p in projects}
    if any(sum(c.values()) != 20 for c in counts.values()):
        raise RuntimeError('Figure denominator no longer matches the locked design')
    plt.rcParams.update({'font.family': 'sans-serif', 'font.sans-serif': ['Arial', 'DejaVu Sans'],
        'font.size': 7, 'axes.labelsize': 7.5, 'xtick.labelsize': 7, 'ytick.labelsize': 7.5,
        'legend.fontsize': 6.5, 'axes.spines.top': False, 'axes.spines.right': False,
        'axes.linewidth': .6, 'svg.fonttype': 'none', 'pdf.fonttype': 42,
        'savefig.dpi': 600})
    # IEEE column is252 TeX points; Matplotlib uses72 PDF points per inch.
    fig, ax = plt.subplots(figsize=(252 / 72.27, 2.05))
    fig.subplots_adjust(left=.13, right=.98, bottom=.24, top=.76)
    colors = ['#A86932', '#E4C7A9', '#DCE0E3', '#A2BED3', '#3D6C91']
    labels = ['B2 +2', 'B2 +1', 'Tie', 'I +1', 'I +2']
    left = [0, 0, 0]
    for score, color, label in zip(scores, colors, labels):
        values = [counts[p][score] for p in projects]
        ax.barh(range(3), values, left=left, height=.55, color=color, edgecolor='white', linewidth=.5, label=label)
        left = [a + b for a, b in zip(left, values)]
    ax.set_yticks(range(3), projects)
    ax.invert_yaxis()
    ax.set_xlim(0, 20)
    ax.set_xticks([0, 5, 10, 15, 20])
    ax.set_xlabel('Number of bugs (20 per project)')
    ax.tick_params(axis='y', length=0)
    ax.tick_params(axis='x', length=3, width=.6)
    ax.spines['left'].set_visible(False)
    ax.legend(loc='lower center', bbox_to_anchor=(.5, 1.13), ncol=5,
              frameon=False, handlelength=.8, columnspacing=.9, handletextpad=.35)
    out = ROOT / 'figures_v3'; out.mkdir(exist_ok=True)
    fig.canvas.draw()
    qa_scripts = os.environ.get('NATURE_FIGURE_SCRIPTS')
    if not qa_scripts:
        raise RuntimeError('Set NATURE_FIGURE_SCRIPTS to the installed figure-audit scripts directory')
    sys.path.insert(0, qa_scripts)
    from audit_panel_alignment import require_matplotlib_panel_alignment
    require_matplotlib_panel_alignment(fig, json_out=str(out / 'paired_outcomes.alignment.json'),
        overlay_svg=str(out / 'paired_outcomes.alignment.svg'), tolerance_pt=1.5, strict=True)
    fig.savefig(out / 'paired_outcomes.pdf')
    fig.savefig(out / 'paired_outcomes.svg')
    fig.savefig(out / 'paired_outcomes.png', dpi=600)
    with (out / 'paired_outcomes.csv').open('w', newline='') as stream:
        writer = csv.writer(stream)
        writer.writerow(['project', 'paired_mean_difference', 'bug_count'])
        writer.writerows((p, s, counts[p][s]) for p in projects for s in scores)
    (out / 'paired_outcomes.contract.json').write_text(json.dumps({
        'claim': 'Observed paired detection differences retain bug-level replication and project identity.',
        'archetype': 'single-panel quantitative comparison', 'backend': 'Python matplotlib',
        'dimensions_inches': [252 / 72.27, 2.05], 'unit': 'bug with two paired repetitions',
        'uncertainty': 'None: complete observed category counts; primary intervals are reported in the manuscript.',
        'category_definition': 'I minus B2 accepted-detection count across two repetitions; ties need not be successful suites or equivalence.',
        'excluded_bugs': 0, 'source': 'main/analysis/paired_bugs.json'}, indent=2) + '\n')
    plt.close(fig)
    print(json.dumps({p: {str(s): counts[p][s] for s in scores} for p in projects}, indent=2))


if __name__ == '__main__':
    draw()
