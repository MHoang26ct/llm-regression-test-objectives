# D1 — Problem Statement

## Working title

**Technique-Aware LLM-Assisted Functional Test Design: Integrating Equivalence Partitioning, Boundary Value Analysis, Decision Tables, and State Transition Testing**

## Problem statement

Functional test design translates behavioural requirements into test conditions, test cases, expected outcomes, and execution steps. In practice, a single requirement may contain several test-design structures at once. Input constraints call for Equivalence Partitioning (EP) and Boundary Value Analysis (BVA), combinations of business conditions call for Decision Table Testing, and behaviour that depends on previous events or system status calls for State Transition Testing. Treating these structures independently can leave gaps at their interactions, whereas applying every technique without coordination can create duplicate or inconsistent test cases.

Large language models (LLMs) can assist with transforming natural-language requirements into test cases. However, a generated test suite is only useful when its cases are valid with respect to the specification, cover the relevant test-design rules, remain traceable to the requirement, and can reveal faults when executed. A generic request to generate test cases does not require the model to identify which black-box testing techniques apply, represent their rules explicitly, reconcile overlapping outputs, or distinguish valid tests from unsupported assumptions. Consequently, it is not yet established whether an explicit multi-technique workflow improves test-design quality over generic LLM prompting or prompts that apply only one technique at a time.

This study investigates a technique-aware LLM-assisted workflow for functional test design. Given a natural-language or semi-structured requirement, the workflow will: (1) identify applicable test-design techniques; (2) derive equivalence classes and boundary values, decision rules, and/or states and transitions as appropriate; (3) generate test cases from these intermediate artifacts; and (4) reconcile duplicates while preserving a link from every test case to its source requirement and test-design rule. The workflow is intended as decision support for testers, not as an autonomous replacement for test-engineering judgement.

The study will evaluate the workflow on a curated, reproducible benchmark of publicly available executable systems and associated behavioural artifacts. Each selected system or feature must provide a buildable execution environment, a usable behavioural specification such as API documentation, user-facing workflow documentation, or acceptance criteria, and a permissive license for research reuse. The benchmark will contain requirement units that exercise EP/BVA, Decision Table Testing, State Transition Testing, and hybrid cases. The exact systems will be selected using predefined eligibility criteria and documented before experimentation.

The proposed workflow will be compared with two baselines: generic LLM prompting for test-case generation and single-technique LLM prompting. Where an executable oracle is available, generated test cases will be implemented or mapped to executable tests and assessed using mutation analysis or known seeded faults. The main outcomes will be requirement coverage, technique-rule coverage, test-case validity, traceability completeness, redundancy, fault-revealing capability, generation cost, and latency. All model versions, prompt templates, decoding settings, executions, and human validation decisions will be preserved for reproducibility.

The central question is therefore not whether an LLM can produce plausible-looking tests, but whether explicit coordination of complementary black-box techniques produces test suites that are more complete, valid, traceable, and fault-revealing under a controlled evaluation. The study is bounded to requirement-driven black-box functional testing. It does not claim to evaluate source-code unit-test generation, security testing, performance testing, or unrestricted autonomous testing agents.

## Research objective

To design and empirically evaluate an LLM-assisted workflow that integrates EP, BVA, Decision Table Testing, and State Transition Testing for requirement-driven functional test design, compared with generic and single-technique LLM prompting.

## Provisional research questions

- **RQ1:** To what extent does the integrated workflow improve requirement and technique-rule coverage compared with generic and single-technique prompting?
- **RQ2:** How does the integrated workflow affect the validity, traceability, and redundancy of generated test cases?
- **RQ3:** Where executable systems are available, how does the integrated workflow affect fault-revealing capability compared with the baselines?
- **RQ4:** What failure modes arise when an LLM applies and combines multiple black-box testing techniques?

## Scope and boundary

- **Included:** requirement-driven black-box functional test design; EP, BVA, Decision Table Testing, and State Transition Testing; public and reproducible executable systems.
- **Excluded:** direct source-code unit-test generation, non-functional testing, security testing, proprietary systems, and claims that LLM output is correct without human or executable validation.

## Evidence note

The literature-backed statement of the research gap, the exact benchmark selection, and any claim of novelty will be finalized only after D2–D6. This document is a problem framing, not a claim that no prior integrated approach exists.
