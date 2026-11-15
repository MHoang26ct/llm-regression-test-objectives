# PC-01 Gold Rules — Development Only

**Purpose:** independent rubric seed for prompt development. PC-01 is excluded from confirmatory sample because it has already been used in prompts and pilot review.

## Source and oracle boundary

- Source artifact: Spring Petclinic REST OpenAPI at commit `e1987d2b4715b30f8b97050b3a399fdcadf92cb3`, path `/v2/owners`.
- Published contract: `page` optional, zero-based, `minimum: 0`, default `0`; `size` optional, `minimum: 1`, `maximum: 100`, default `20`; valid request returns 200 owner page; invalid parameters return 400.
- Check on same code revision: `mvn -q test` passed **244 tests**, 0 failures/errors/skips.
- Local API smoke test: defaults and valid values returned 200; invalid page/size and malformed `page` returned **500**, not contract-specified 400. Treat this as a real subject defect / oracle mismatch. Do not claim tests pass clean implementation or include failing invalid cases in standard PIT score without a principled baseline resolution.

## Test units and technique selection

| Unit | Source ID | Logic | Technique | Rationale |
|---|---|---|---|---|
| U-PC01-PAGE | PC-01 | Ordered non-negative integer `page`, zero-based, no stated upper bound | BVA, 3-value | A numeric lower limit exists; BVA subsumes partitions for this ordered domain. |
| U-PC01-SIZE | PC-01 | Integer `size`, inclusive range 1–100 | BVA, 3-value | Explicit lower and upper limits; BVA covers valid and adjacent invalid partitions. |
| U-PC01-DEFAULT | PC-01 | Omission of optional query parameters yields defaults page=0, size=20 | Acceptance-criteria test | Defaulting is explicit behavior, not another numeric boundary. |
| U-PC01-TYPE | PC-01 | Non-integer query value conflicts with integer schema | Equivalence partition candidate | Only if API contract validation confirms malformed values belong to 400 response class; current runtime gives 500, so separate defect case. |

## Atomic gold rule inventory

Step size for integer pagination: **1**.

| Rule ID | Unit | Input/rule | Expected status from contract | 3-value coverage values |
|---|---|---|---:|---|
| G-PC01-PAGE-LOW | PAGE | page below minimum | 400 | `-1` |
| G-PC01-PAGE-MIN | PAGE | page at inclusive minimum | 200 | `0` |
| G-PC01-PAGE-ABOVE | PAGE | closest valid neighbour above minimum | 200 | `1` |
| G-PC01-SIZE-BELOW | SIZE | size below inclusive minimum | 400 | `0` |
| G-PC01-SIZE-MIN | SIZE | size at inclusive minimum | 200 | `1` |
| G-PC01-SIZE-ABOVE-MIN | SIZE | closest valid neighbour above minimum | 200 | `2` |
| G-PC01-SIZE-BELOW-MAX | SIZE | closest valid neighbour below maximum | 200 | `99` |
| G-PC01-SIZE-MAX | SIZE | size at inclusive maximum | 200 | `100` |
| G-PC01-SIZE-ABOVE | SIZE | size above inclusive maximum | 400 | `101` |
| G-PC01-DEFAULTS | DEFAULT | both optional parameters omitted | 200; response pagination metadata reflects page=0,size=20 | omitted |
| G-PC01-PAGE-TYPE | TYPE | page is not parseable as integer | 400 only under ASM-PC01-1 below; runtime mismatch noted | `invalid` |

**ASM-PC01-1:** An integer-typed OpenAPI query parameter with an invalid textual value is treated as an invalid request covered by the documented 400 response. Confirm this interpretation against API contract standards or leave TYPE out of primary gold-rule denominator.

## Scoring rules

- **Technique-rule coverage:** count a rule covered only when at least one generated test correctly exercises that rule **and** its expected status is contract-consistent. Calculate `covered / 11` for this development inventory only if all 11 are designated applicable before scoring; otherwise report sub-unit coverage denominators separately.
- **Requirement coverage:** check presence of tests for default behaviour, valid range values, and invalid boundary values. Do not infer coverage from number of cases.
- **Link correctness:** model-declared `rule_ids` must resolve to a rule above and match actual input plus expected result. Report self-declared link correctness separate from blind reviewer mapping.
- **Oracle status:** retain two outcome labels: `contract expected` and `observed on unmodified implementation`. Cases where they differ are subject faults; do not silently relabel expected result to match implementation.
- **Invalid-input isolation:** one invalid parameter per test; keep other supplied parameters valid.

## Pilot audit notes

- First Gemini 3.5 Flash-Lite I pilot omitted `size=101`, so it did not cover `G-PC01-SIZE-ABOVE`.
- It combined two size boundary values (1 and 100) in one rule reference in an earlier run; split rule coverage atomically to avoid overstating boundary coverage.
- A later rule-first I output merged invalid page and size into one generic rule. That fails atomic-rule completeness even if the generated test cases are separate.
- B0/B1 rule coverage must be reviewer-mapped to this same gold inventory; empty `rule_ids` is not itself zero coverage.
