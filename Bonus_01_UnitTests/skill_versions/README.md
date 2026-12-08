# Skill versions

The active skill is `.opencode/skills/java-unit-test-generation/SKILL.md`.
Each version directory MUST retain the complete skill text used for that
version. Assets are pinned separately in `../PROVENANCE.md`.

| Version | Full skill | Branch coverage | Mutation score | Status |
| --- | --- | --- | --- | --- |
| v1 | [Full text](v1/SKILL.md) | 98.1236% → 98.5651% | 95.4595% → 96.5405% | [Experiment](v1/RESULTS.md): 11 added tests; no failures or errors |

For each experiment, record the target revision, measured classes,
pre-existing or generated suite, model, commands, test outcomes, report
locations, and metric settings. Record baseline and resulting metrics
separately. Do not compare percentages across different scopes as if they
were the same experiment.

The version snapshots are records, not additional installed skills.
Relative asset paths in a snapshot refer to the active skill's asset
directory. If assets change, preserve the previous asset version and
record which version each experiment used.
