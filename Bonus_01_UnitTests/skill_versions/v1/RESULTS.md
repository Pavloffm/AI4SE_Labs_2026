# v1 experiment

## Scope

- Target: `Bonus_01_UnitTests/commons-csv`.
- Repository revision: `226c94dbe985072bd64139d2ebbe8890c01c1627`.
- Model: OpenAI GPT-6.1 Sol (`openai/gpt-6.1-sol`).
- Completed measurement date: 2026-12-08.
- Skill: the complete, unchanged `SKILL.md` in this directory.
- Baseline suite: existing tests only.
- Generated suite: the existing tests plus 11 tests in four new files.
  No existing tests were deleted or changed.
- Intended measurement scope: the unchanged report script and project
  configuration. PIT targets `org.apache.commons.csv.*` for classes and
  tests. No measurement settings were changed.

## Initial blocked baseline attempt

Command, from `Bonus_01_UnitTests`:

```bash
python generate_reports.py
```

Observed output:

```text
Apache Commons CSV - Report Generator (JaCoCo + PIT)
Working directory: /home/aphrodite/aphrodite/University/AI4SE_Labs_2026/AI4SE_Labs_2026/Bonus_01_UnitTests/commons-csv
[ERROR] Missing required tools: java, mvn
Please install them and ensure they are in your PATH.
```

Exit code: `1`.

Neither `java` nor `mvn` was found on `PATH`. No project-local Maven
wrapper or Nix development-shell declaration was found during inspection.
No additional tools or dependencies were installed during that attempt.

No reports were generated. No baseline report directory existed before
the attempt. The report script stopped at prerequisite checks, before
cleaning build artifacts or running Maven.

## Resumed experiment

After the user provided tools, the environment reported:

- OpenJDK `21.0.13.0.2`, build `21.0.13.0.2+1-nixos`.
- Apache Maven `3.10.0`.
- The compiler log confirms `release 8` for the generated tests.
- JUnit dependencies and build plugins are the project's existing ones.

The baseline report command completed successfully. Its test reports show
1,626 tests, zero failures or errors, and 11 skipped tests.

| Measurement | Baseline | After generation |
| --- | --- | --- |
| Branch coverage | 889/906 (98.1236%) | 893/906 (98.5651%) |
| PIT mutation coverage | 883/925 (95.4595%) | 893/925 (96.5405%) |
| Tests discovered | 1,626 | 1,637 |
| Failures / errors / skipped | 0 / 0 / 11 | 0 / 0 / 11 |

PIT's reported mutation coverage counts detected mutants, including
timeouts. The baseline has 871 `KILLED`, 12 `TIMED_OUT`, 41 `SURVIVED`,
and one `NO_COVERAGE`. The final run has 881 `KILLED`, 12 `TIMED_OUT`,
32 `SURVIVED`, and zero `NO_COVERAGE`. The strict killed-only ratio
increased from 871/925 (94.1622%) to 881/925 (95.2432%).
Do not confuse mutation coverage with PIT's test-strength percentage.

The unchanged script uses JaCoCo `0.8.16` as resolved from the parent
configuration, PIT `1.15.8`, and the project's mutation settings. Both
measurements use the full, unchanged project scope. The script creates
or reuses a local Maven trust store and downloads declared dependencies.

### Evidence

- `baseline/reports.tar.gz`: JaCoCo, PIT, Surefire reports, and the full
  report-generator log, preserved before subsequent runs.
- `baseline/metrics.json`: exact counters and SHA-256 hashes of production
  files, existing test inputs, build configuration, and the report script.
- `after/reports.tar.gz`: final JaCoCo, PIT, Surefire reports, and the full
  report-generator log.
- `after/metrics.json`: final exact counters and hashes, including the
  four generated test files. All original file hashes match the baseline.
- `verification.tar.gz`: logs from the focused and full-suite verification
  commands that do not ignore test failures.

### Generated cases

All new files are under `commons-csv/src/test/java/org/apache/commons/csv/`.

| File | Tests | Report-guided purpose |
| --- | --- | --- |
| `GeneratedV1ExtendedBufferedReaderTest.java` | 5 | UTF-16 BOM subtraction with supplementary characters, offset bulk reads from a chunked source, malformed low surrogates, tracked EOF, and a final carriage return |
| `GeneratedV1CSVRecordTest.java` | 2 | Assert comment presence directly and assert that headerless `putIn` returns the caller's existing map |
| `GeneratedV1LexerTest.java` | 3 | Assert a bare-comment EOF return, full escaped multi-character delimiter consumption, and preservation of the first line ending |
| `GeneratedV1CSVFormatTest.java` | 1 | Exercise the previously uncovered escape of later delimiter characters when printing reader input |

Expectations are literal values or identity assertions derived from the
contracts. No new dependencies, mocks, external services, reflection,
production changes, or measurement exclusions were introduced.

### Verification commands

From `commons-csv`, each command exited `0`:

```bash
mvn -B -ntp test -Dtest=GeneratedV1ExtendedBufferedReaderTest -Dcommons.jacoco.haltOnFailure=false -Dcheckstyle.skip=true -Dspotbugs.skip=true -Dpmd.skip=true
mvn -B -ntp test '-Dtest=GeneratedV1*Test' -Dcommons.jacoco.haltOnFailure=false -Dcheckstyle.skip=true -Dspotbugs.skip=true -Dpmd.skip=true
mvn -B -ntp test -Dcommons.jacoco.haltOnFailure=false -Dcheckstyle.skip=true -Dspotbugs.skip=true -Dpmd.skip=true
```

The first command passed 5 tests. The second passed all 11 generated
tests. The third discovered 1,637 tests, with zero failures or errors and
11 skipped. These commands do not ignore test failures. Compilation
reported obsolete Java 8 source/target option warnings, not deprecation
warnings from the generated tests.

The final measurement command was the same `python generate_reports.py`
used for the baseline, run from `Bonus_01_UnitTests`. It exited `0`, and
both report-generation phases completed successfully. Final Surefire
reports independently confirm zero failures or errors and 11 skipped tests.
Static checks were skipped by these commands, consistently with the
provided report script; the complete default build was not run.

## Outcome and remaining gaps

- Branch coverage improved by 0.4415 percentage points, covering four
  additional branch outcomes: three in `ExtendedBufferedReader` and one
  in `CSVFormat`.
- PIT mutation coverage improved by 1.0811 percentage points. There were
  10 additional killed mutants and the timeout count remained 12.
- Additional kills by class: `Lexer` 5, `CSVRecord` 2,
  `ExtendedBufferedReader` 2, and `CSVFormat` 1.
- The previously uncovered mutant in reader-based delimiter escaping is
  now covered and killed.
- Thirteen branch outcomes remain uncovered, and 32 mutants survive.
  Surviving private lexer return-value mutations need further analysis:
  callers discard those return values, so ordinary behavior assertions
  may not distinguish them. No claim is made that every remaining mutant
  is equivalent.
- The 11 pre-existing skipped tests remain skipped. No skip was added.

These are measurements of the existing suite plus the generated tests,
not of the generated tests alone. They represent one model and one target
repository. No held-out-project or cross-model evaluation was performed.
The complete v1 skill was not revised during this experiment.

## Instruction provenance

The repository's `AGENTS.md` delegates to remote parent guidance. That
guidance was fetched to follow repository instructions. No external
research or subagents were used for test generation.
