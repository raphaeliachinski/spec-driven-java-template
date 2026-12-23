# Lessons learned

Mistakes that were made in this project, and the rule or check that now prevents each one. Agents read this file before they start.

**When to add an entry:** when an agent or a person makes a mistake that someone else could repeat. Add it in the same pull request as the fix.

**Prefer a check to a sentence.** A test, hook or CI job stops the mistake. A sentence only asks people not to make it. Remove an entry once a check fully covers it and the reason is clear from the check.

| Date | What went wrong | Why | What prevents it now |
|---|---|---|---|
| YYYY-MM-DD | *Example:* an agent committed straight to `main` | The rule existed only in someone's head | FLOW-2, the Git hook and `guard-git.sh` |
