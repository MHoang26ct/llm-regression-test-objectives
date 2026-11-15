"""Generate consolidated course deliverables and paper exports in PDF, DOCX, and LaTeX."""

import subprocess
from pathlib import Path

DELIVERABLES = [
    ("D1_Problem_Statement.md", "D1. Problem Statement"),
    ("D2_Search_Strategy_Draft.md", "D2. Search Strategy"),
    ("D2_Initial_Paper_Collection.md", "D2. Initial Paper Collection"),
    ("D3_Research_Proposal_v1.md", "D3. Research Proposal v1"),
    ("D4_PRISMA_Screening_Report.md", "D4. PRISMA Screening Report"),
    ("D5_Literature_Matrix.md", "D5. Literature Review Matrix"),
    ("D6_Literature_Review_Report.md", "D6. Literature Review Report"),
    ("D7_Variable_Definition_Sheet.md", "D7. Variable Definition Sheet"),
    ("D8_Hypothesis_Statement.md", "D8. Hypothesis Statement"),
    ("D9_Research_Proposal_v2.md", "D9. Research Proposal v2"),
    ("D10_Model_and_Pilot_Lock.md", "D10. Model Lock and Pilot Protocol"),
]

def main():
    base = Path(".")
    consolidated_md = base / "Full_Course_Deliverables_D1_D10.md"
    
    parts = ["# Complete Research Deliverables (10-Week Engineering Curriculum)\n\n"]
    parts.append("**Topic:** Technique-Aware LLM-Assisted Functional Test Design  \n")
    parts.append("**Evaluation Model:** Google Gemini 3.5 Flash-Lite (Direct REST API)  \n")
    parts.append("**Benchmark:** Multi-Technique Test Design Benchmark (MTD-12, 12 Executable Java Units)  \n\n---\n\n")

    for filename, title in DELIVERABLES:
        filepath = base / filename
        if filepath.exists():
            content = filepath.read_text(encoding="utf-8")
            parts.append(f"\n\n\\newpage\n\n# {title}\n\n")
            parts.append(content)
            parts.append("\n\n---\n")

    consolidated_md.write_text("".join(parts), encoding="utf-8")
    print(f"Generated {consolidated_md}")

    # Convert consolidated deliverables
    docx_out = base / "Full_Course_Deliverables_D1_D10.docx"
    pdf_out = base / "Full_Course_Deliverables_D1_D10.pdf"
    
    subprocess.run(["pandoc", str(consolidated_md), "--toc", "-o", str(docx_out)], check=True)
    print(f"Generated {docx_out}")

    subprocess.run(["soffice", "--headless", "--convert-to", "pdf", str(docx_out)], check=True)
    print(f"Generated {pdf_out}")

    print("\nAll submission packages compiled successfully.")

if __name__ == "__main__":
    main()
