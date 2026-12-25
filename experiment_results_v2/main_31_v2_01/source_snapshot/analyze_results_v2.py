"""Exploratory v2 summaries: exact ratios; paired unit, not test/repeat, is analysis unit."""
import argparse
from collections import Counter, defaultdict
from fractions import Fraction
from itertools import combinations
from pathlib import Path
import random

from run_experiment_v2 import CONDITIONS, atomic_json, strict_json


def exact(value):
    return {"numerator": value.numerator, "denominator": value.denominator, "value": float(value)}


def ratios(quality, prefix=""):
    """Only explicit integer numerator/denominator metrics; never infer from rounded scores."""
    result = {}
    if not isinstance(quality, dict):
        return result
    if set(("numerator", "denominator")) <= quality.keys():
        n, d = quality["numerator"], quality["denominator"]
        if type(n) is int and type(d) is int and d > 0:
            result[prefix or "quality"] = Fraction(n, d)
    for key, value in quality.items():
        if isinstance(value, dict):
            result.update(ratios(value, f"{prefix}.{key}" if prefix else key))
    return result


def summarize(directory):
    directory = Path(directory)
    manifest = strict_json((directory / "manifest.json").read_text())
    jobs = manifest["schedule"]
    observed, raw, counts = {}, [], Counter()
    for job in jobs:
        path = directory / (job["job_id"] + ".json")
        result = strict_json(path.read_text()) if path.exists() else {"status": "not_run", "quality": None}
        quality = result.get("quality") if result["status"] == "ok" else None
        values = ratios(quality)
        observed[(job["unit"], job["condition"], job["repeat"])] = values
        counts[(job["condition"], result["status"])] += 1
        raw.append(dict(job, status=result["status"], quality=quality,
                        exact_ratios={key: exact(value) for key, value in values.items()}))
    units = sorted({job["unit"] for job in jobs})
    means, per_unit = {}, []
    for unit in units:
        for condition in CONDITIONS:
            metrics = defaultdict(list)
            for (uid, cond, repeat), values in observed.items():
                if uid == unit and cond == condition:
                    for key, value in values.items():
                        metrics[key].append(value)
            for key, values in metrics.items():
                mean = sum(values, Fraction()) / len(values)
                means[(unit, condition, key)] = mean
                per_unit.append({"unit": unit, "condition": condition, "metric": key,
                                 "observed_repeats": len(values), "mean_exact_ratio": exact(mean)})
    paired = []
    for left, right in combinations(CONDITIONS, 2):
        metrics = sorted({metric for unit, condition, metric in means})
        for metric in metrics:
            differences = []
            details = []
            for unit in units:
                # Match repeat IDs first; unequal completion cannot change pairing silently.
                repeats = sorted({repeat for uid, cond, repeat in observed if uid == unit})
                matched = [repeat for repeat in repeats
                           if metric in observed.get((unit, left, repeat), {})
                           and metric in observed.get((unit, right, repeat), {})]
                if not matched:
                    continue
                diff = sum((observed[(unit, right, r)][metric] - observed[(unit, left, r)][metric]
                            for r in matched), Fraction()) / len(matched)
                differences.append(diff)
                details.append({"unit": unit, "matched_repeats": matched, "difference": exact(diff)})
            if differences:
                rng = random.Random(20261119)
                samples = sorted(sum(float(rng.choice(differences)) for _ in differences) / len(differences)
                                 for _ in range(10000))
                paired.append({"label": "exploratory", "contrast": f"{right} minus {left}", "metric": metric,
                                "paired_units": len(differences), "unit_details": details,
                                "mean_unit_difference": exact(sum(differences, Fraction()) / len(differences)),
                                "unit_bootstrap_95_percentile_interval": [samples[249], samples[9749]],
                                "bootstrap_seed": 20261119, "bootstrap_draws": 10000})
    attempts = [strict_json(path.read_text()) for path in sorted(directory.glob("attempt-*.json"))]
    by_condition = {job["job_id"]: job["condition"] for job in jobs}
    costs = []
    for condition in CONDITIONS:
        rows = [row for row in attempts if by_condition.get(row["job_id"]) == condition]
        token_totals, known = {}, {}
        for field in ("promptTokenCount", "candidatesTokenCount", "thoughtsTokenCount", "totalTokenCount"):
            values = [row.get("usage", {}).get(field) for row in rows]
            valid = [value for value in values if type(value) is int and value >= 0]
            token_totals[field] = sum(valid) if valid else None
            known[field] = len(valid)
        costs.append({"condition": condition, "attempts_including_retries": len(rows),
                      "observed_token_totals": token_totals, "attempts_with_token_field": known,
                      "observed_duration_seconds": sum(row.get("duration_seconds", 0) for row in rows),
                       "usd": None, "usd_reason": "No verified model/date-specific pricing supplied; missing usage is not zero."})
        if manifest.get('config',{}).get('model') == 'gemini-3.1-flash-lite':
            billable = [(r.get('usage',{}).get('promptTokenCount'),r.get('usage',{}).get('totalTokenCount')) for r in rows]
            known_pairs = [(p,t) for p,t in billable if type(p) is int and type(t) is int and 0 <= p <= t]
            costs[-1].update(standard_uncached_usd_estimate=sum((p*.25+(t-p)*1.50)/1_000_000 for p,t in known_pairs) if known_pairs else None,
                             attempts_with_priceable_usage=len(known_pairs),pricing_checked='2026-11-20',
                             pricing_source='https://ai.google.dev/gemini-api/docs/pricing#gemini-3.1-flash-lite',
                             usd_reason='Invoice unavailable. Standard text-rate estimate covers observed usage only; caching, tier discounts, missing usage and taxes are not reconstructed.')
    completion = [{"condition": condition, "planned": sum(job["condition"] == condition for job in jobs),
                   "statuses": {status: count for (cond, status), count in counts.items() if cond == condition},
                   "quality_available": sum(row["condition"] == condition and row["quality"] is not None for row in raw)}
                  for condition in CONDITIONS]
    missing_bounds = []
    for condition in CONDITIONS:
        lower, upper, details = [], [], []
        for unit in units:
            planned = [j for j in jobs if j['unit']==unit and j['condition']==condition]
            if not planned:
                continue
            known = [observed[(unit,condition,j['repeat'])].get('metrics.validated_rule_coverage') for j in planned]
            values = [v for v in known if v is not None]
            lo = sum(values,Fraction()) / len(planned)
            hi = (sum(values,Fraction()) + len(planned)-len(values)) / len(planned)
            lower.append(lo); upper.append(hi)
            details.append({'unit':unit,'planned_repeats':len(planned),'known_repeats':len(values),'lower':exact(lo),'upper':exact(hi)})
        if lower:
            missing_bounds.append({'condition':condition,'lower':exact(sum(lower,Fraction())/len(lower)),
                'upper':exact(sum(upper,Fraction())/len(upper)),'unit_details':details,
                'interpretation':'Worst/best-case bounds for missing quality in [0,1], not imputations or confidence intervals.'})
    return {"label": "exploratory", "independent_unit": "benchmark unit; repeats nested within unit",
            "notes": ["Failures/not-run have missing quality, never zero.",
                      "Per-unit means average observed repeat ratios, not pooled test counts.",
                      "Contrasts match repeat IDs within unit, then weight paired units equally; no p-values.",
                      "Complete-pair summaries may be selected by failure; inspect completion before interpretation.",
                      "Only explicit integer numerator/denominator metrics are aggregated. Raw evaluator output retained.",
                      "No observed quality ratios means evaluator interface is pending or all observations missing."],
            "completion": completion, "costs": costs, "raw_observations": raw, "missing_quality_bounds":missing_bounds,
            "per_unit": per_unit, "paired_differences": paired,
            "metric_interface": "nested {numerator: int, denominator: int}; denominator > 0"}


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("run", type=Path)
    parser.add_argument("--output", type=Path, help="Optional new JSON path; default stdout")
    args = parser.parse_args()
    result = summarize(args.run)
    if args.output:
        if args.output.exists():
            parser.error("Output exists; refusing overwrite")
        atomic_json(args.output, result)
    else:
        import json
        print(json.dumps(result, indent=2, ensure_ascii=False, allow_nan=False))


if __name__ == "__main__":
    main()
