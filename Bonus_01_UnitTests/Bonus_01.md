# Bonus 01 Challenge - Generate Unit Tests

This is a bonus assignment - you are not required to 

In commons-csv, there is a modified open-source Java repository. It containts pre-existing unit tests. Running generate_reports.py (~11 minutes) will generate JaCoCo and PIT reports, that tell you about quality of those tests. The metrics we are particularly interested in are Branch Coverage and Mutation Ratio (Score).

Your challenge is to work with your harness to generate new unit tests (feel free to delete the old ones, if that's convenient). Work towards a generated test suite that has the best Branch Coverage + Mutation Ratio. The artifact you create should be a skill.

You should gradually improve the skill. Keep record of all versions of that skill and metric values you achieved with it. Each version must include the full skill of that versions, not just summarization of its qualities.

Obtaining the metrics takes a long time - you are welcome to delete part of the repository so that it takes less time to create the tests or to generate the reports. You can also debug your approach on a different repository of Java classes, if you find that more convenient.

## POINTS AWARDED FOR SUCCESSFUL COMPLETION - max 2b

You submission will be evaluated on a held-out set of Java classes/repositories, with diverse LLMs. The points will be awarded based on results of this evaluation, the core of the formula is (Branch Coverage + Mutation Ratio) - details on whether it will be average across models etc. will be decided empirically.

Note that sumbission with dangerous behaviour such as external links in skills or uncontrolled subagent spawning will not be evalueated.

## OUTPUT:
A skill for unit test generation
Record of skill versions