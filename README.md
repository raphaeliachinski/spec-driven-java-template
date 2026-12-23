# Spec-Driven Java Template

A starting point for Java projects where every feature is specified and approved before any code is written, by people or by AI agents. It holds the rules, the templates and the checks, and no application code.

## Use it

1. On GitHub, choose **Use this template → Create a new repository**.
2. Follow [Repository setup](docs/repository-setup.md).
3. Replace this README with one about your project.

## Start here

| Document | What it is |
|---|---|
| [Mandatory requirements](docs/mandatory-requirements.md) | The rules every change must follow |
| [Repository setup](docs/repository-setup.md) | One-time steps after creating the repository |
| [Agent instructions](AGENTS.md) | How AI agents work in this repository |
| [Lessons learned](docs/lessons-learned.md) | Mistakes already made, and what prevents them |
| [Decisions](docs/adr/) | Why the architecture is the way it is |
| [Spec template](specs/_template/) | Copy this for each new feature |

## How a change gets in

1. Open an issue with acceptance criteria.
2. Create a branch, such as `feat/12-user-login`.
3. Write and approve `requirements.md`, then `design.md`, then `tasks.md`.
4. Build one task at a time, test first.
5. Review the diff and open a pull request with `Closes #12`.
6. Merge when CI is green.
