"""Export manuscript Markdown as self-contained IEEEtran LaTeX (Overleaf)."""

import re
import subprocess
from pathlib import Path

SOURCE = Path("manuscript_draft.md")
TARGET = Path("manuscript_draft.tex")


def latex(markdown):
    return subprocess.run(
        ["pandoc", "-f", "markdown", "-t", "latex", "--wrap=none", "--no-highlight"],
        input=markdown, text=True, capture_output=True, check=True,
    ).stdout.strip()


def main():
    source = SOURCE.read_text()
    title = source.splitlines()[0].removeprefix("# ")
    abstract = source.split("## Abstract\n", 1)[1].split("**Keywords:**", 1)[0].strip()
    keywords = source.split("**Keywords:**", 1)[1].split("\n", 1)[0].strip().rstrip(".")
    body = source.split("## 1. Introduction", 1)[1].split("## References", 1)[0]
    # Main-text table stays legible in two columns; per-unit token data remain in CSV.
    lines = body.splitlines()
    start = next(i for i, line in enumerate(lines) if line.startswith("| Requirement Unit | Category | Gold Rules |"))
    end = next(i for i in range(start, len(lines)) if lines[i].startswith("*Table 3:"))
    compact = []
    for index, line in enumerate(lines[start:end]):
        if not line.strip():
            continue
        cells = [cell.strip() for cell in line.strip().strip("|").split("|")][:6]
        if index == 0:
            cells = ["Unit", "Type", "Gold", "B0", "B1", "I"]
        elif index > 1 and cells[0].startswith("`R"):
            cells[0] = cells[0][1:4]  # Full ID remains in benchmark manifest.
        compact.append("| " + " | ".join(cells) + " |")
    lines[start:end] = compact + [""]
    body = "# Introduction" + "\n".join(lines)
    body = body.replace(
        "*Table 3: Comprehensive rule coverage and token consumption across all 12 MTD-12 benchmark units.*",
        "*Table 3: Rule coverage across 12 units; per-unit token counts appear in the replication CSV.*",
    )
    body = body.replace("Unhandled `ConstraintViolationException` mapped to 400 by patch.", "Validation error mapped to 400.")
    body = body.replace("Unhandled `MethodArgumentTypeMismatchException` mapped to 400 by patch.", "Type conversion error mapped to 400.")
    body = body.replace(
        "an explicit `@ExceptionHandler({ConstraintViolationException.class, MethodArgumentTypeMismatchException.class})` returning HTTP 400 `ProblemDetail`",
        "handlers for both exceptions returning HTTP 400 `ProblemDetail`",
    )
    body = re.sub(r"(?m)^---\s*$", "", body)
    body = re.sub(
        r"(?m)^(#{2,4}) (.*)$",
        lambda m: "#" * (len(m[1]) - 1) + " " + re.sub(r"^\d+(?:\.\d+)*\.?\s+", "", m[2]),
        body,
    )
    body = re.sub(r"(?m)([^\n])\n([ \t]*[-*] |[1-9]\. )", r"\1\n\n\2", body)
    body = re.sub(r"(?m)([^\n])\n(> )", r"\1\n\n\2", body)
    body = latex(body)
    body = re.sub(r"\{\[\}(\d+)\{\]\}", lambda m: rf"\cite{{ref{m[1]}}}", body)

    table_pattern = re.compile(
        r"\{\\def\\LTcaptype\{none\}[^\n]*\n"
        r"\\begin\{longtable\}\[\]\{(?P<spec>@\{\}.*?@\{\})\}\n"
        r"(?P<content>.*?)\\end\{longtable\}\n\}\s*"
        r"\\emph\{Table (?P<number>\d+): (?P<caption>[^}]*)\}",
        re.S,
    )

    def table(match):
        contents = match["content"]
        contents = contents.replace("\\endhead", "").replace("\\endlastfoot", "")
        contents = contents.replace("\\bottomrule\\noalign{}", "")
        columns = match["spec"].count("\\arraybackslash")
        size = "\\tiny" if columns > 6 else "\\scriptsize"
        return (
            "\\begin{table*}[t]\n\\centering\n"
            rf"\caption{{{match['caption']}}}\label{{tab:{match['number']}}}" "\n"
            rf"{size}\setlength{{\tabcolsep}}{{2pt}}" "\n"
            rf"\begin{{tabular}}{{{match['spec']}}}" "\n"
            f"{contents.rstrip()}\n\\bottomrule\n\\end{{tabular}}\n\\end{{table*}}"
        )

    body, converted = table_pattern.subn(table, body)
    if converted != 4 or "\\begin{longtable}" in body:
        raise ValueError(f"Expected 4 converted tables; found {converted}")

    figure_pattern = re.compile(
        r"\\begin\{verbatim\}\n(?P<drawing>\+[-+]+\+.*?\\end\{verbatim\})\s*"
        r"\\emph\{Figure 1: (?P<caption>[^}]*)\}", re.S,
    )
    # Diagram is wider than one IEEE column: place it across both columns.
    body = figure_pattern.sub(
        lambda m: "\\begin{figure*}[t]\n\\centering\n\\scriptsize\n\\begin{verbatim}\n"
        + m["drawing"] + "\n" + rf"\caption{{{m['caption']}}}\label{{fig:pipeline}}" + "\n\\end{figure*}",
        body,
    )

    references = source.split("## References", 1)[1]
    entries = re.findall(r"(?m)^- \[(\d+)\] (.+)$", references)
    if len(entries) != 16:
        raise ValueError(f"Expected 16 references, found {len(entries)}")
    bibliography = "\n".join(rf"\bibitem{{ref{number}}} {latex(entry)}" for number, entry in entries)
    body = body.replace(r"\begin{verbatim}", r"\begin{lstlisting}").replace(
        r"\end{verbatim}", r"\end{lstlisting}"
    )

    document = rf"""\documentclass[conference]{{IEEEtran}}
\usepackage[T1]{{fontenc}}
\usepackage[utf8]{{inputenc}}
\usepackage{{amsmath,amssymb,booktabs,array,calc,graphicx,url,listings}}
\lstset{{basicstyle=\ttfamily\scriptsize,breaklines=true,breakatwhitespace=false,columns=fullflexible}}
\usepackage[hidelinks]{{hyperref}}
\providecommand{{\tightlist}}{{\setlength{{\itemsep}}{{0pt}}\setlength{{\parskip}}{{0pt}}}}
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
\begin{{thebibliography}}{{16}}
{bibliography}
\end{{thebibliography}}
\end{{document}}
"""
    TARGET.write_text(document)
    assert document.count(r"\begin{table*}") == document.count(r"\end{table*}") == 4
    assert document.count(r"\begin{thebibliography}") == 1
    print(f"Wrote {TARGET} ({converted} two-column tables, {len(entries)} references)")


if __name__ == "__main__":
    main()
