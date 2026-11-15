# D10 — Model Lock and Pilot Record

## Model decision

**Primary model:** `gemini-3.5-flash-lite` through Google's direct Gemini API Free Tier.

- User selected and locked model on 2026-11-15.
- No OpenCode model, agent harness, or local inference participates in experimental generation.
- Record every response's `modelVersion`; it must match `gemini-3.5-flash-lite` for the primary comparison.
- Free Tier has quota/rate limits and may use submitted data to improve Google products. Inputs used so far are public Petclinic OpenAPI material only.
- Key stays outside workspace at `~/.config/testing-paper/gemini.key` (`0600`). Never log, copy, or commit key contents.
- HTTP 503 is an API availability failure. Retry at most once under current pilot script; log every attempt. Do not score failed requests as zero-quality outputs.

## Access/model smoke tests

| Model | Call | Result | Decision |
|---|---|---|---|
| `gemini-3.8-flash` | Model metadata | HTTP 200 | Model exists for key/project. |
| `gemini-3.8-flash` | Inference | HTTP 503 (high demand), then timeout | Not selected. |
| `gemini-3.6-flash` | Minimal inference | HTTP 200, output `OK` | Runs were variable; B0/B1 timed out in one later pilot. Not selected. |
| `gemini-3.5-flash-lite` | Minimal inference and pilot calls | HTTP 200 with returned version; intermittent HTTP 503 | Selected by user; retry/log availability errors. |

## Pilot evidence

All pilots use requirement PC-01 from Spring Petclinic REST OpenAPI at source commit `e1987d2b4715b30f8b97050b3a399fdcadf92cb3`. PC-01 is development data, not confirmatory benchmark data.

| Run | Model | B0 | B1 | I | Interpretation |
|---|---|---|---|---|---|
| `pilot_results/20261113T144214Z/` | `gemini-3.5-flash-lite` | 3 tests, 401 tokens | 6 tests, 610 tokens | 4 tests, 1,525 tokens across rule + test calls | I omitted `size=101`; B0/B1/I one run each. Explicit rule links did not ensure complete coverage. |
| `pilot_results/20261115T053602Z/` | `gemini-3.5-flash-lite` | — | — | I: 5 proposed rules + 4 tests, 1,858 tokens total | Structured JSON succeeded. Rule derivation merged invalid partitions; generation omitted `size=101` and default behavior. Explicit links resolved but were incomplete. Development-only.
| `pilot_results/20261113T143830Z/` | `gemini-3.5-flash-lite` | 3 tests | 6 tests | Rule-derivation call failed twice with HTTP 503 | Demonstrates intermittent availability, not quality failure. |

Pilot scripts and artifacts:

- `pilot_gemini.py` — direct REST API runner; two-call integrated condition; shared JSON schema; usage metadata; one retry for HTTP 429/503; request excludes API key.
- `pilot_results/` — all raw successful responses, errors, request bodies, timestamps, token counts and durations.
- `Pilot_PC01_Gemini.md` — manual interpretation and method limitations.

## Protocol decisions from pilot

1. **B0:** Generic requirement-to-test prompt. Output may optionally identify rule basis, but self-reported rule IDs are not the primary coverage measure.
2. **B1:** BVA-only prompt. Earlier pilot erroneously asked for both EP and BVA; script now instructs BVA only. Historical run remains marked invalid for B1 comparison.
3. **I:** Two direct API calls: (a) derive explicit applicable technique rules in JSON; (b) generate tests from those candidate rules, linking to rule IDs. Rules are model-generated candidates, not gold labels. Independent validation needed.
4. **Common evaluation:** Freeze an atomic gold-rule set before generation on each unseen requirement. Reviewers map all B0/B1/I cases to this same gold set. Compare validated rule coverage, validity and redundancy. Report I's explicit link correctness separately.
5. **Availability:** Preserve 503, timeouts, malformed outputs, schema failures, model version, request settings and token counts. Never treat outages as failed tests or exclude them silently.
6. **Fairness:** Same model, requirement artifact, allowed context, test schema, output-token ceiling, decoding controls where supported, and retry rule. I necessarily uses an extra call; report total calls, tokens and latency. Add a common test-budget analysis where feasible.
7. **Execution:** Generated expected results are hypotheses until tested. Run candidates on the clean subject. Keep specification–implementation mismatches as separate observed findings. Do not compute mutation score from tests that already fail the unmodified program.
8. **No confirmatory claims yet:** One public requirement cannot support generalization, inferential statistics, model ranking or superiority claims. PC-01 is excluded from confirmatory sample because it shaped the prompts.

## Next gate

- Finish a stable staged I pilot on PC-01 only as development data.
- Freeze gold-rules/rubric and output protocol.
- Select at least 12 unseen requirement units from oracle-clean, executable subjects, with DTT and STT evidence, before confirmatory calls.
- Then predeclare paired analysis unit, endpoint, exclusion rules, and retry limits.
