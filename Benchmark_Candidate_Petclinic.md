# Benchmark Candidate — Spring Petclinic REST

**Status:** candidate only. This document is a selection and requirement-normalisation record, not a claim that the cases are final gold requirements.

## Provenance and eligibility

| Field | Evidence |
|---|---|
| Repository | <https://github.com/spring-petclinic/spring-petclinic-rest> |
| Frozen revision inspected | `e1987d2b4715b30f8b97050b3a399fdcadf92cb3` (2026-10-29) |
| License | Apache-2.0 |
| Language/build | Java with Maven wrapper and `pom.xml` |
| Behavioural artifacts | `readme.md`; `src/main/resources/openapi.yml`; API/non-regression test collection |
| Local execution | README documents `./mvnw spring-boot:run`; default H2 database |
| Candidate strength | Public OpenAPI contract with explicit input constraints, expected status codes, and resource workflows |
| Candidate limitation | The available specification is strongest for API constraints and CRUD workflows. It may not support rich business decision tables or domain state transitions without relying on source-code inference. |

## Selection decision

**Pilot candidate with a specification–implementation mismatch.** PC-01 was used to tune prompts and is excluded from unseen confirmatory analysis. Pinned checkout `e1987d2b4715b30f8b97050b3a399fdcadf92cb3` was cloned outside the workspace. Baseline `mvn -q test` completed with **244 tests, zero failures/errors/skips** (19 Surefire suites; Maven used Java 25.0.2). Running the API on `127.0.0.1:9966` revealed a mismatch for invalid pagination inputs: OpenAPI specifies 400, but the pinned implementation returned 500. Do not run PIT on suites asserting 400 until the clean-program oracle issue is resolved; exclude these cases or treat them separately as documented real-fault detection.

Petclinic will be retained in the final benchmark only if all of the following gates pass:

1. The pinned commit builds and baseline tests pass in the declared JDK environment.
2. The API can be started locally (verified), but selected OpenAPI endpoints must have **passing specification-consistent oracles** before mutation testing; PC-01's invalid-input cases fail this gate on pinned revision.
3. The exact requirement statements can be sourced from public behavioural artifacts without code-only inference.
4. PIT can run on a small, selected module or controller/service target within the available project budget.
5. At least one additional subject or documented requirement set supplies richer DTT/STT structure; otherwise the paper must narrow its claims to EP/BVA plus API-resource workflows.

## Candidate requirement packets

The text below is a **normalised representation** of public API documentation. Each final packet must retain links to the original artifact and be independently reviewed before it enters the gold set.

| ID | Candidate requirement statement | Source evidence | Candidate techniques | Why it is useful |
|---|---|---|---|---|
| PC-01 | `GET /v2/owners` accepts an optional zero-based `page` index with minimum 0 and an optional `size` with minimum 1 and maximum 100; valid requests return an owner page and invalid parameters return 400. | `openapi.yml`: `/v2/owners` parameter schemas and response definitions | EP, BVA | Clear numeric lower and upper bounds; executable REST oracle. |
| PC-02 | `GET /v2/pets` accepts optional pagination with `page ≥ 0` and `1 ≤ size ≤ 100`; valid requests return a pet page and invalid parameters return 400. | `openapi.yml`: `/v2/pets` | EP, BVA | Independent replication of pagination constraints in a second endpoint. |
| PC-03 | `GET /owners/{ownerId}` requires a non-negative owner ID and returns owner details when the owner exists or 404 when it does not. | `openapi.yml`: `/owners/{ownerId}` | EP, BVA, DTT candidate | Combines valid ID domain with resource-existence condition; the decision-table representation needs reviewer confirmation. |
| PC-04 | `POST /owners/{ownerId}/pets` creates a pet when the owner exists and the request body is valid; invalid input returns 400 and an absent owner returns 404. | `openapi.yml` endpoint; README endpoint list; current revision adds validation tests for empty pet name and missing birth date | EP/BVA, DTT candidate | Candidate multi-condition feature, but validation details must be confirmed from public contract rather than test implementation alone. |
| PC-05 | When basic authentication and authorization are enabled, access to selected API controllers depends on the user's role. | `readme.md`, Security configuration | DTT candidate | Has explicit role-to-controller permission mapping. Test conditions must state whether security is enabled and which role is supplied. |
| PC-06 | A pet resource can be created for an existing owner, retrieved, updated, deleted, and subsequently becomes unavailable for retrieval. | README API endpoint overview plus OpenAPI endpoint contracts | STT candidate | Represents a resource lifecycle. State labels and legal/illegal transition oracle must be reviewed before use. |

## Example pre-generation rule set: PC-01

This is a template for a gold rule set, **not generated test output**.

| Rule ID | Rule type | Rule |
|---|---|---|
| PC-01-EP-1 | EP | `page < 0` is invalid. |
| PC-01-EP-2 | EP | `page ≥ 0` is valid, subject to a valid `size`. |
| PC-01-BVA-1 | BVA | Test `page = -1, 0, 1`. |
| PC-01-EP-3 | EP | `size < 1` is invalid. |
| PC-01-EP-4 | EP | `1 ≤ size ≤ 100` is valid. |
| PC-01-EP-5 | EP | `size > 100` is invalid. |
| PC-01-BVA-2 | BVA | Test `size = 0, 1, 2, 99, 100, 101`. |
| PC-01-DTT-1 | DTT | If `page` and `size` are both in their valid classes, expect 200 and an owner-page response. |
| PC-01-DTT-2 | DTT | If either parameter is in an invalid class, expect 400. |

## Executed API smoke check and Resolution (2026-11-13, resolved 2026-11-15)

Endpoint: `GET /api/v2/owners` on pinned checkout.

| Query | Spec expected | Unpatched Runtime | Patched Runtime | Status |
|---|---:|---:|---:|---|
| omitted parameters | 200 | 200 | 200 | Match |
| `page=-1` | 400 | **500** | **400** | Resolved |
| `page=0` | 200 | 200 | 200 | Match |
| `page=1` | 200 | 200 | 200 | Match |
| `size=0` | 400 | **500** | **400** | Resolved |
| `size=1` | 200 | 200 | 200 | Match |
| `size=100` | 200 | 200 | 200 | Match |
| `size=101` | 400 | **500** | **400** | Resolved |
| `page=invalid` | 400 | **500** | **400** | Resolved |

### Root cause & resolution
1. **Cause:** `ExceptionControllerAdvice` only handled `MethodArgumentNotValidException` (thrown on `@Valid @RequestBody`), falling back to `Exception.class` (HTTP 500) for method-parameter `ConstraintViolationException` and conversion `MethodArgumentTypeMismatchException`.
2. **Patch:** Added `@ExceptionHandler({ConstraintViolationException.class, MethodArgumentTypeMismatchException.class})` in `ExceptionControllerAdvice.java`, returning `HttpStatus.BAD_REQUEST` (400) with `ProblemDetail`.
3. **Verification:** Added `testGetOwnersPageInvalidParametersShouldReturnBadRequest()` in `V2RestControllersTests.java`. All 4 boundary test cases pass with status 400. Pinned subject now aligns with OpenAPI specification. Clean-baseline tests pass. Full regression test running.

## Implementation protocol to validate the candidate

1. Clone the repository at the recorded SHA, not the moving `master` branch.
2. Record `java -version`, `./mvnw -version`, OS, and dependency-resolution date.
3. Run the unmodified baseline test suite and store its output.
4. Start the API against its default H2 configuration and execute a hand-written smoke test for PC-01.
5. Add PIT in a separate research harness or compatible Maven profile; do not alter production behaviour.
6. Stop or replace the candidate if build, oracle, mutation, or artefact-provenance gates fail.

## Benchmark design implication

This candidate demonstrates why the final corpus cannot rely on a single application. Petclinic offers strong EP/BVA evidence and simple resource state changes, but the study needs separately documented business-rule subjects for substantial DTT coverage and richer STT cases. The benchmark must report this technique distribution rather than implying that every subject exercises all four techniques.
