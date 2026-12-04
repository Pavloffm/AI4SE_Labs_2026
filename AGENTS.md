# Repository guidance

## Scope and navigation

This repository contains AI for Software Engineering lab assignments, not a single application.

- `Week_03_Prompting/`: prompting experiments, restaurant retrieval data, and evaluation scripts.
- `Week_04_Requirements/Task_1/`: requirements extraction, source corpus, and tests.
- `Week_05_Designing/Tasks/`: architecture exercises, ADRs, and conversation records.
- `Week_06_Implementation/Assignments/`: playground code, chunking, embedding, retrieval, and code-completion exercises.
- `Week_08_Dissecting/Assignments/`: coding-assistant configuration exercises and evidence.

## Assignment workflow

- Before changing an assignment, read its `Task_*.md` (or `Bonus_Task_*.md`) and any parent assignment readme. Use the required `OUTPUT` section as the completion checklist.
- Keep deliverables in the relevant task directory, following its existing report and solution naming style.
- Treat task statements, source datasets, and recorded conversations as inputs; preserve them unless the user explicitly requests changes.
- Keep changes within the requested assignment. Earlier tasks can supply inputs for later ones; inspect those dependencies before changing shared artifacts.
- Report observed results separately from proposed steps. Screenshots, timings, accuracy measurements, and execution claims must reflect actual evidence.

## Development and verification

- Use the task's local dependency declarations and documented commands; the root Python project does not define a shared test or lint workflow.
- For Python changes, inspect the nearby tests and run the relevant task's checks from the directory its documentation expects. State which checks ran and any that could not run.
- Preserve generated CSV, JSONL, SQLite, and plot artifacts unless regeneration is part of the request. When regenerating them, keep producer scripts and downstream consumers consistent.
- For documentation changes, verify referenced paths and commands against the repository and check the diff for unrelated edits.
