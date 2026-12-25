# V3 execution plan

Started: 2026-11-27. Authority: the user's explicit instruction to conduct the
experiments and write the paper following `RESEARCH_DIRECTION_V3.md`.

1. **Completed:** provision and pin Defects4J and Java 11; reproduce one Lang
   fixed/buggy pair with maintainer triggering tests.
2. **Completed:** implement and validate a context extractor and an isolated dual-revision
   evaluator. Keep maintainer tests out of generated-test execution.
3. **Completed:** freeze development prompts, a fresh bounded request ledger, model settings,
   total per-job budgets, selection rules, stability checks, and a pilot schedule.
4. **Completed:** run the development pilot. Record every API attempt and every evaluation
   failure. Use it for feasibility and prospective precision/power simulation.
5. **Frozen; execution in progress:** before main generation, freeze the main sample, schedule, estimator, stopping
   rule, practical margin, and code/prompt hashes. Run once within the cap.
6. **In preparation:** analyze all scheduled jobs, preserving bug/project clustering. Verify related
   literature from primary full texts and write a separate V3 manuscript and PDF.
7. **Pending final main output:** verify artifact consistency, execution logs, and the manuscript's claims;
   update reproduction instructions and `HANDOFF.md`.

## Constraints

- Preserve all pre-existing V2 files and user changes. Do not commit or push.
- No billing configuration changes or purchases. Use the existing Gemini API
  integration only under a fresh explicit local cap. Model availability and
  provider limits must be checked; a local cap is not a provider quota.
- Main results cannot be manufactured, inferred from V2, or substituted with
  maintainer/synthetic-control outcomes.
- Smaller feasible samples must be reported as such, with uncertainty; a
  confirmatory conclusion or 90% power is not promised.
- No independent human adjudication can be claimed without its actual record.
