"""Render manuscript content, never substitute scientific data. Requires pandoc."""

import re
import subprocess
import sys
from pathlib import Path

SOURCE = Path("manuscript_draft.md")
TARGET = Path("manuscript_draft.tex")


def latex(markdown):
    return subprocess.run(
        ["pandoc", "-f", "markdown+raw_tex", "-t", "latex", "--wrap=none", "--listings"],
        input=markdown, text=True, capture_output=True, check=True,
    ).stdout.strip()


def table(match):
    lines, number, caption = match.groups()
    rows = [[cell.strip() for cell in line.strip().strip("|").split("|")]
            for line in lines.strip().splitlines()]
    header, separator, *data = rows
    if not all(re.fullmatch(r":?-+:?", cell) for cell in separator):
        raise ValueError("Invalid Markdown table separator")
    if any(len(row) != len(header) for row in data):
        raise ValueError("Ragged Markdown table")
    # Simple pipe tables only; use Pandoc's AST if cells need escaped pipes.
    wide = len(header) > 4 or any("Bootstrap" in cell for cell in header)
    env, width = ("table*", r"\textwidth") if wide else ("table", r"\columnwidth")
    spec = "@{}" + " >{\\raggedright\\arraybackslash}X" * len(header) + " @{}"
    rendered = [" & ".join(latex(cell) for cell in row) + r" \\" for row in [header, *data]]
    return "\n".join([
        rf"\begin{{{env}}}[t]", r"\centering\footnotesize",
        rf"\caption{{{latex(caption)}}}\label{{tab:{number}}}",
        rf"\begin{{tabularx}}{{{width}}}{{{spec}}}", r"\toprule",
        rendered[0], r"\midrule", *rendered[1:], r"\bottomrule",
        r"\end{tabularx}", rf"\end{{{env}}}", "",
    ])


def pipeline(match):
    content, number, caption = match.groups()
    labels = [line.strip() for line in content.splitlines() if line.strip()]
    if not labels:
        raise ValueError("Empty pipeline")
    nodes = []
    for i, label in enumerate(labels):
        position = f", below=5mm of n{i-1}" if i else ""
        nodes.append(rf"\node[box{position}] (n{i}) {{{latex(label)}}};")
        if i:
            nodes.append(rf"\draw[-{{Stealth}}] (n{i-1}) -- (n{i});")
    return "\n".join([
        r"\begin{figure}[t]\centering",
        r"\begin{tikzpicture}[box/.style={draw, rounded corners=2pt,",
        r"text width=0.86\columnwidth, align=center, inner sep=4pt, font=\small}]",
        *nodes, r"\end{tikzpicture}",
        rf"\caption{{{latex(caption)}}}\label{{fig:{number}}}",
        r"\end{figure}", "",
    ])


def render(source):
    title = source.splitlines()[0].removeprefix("# ")
    abstract = source.split("## Abstract\n", 1)[1].split("**Keywords:**", 1)[0].strip()
    keywords = source.split("**Keywords:**", 1)[1].split("\n", 1)[0].strip().rstrip(".")
    body = "## 1. Introduction" + source.split("## 1. Introduction", 1)[1].split("## References", 1)[0]
    body = re.sub(r"(?m)^---\s*$", "", body)
    body = re.sub(
        r"(?m)^(#{2,4}) (.*)$",
        lambda m: "#" * (len(m[1]) - 1) + " " + re.sub(r"^\d+(?:\.\d+)*\.?\s+", "", m[2]),
        body,
    )
    body = re.sub(r"(?m)((?:^\|[^\n]+\|\n)+)\s*\*Table (\d+): ([^\n]+)\*", table, body)
    body = re.sub(r"```pipeline\n(.*?)```\s*\*Figure (\d+): ([^\n]+)\*", pipeline, body, flags=re.S)
    body = latex(body)
    body = re.sub(r"\\passthrough\{\\lstinline!([^!\n]{24,})!\}",
                  lambda m: r"\nolinkurl{" + m[1].replace(r"\_", "_") + "}", body)
    # A full commit hash must remain exact but may wrap within an IEEE column.
    body = re.sub(r"\\passthrough\{\\lstinline!([0-9a-f]{40})!\}",
                  lambda m: r"\nolinkurl{" + m[1] + "}", body)
    body = re.sub(r"\{\[\}(\d+)\{\]\}", lambda m: rf"\cite{{ref{m[1]}}}", body)
    if r"\begin{longtable}" in body:
        raise ValueError("Table lacks supported caption or pipe format")
    entries = re.findall(r"(?m)^- \[(\d+)\] (.+)$", source.split("## References", 1)[1])
    if not entries or len({n for n, _ in entries}) != len(entries):
        raise ValueError("Missing or duplicate references")
    if not set(re.findall(r"\\cite\{ref(\d+)\}", body)) <= {n for n, _ in entries}:
        raise ValueError("Citation has no reference")
    bibliography = "\n".join(rf"\bibitem{{ref{n}}} {latex(entry)}" for n, entry in entries)
    return rf"""\documentclass[conference]{{IEEEtran}}
\usepackage[T1]{{fontenc}}
\usepackage[utf8]{{inputenc}}
\usepackage{{amsmath,amssymb,booktabs,array,tabularx,tikz,pgfplots,listings,xurl}}
\pgfplotsset{{compat=1.18}}
\usetikzlibrary{{arrows.meta,positioning}}
\usepackage[hidelinks]{{hyperref}}
\lstset{{basicstyle=\ttfamily\footnotesize,breaklines=true,breakatwhitespace=false,columns=fullflexible,keepspaces=true,showstringspaces=false}}
\providecommand{{\passthrough}}[1]{{#1}}
\providecommand{{\tightlist}}{{\setlength{{\itemsep}}{{0pt}}\setlength{{\parskip}}{{0pt}}}}
\setlength{{\emergencystretch}}{{1em}}
\title{{{latex(title)}}}
\author{{Anonymous Author(s)}}
\begin{{document}}
\maketitle
\begin{{abstract}}
{latex(abstract)}
\end{{abstract}}
\begin{{IEEEkeywords}}
{latex(keywords)}
\end{{IEEEkeywords}}
{body}
\begin{{thebibliography}}{{{len(entries)}}}
{bibliography}
\end{{thebibliography}}
\end{{document}}
"""


def selfcheck():
    source = SOURCE.read_text()
    result = render(source)
    assert r"\begin{tabularx}{\textwidth}" in result
    assert r"\begin{lstlisting}" in result
    assert r"\begin{tikzpicture}" in result
    assert "100\\% test strength" not in result
    number = re.search(r"\| (\d[\d,.]*) \|", source)
    assert number, "Selfcheck needs a numeric table cell"
    modified = source[:number.start(1)] + "987654" + source[number.end(1):]
    label = re.search(r"```pipeline\n([^\n]+)", modified)
    assert label, "Selfcheck needs a source pipeline"
    modified = modified[:label.start(1)] + "SOURCE FIGURE SENTINEL" + modified[label.end(1):]
    changed = render(modified)
    assert "987654" in changed and "987654" not in result
    assert "SOURCE FIGURE SENTINEL" in changed and "SOURCE FIGURE SENTINEL" not in result
    print("Exporter selfcheck passed: source table and figure changes propagate.")


if __name__ == "__main__":
    if sys.argv[1:] == ["--selfcheck"]:
        selfcheck()
    elif sys.argv[1:]:
        raise SystemExit("Usage: python3 export_ieee.py [--selfcheck]")
    else:
        TARGET.write_text(render(SOURCE.read_text()))
        print(f"Generated {TARGET}")
