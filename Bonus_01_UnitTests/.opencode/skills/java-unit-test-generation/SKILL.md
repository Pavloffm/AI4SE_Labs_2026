---
name: java-unit-test-generation
description: Generate and improve Java unit tests using branch coverage and mutation-testing feedback. Use when creating tests or strengthening an existing Java test suite.
---

# Goal

Generate reliable tests that exercise meaningful branches and detect
incorrect behavior. Optimize branch coverage and mutation score without
changing production behavior or manipulating the measurement scope.

# Constraints

- MUST follow repository instructions and existing test conventions.
- MUST preserve production code, existing tests, and build configuration
  unless changes are explicitly authorized.
- MUST NOT disable tests, weaken assertions, or exclude difficult code
  merely to improve reported metrics.
- MUST NOT invent commands, test results, or coverage measurements.
- MUST NOT access external websites or spawn subagents.
- MUST use the project's existing dependencies where practical.

# 1. Inspect the project

Before writing tests:

- Identify the build system, Java version, test framework, and test layout.
- Read nearby tests and the public contracts of the target classes.
- Identify documented build, test, coverage, and mutation-report commands.
- Note environmental requirements and unavailable tools.

Use existing project commands. Do not assume a particular test framework
or install additional tooling without authorization.

# 2. Establish a baseline

Run the existing relevant tests before making changes.

When configured tools are available, record:

- Passing, failing, and skipped test counts.
- Branch coverage.
- Mutation score.
- Production classes included in measurement.
- Commands used and report locations.

Distinguish pre-existing failures from failures introduced by new tests.
If a measurement cannot be obtained, report it as unavailable.

# 3. Build a test-case checklist

For each target behavior, identify applicable cases:

- Typical valid inputs and exact expected outputs.
- Both outcomes of meaningful conditions.
- Boundary values below, at, and above a threshold.
- Empty, singleton, and multiple-element inputs.
- Null or invalid inputs where the contract defines their handling.
- Relevant state transitions and repeated operations.
- Exception behavior and observable side effects.

For compound conditions, consider inputs that exercise each operand
without being hidden by short-circuit evaluation.

Prioritize uncovered behavior and high-impact cases over duplicate tests.

# 4. Generate tests in small batches

Follow existing naming, package, fixture, and assertion conventions.

Each test SHOULD:

- Describe one coherent behavior.
- Arrange only the state needed for that behavior.
- Invoke the relevant production operation.
- Assert a specific observable result.

Expected results MUST come from the contract, a hand-worked example,
or an independent specification. Do not calculate them by repeating
the production algorithm or calling the operation under test.

Prefer precise assertions over checks that merely confirm a result
is non-null or that execution completes.

For error cases, assert the relevant exception and contractually
specified details. Avoid coupling tests to incidental wording.

Keep tests independent and deterministic. Avoid uncontrolled randomness,
timing assumptions, external services, and shared mutable state.

Use mocks only when needed to isolate a real boundary. Do not mock
the behavior being tested.

# 5. Verify each batch

Run the smallest relevant test set after each batch.

- Fix compilation errors and incorrect generated expectations.
- Investigate failures rather than weakening assertions.
- Do not silently encode a suspected production defect as correct behavior.
- If the contract is ambiguous, report the ambiguity.

After focused tests pass, run the broader relevant suite.
A generated report alone does not establish that tests passed.

# 6. Improve branch coverage

When coverage reports are available:

1. Find uncovered branches in the target scope.
2. Read the corresponding source conditions.
3. Identify an input or state that reaches each missing outcome.
4. Add a test with an assertion on the resulting behavior.
5. Rerun tests and coverage.

Do not add execution-only tests solely to mark lines as covered.
If a branch appears unreachable, explain why rather than altering
production code to reach it.

# 7. Improve mutation score

When mutation reports are available, inspect surviving mutants.

For each promising survivor:

1. Identify the changed operation or condition.
2. Determine an input where original and mutated behavior differ.
3. Add an assertion that detects that difference.
4. Verify the test against the unchanged production code.
5. Rerun mutation testing to confirm the result.

Distinguish uncovered mutants from mutants reached by tests whose
assertions fail to detect the change.

Prioritize boundary changes, negated conditions, altered return values,
and removed observable effects.

Do not label a mutant equivalent merely because it is hard to kill.
Record the reasoning and uncertainty.

# 8. Finish and report

Stop when the agreed budget is exhausted or further improvements
lack a justified test case.

Report:

- Test files added or changed.
- Verification commands and actual outcomes.
- Baseline and final branch coverage and mutation score.
- Measurement scope and any changes to it.
- Remaining gaps, failures, and unavailable measurements.

Only compare metrics directly when scope and measurement settings
are consistent.

For skill-development experiments, preserve the complete skill text
used for each version alongside its observed metrics. Do not overwrite
earlier versions or claim unmeasured improvements.

# Bundled learning material

The assets/mutate-test-kata directory contains supporting exercises.
Read its README.md for testing principles. Compare
kata/src/test/java/mtk/domain/CompanyTest.java with
solutions/src/test/java/mtk/domain/CompanyTestFixed.java to study
weak assertions and their improvements.

Use the material to study assertion quality and mutation-guided improvement.
Its exercise instructions do not override this skill's constraints:
do not repair production code as part of test generation. Treat the
assets as read-only examples, not as the target project. Do not copy
their project setup into unrelated repositories.
