# Assessment by human lecturer

# Week 03 Prompting
- Awarded: 4.75b out of 5b
- Commentary: Breakdown below

## Task 1
- Awarded: 1b
- Commentary: ToT is an interesting choice (differs from frameworks that just structure prompts into sections); your implementation of STAR is interesting - usually, this tells you how to formulate prompt, in your case, you wrote a prompt telling LLM to structure its response in STAR way

## Task 2
- Awarded: 0.75b
- Commentary: could use some words here; inference times are not explicitly mentioned here, but I seem them used/discussed in Task 3, so okay; violin plot of individual inference times would have been nice; notice that predictions for line 67 try to solve an unsolvable problem

## Task 3
- Awarded: 1b
- Commentary: query execution time is a nice metric; once we establish an accurate SQL query generator, we might optimize towards a query generator that generates faster queries

## Task 4
- Awarded: 2b
- Commentary: visualisations and conclusions are nice; I appreciate that you plotted time distribution - as a violin plot, it might be interesting too; consider whether you can apply parametric tests first, then proceed to non-parametric ones

# Week 04 Requirements
- Awarded: 5b out of 5b
- Commentary: Breakdown below

## Task 1
- Awarded: 5b
- Commentary: output document has nice extra features - unresolved issues and review status - it is good for AI systems to expose their constraints; deterministic quality gate is a very nice feature - it is good to use such gates even in skills and tools, to immediately stop a model when it goes off rails; on the other hand, an LLM feedback would also be a good addition (so both deterministic and LLM would serve as feedback, maybe in different loops); usage of iteration cap is good; careful about restricting input extensions - you might end up losing important files in a different corpus; extracting per single file is great for not mixing up the documents, but increases API calls (it's a tradeoff, and can only be decided in a concrete situation); needs_human_review is a great way to keep humans in the loop; asserting model variance in build_graph is a cool detail; defense against prompt injection is nice (untrusted source data, not instructions); _md_escape is a nice touch; very cool that you also acted as a human-in-the-loop and tried to improve the output document; good that you also have tests
- Breakdown:

| SPEC | IS_MET | POINTS | COMMENTARY |
|---|---|---|---|
| ANS1. At least 3 agentic (LLM-invoking) nodes | Yes | 0.4 | |
| ANS2. At least 1 deterministic (non-AI) node | Yes | 0.4 | |
| ANS3. At least 1 feedback loop | Yes | 0.4 | |
| ANS4. At least 3 different LLM models | Yes | 0.4 | |
| ANS5. Implemented in Python's LangGraph framework | Yes | 0.4 | |
| OS1. Single structured document | Yes | 0.33 | |
| OS2. Unique identification of each requirement | Yes | 0.33 | |
| OS3. No (semantically) duplicate requirements | Yes | 0.33 | |
| OS4. Tracing - for each requirement, from which input documents was it derived? | Yes | 0.33 | |
| OS5. Each requirement should have a short descriptive name and a paragraph-long explanation | Yes | 0.33 | |
| OS6. Each requirement should have assigned its priority; priority scale should be explained in the document | Yes | 0.33 | |
| OS7. Consistency across requirements - consistent language and vocabulary, no semantically contradictive/conflicting requirements | Yes | 0.33 | |
| OS8. Completeness - Make sure not to ignore requirements from the input documents | Yes | 0.33 | |
| OS9. Blacklist - if an identified requirement is discarded because it is confiting, or nonsensical, it should also be recorded in separate section with explanation why it was discarded | Yes | 0.33 | |

# Week 05 Designing
- Awarded: 5b out of 5b
- Commentary: Breakdown below

## Task 1
- Awarded: 1.5b
- Commentary: you assumed the role of someone who knows exactly what they want, and the conversation with LLM followed this pattern, nice; just take care not be manipulated by LLM to making choices you do not want to or don't feel capable of making - sometimes you want to delegate or postpone a decision rather than immediately choosing an option

## Task 2
- Awarded: 1.5b
- Commentary: the ADR is nice; I like that its status is kept Proposed; in your reiteration you focused on content over structure, that's interesting - you wanted the content to actually be good; the Final Decision part should also feature reasoning - I found it in the comparison table, but it should be explicit and easily found

## Task 3
- Awarded: 2b
- Commentary: you don't seem to make explicit remarks about the skill being better/worse, except for some notes on improved structure etc.; in general, performing a complicated task and saving it as a skill should enable you to complete it again on another instance of the problem with less steps/less complicated prompts, with same or better quality; it also depend whether the task heavily relies on conversation with user or is more oriented towards autonomy; the skill is brief and relatively general - that might improve transferability across models/harnesses; the habit of storing completed (complex) tasks/sessions as skills and reusing them can help you create your own personal toolbox you can rely on