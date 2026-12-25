# V2 run report

Run: `/Users/mhoang26ct/My Project/Testing Paper/experiment_results_v2/main_31_v2_01`

Exploratory synthetic-benchmark results. Missing jobs are not coverage zero. Conditional quality can be selected by service/schema failures; inspect completion first.

| Condition | Successful jobs / planned | Available units | Macro validated coverage | Java executed / generated in successful jobs | Oracle matches / executed |
|---|---|---|---|---|---|
| B0 | 58/60 | 12 | 70.65% | 321/321 | 302/321 |
| B1 | 57/60 | 12 | 77.58% | 287/287 | 273/287 |
| B2 | 59/60 | 12 | 72.96% | 318/318 | 305/318 |
| I | 45/60 | 12 | 78.18% | 253/253 | 248/253 |

## Primary paired contrast

I minus B2, mean paired-unit difference +6.49 percentage points; exploratory unit-bootstrap 95% percentile interval [-4.76, +19.83], 12 paired units. Repeats match within unit before averaging. This interval is descriptive, not proof of superiority or population representativeness.

## Completion statuses

```json
{
  "B0": {
    "ok": 58,
    "http_error": 1,
    "interrupted": 1
  },
  "B1": {
    "ok": 57,
    "http_error": 3
  },
  "B2": {
    "ok": 59,
    "http_error": 1
  },
  "I": {
    "stage1_http_error": 2,
    "ok": 45,
    "network_error": 1,
    "http_error": 2,
    "stage1_artifact_validation_error": 10
  }
}
```

## Boundaries

- Rule coverage is a finite authored rubric, not code coverage or exhaustive correctness.
- Execution and assertion correctness are separate. Empty/invalid generated records are never repaired.
- Conditional execution denominators cover returned schema-valid suites, not failed API jobs.
- Structural traceability is not semantic evidence grounding; no completed independent human annotation is assumed.
- One model and 12 development-exposed synthetic units limit generalization.
- Staging adds a call and token budget. No isolated reconciliation mechanism is established.
- PIT, when present, pools eligible repetitions by condition and must verify a common mutant identity set.
