"""Statistical analysis of conference benchmark results (Stdlib only)."""

import json
import math
import random
import sys
from pathlib import Path

def mean(xs):
    return sum(xs) / len(xs) if xs else 0.0

def median(xs):
    if not xs: return 0.0
    s = sorted(xs)
    n = len(s)
    if n % 2 == 1:
        return s[n // 2]
    return (s[n // 2 - 1] + s[n // 2]) / 2.0

def std_dev(xs):
    if len(xs) < 2: return 0.0
    m = mean(xs)
    return math.sqrt(sum((x - m) ** 2 for x in xs) / (len(xs) - 1))

def bootstrap_ci(paired_diffs, n_boot=5000, alpha=0.05, seed=42):
    random.seed(seed)
    n = len(paired_diffs)
    boot_means = []
    for _ in range(n_boot):
        sample = [random.choice(paired_diffs) for _ in range(n)]
        boot_means.append(mean(sample))
    boot_means.sort()
    low = boot_means[int(n_boot * (alpha / 2))]
    high = boot_means[int(n_boot * (1 - alpha / 2))]
    return round(mean(paired_diffs), 3), round(low, 3), round(high, 3)

def paired_permutation_test(diffs, n_permutations=10000, seed=42):
    """Exact/Monte-Carlo paired permutation test for H0: mean difference == 0."""
    random.seed(seed)
    observed = abs(mean(diffs))
    n = len(diffs)
    count = 0
    for _ in range(n_permutations):
        # randomly flip signs
        permuted = [d if random.random() < 0.5 else -d for d in diffs]
        if abs(mean(permuted)) >= observed:
            count += 1
    return round(count / n_permutations, 4)

def cliffs_delta(xs, ys):
    """Cliff's delta effect size between paired arrays."""
    dominance = 0
    for x in xs:
        for y in ys:
            if x > y: dominance += 1
            elif x < y: dominance -= 1
    d = dominance / (len(xs) * len(ys))
    return round(d, 3)

def format_stats(data, key):
    vals = [row[key] for row in data]
    return f"{mean(vals):.3f} ± {std_dev(vals):.3f} (med: {median(vals):.3f})"

def main():
    if len(sys.argv) > 1:
        summary_path = Path(sys.argv[1])
    else:
        results_dir = Path("conference_results")
        runs = sorted(results_dir.glob("*/summary_metrics.json"))
        if not runs:
            print("No summary_metrics.json found in conference_results.")
            sys.exit(1)
        summary_path = runs[-1]

    data = json.loads(summary_path.read_text())
    print(f"=== Statistical Analysis of {summary_path} (n={len(data)} units) ===\n")

    b0_cov = [r["b0_cov_ratio"] for r in data]
    b1_cov = [r["b1_cov_ratio"] for r in data]
    i_cov = [r["i_cov_ratio"] for r in data]

    diff_i_b0 = [i - b0 for i, b0 in zip(i_cov, b0_cov)]
    diff_i_b1 = [i - b1 for i, b1 in zip(i_cov, b1_cov)]

    m_b0, low_b0, high_b0 = bootstrap_ci(diff_i_b0)
    p_b0 = paired_permutation_test(diff_i_b0)
    d_b0 = cliffs_delta(i_cov, b0_cov)

    m_b1, low_b1, high_b1 = bootstrap_ci(diff_i_b1)
    p_b1 = paired_permutation_test(diff_i_b1)
    d_b1 = cliffs_delta(i_cov, b1_cov)

    print("## Primary Outcome: Rule Coverage Ratio")
    print(f"- B0 (Generic):          {format_stats(data, 'b0_cov_ratio')}")
    print(f"- B1 (Single-Technique): {format_stats(data, 'b1_cov_ratio')}")
    print(f"- I  (Integrated):       {format_stats(data, 'i_cov_ratio')}")
    print()
    print("### Hypothesis Testing (Paired Permutation & Bootstrap 95% CI)")
    print(f"- I vs B0 (H1-1a): Mean Diff = {m_b0:+.3f} [95% CI: {low_b0:+.3f}, {high_b0:+.3f}], p = {p_b0}, Cliff's d = {d_b0}")
    print(f"- I vs B1 (H1-1b): Mean Diff = {m_b1:+.3f} [95% CI: {low_b1:+.3f}, {high_b1:+.3f}], p = {p_b1}, Cliff's d = {d_b1}")
    print()

    print("## Secondary Outcome: Token Consumption (Efficiency)")
    print(f"- B0 Tokens: {format_stats(data, 'b0_tokens')}")
    print(f"- B1 Tokens: {format_stats(data, 'b1_tokens')}")
    print(f"- I  Tokens: {format_stats(data, 'i_tokens')}")
    print()

    print("## Subgroup Breakdown by Logic Category (Mean Coverage Ratio)")
    categories = sorted(set(r["category"] for r in data))
    for cat in categories:
        sub = [r for r in data if r["category"] == cat]
        print(f"### Category: {cat} (n={len(sub)})")
        print(f"  - B0: {mean([r['b0_cov_ratio'] for r in sub]):.3f}")
        print(f"  - B1: {mean([r['b1_cov_ratio'] for r in sub]):.3f}")
        print(f"  - I:  {mean([r['i_cov_ratio'] for r in sub]):.3f}")
    print()

if __name__ == "__main__":
    main()
