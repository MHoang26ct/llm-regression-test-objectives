"""Render only the separate V3 manuscript using the existing IEEE renderer."""
import argparse
import subprocess
from pathlib import Path

from export_ieee import render

ROOT = Path(__file__).resolve().parent


def export(compile_pdf=True):
    source = ROOT / 'manuscript_v3.md'
    target = ROOT / 'manuscript_v3.tex'
    rendered = render(source.read_text())
    # Set the legacy IEEE font encoding before the class selects Times in XeTeX.
    rendered = '\\RequirePackage[T1]{fontenc}\n' + rendered
    rendered = rendered.replace('−', r'\ensuremath{-}')
    rendered = rendered.replace(r'\usepackage[T1]{fontenc}',
                                '\\usepackage{graphicx}\n' + r'\usepackage[T1]{fontenc}', 1)
    target.write_text(rendered)
    if compile_pdf:
        subprocess.run(['tectonic', '--keep-logs', str(target)], cwd=ROOT, check=True)
    print('Rendered ' + target.name + (' and manuscript_v3.pdf' if compile_pdf else ''))


if __name__ == '__main__':
    p = argparse.ArgumentParser()
    p.add_argument('--tex-only', action='store_true')
    export(not p.parse_args().tex_only)
