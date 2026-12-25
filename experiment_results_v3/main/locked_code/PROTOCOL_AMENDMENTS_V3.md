# V3 amendments and interruptions

## 2026-11-27: development process lifetime

The initial background shell lifetime was incorrectly set to 120 seconds. Three
development jobs completed, then Lang-17-r0-B2 was interrupted with a generation
intent recorded but no response persisted. `recover_interrupted_v3.py` finalized
that job as `harness_interrupted`, consumed its full reserved budget conservatively,
and issued no replacement request. The remaining scheduled pilot jobs completed
with a longer outer lifetime. This is a harness failure, not a model-quality
outcome. It remains visible in the end-to-end pilot denominator and is disclosed
separately. Main has not begun at this amendment.

Benchmark screening was also interrupted at 120 seconds. Incomplete preflight
records are preserved and their environment checks resumed. These operations
have no generated outcomes; no candidate is excluded merely for interruption.

## 2026-11-27: remove comment-level repair metadata before main

An input audit found tracker identifiers and explicit repair-location comments
inside public focal-class sources, including `LANG-882` in Lang-4 and
`Fix for LANG-59 ... START/END` in historical DateUtils sources. These comments
would contradict V3's restriction against target-issue and repair-location hints.

Before any main generation, the input transformation now removes **all** Java
comments uniformly, preserving string/character literals and every executable
token. Empty lines are removed. It does not select methods or inspect the patch
to decide which comments to remove. Both arms receive the identical transformed
class; there are no separate API-documentation inputs. The original 40,000-character
eligibility threshold is retained, so this does not enlarge the candidate pool.
Save both original focal-source and sanitized-context SHA-256 hashes in main.

Development prompts contained source documentation and used the earlier code
hash. Their artifacts and lock are retained unchanged. Development is not pooled
with main, and the tiny pilot's event rate is not treated as a reliable estimate
for the transformed main input. Planning uses broad rate/ICC sensitivity scenarios.

## 2026-11-27: class dependence and boundary-aware inference

Different historical bug IDs can share the same focal class. Main inference will
retain repetitions within bugs and resample focal classes within fixed projects,
with equal project weighting. A percentile bootstrap can collapse to zero width
when all observations are zero. Therefore, a practical superiority, inferiority,
or equivalence claim also requires corroboration by an independent-class
bounded-variable interval. Report the independence assumption and small-cluster
limitations. This additional guard and its low-power consequence are declared
before main; an insufficient-precision outcome is acceptable.

## 2026-11-27: source-family grouping across package migrations

The eligible pool contains related class implementations under `lang`/`lang3`
and `math`/`math3`. Main development exclusion and inference grouping therefore
normalize only these package-version segments. For example, a new-package
`LocaleUtils` is excluded when old-package `LocaleUtils` was a development case.
Refresh the outcome-blind pool to the first 20 eligible bugs under this rule;
all preflight checks are reused or completed, with no model call. Main generation
has not started. This prevents package renaming from creating nominally independent
source classes or an overly weak development holdout.
