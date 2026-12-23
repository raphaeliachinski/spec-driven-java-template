# Repository setup

Steps to do once, by hand, for every new project created from this template. Creating a repository from a template copies the files, not the GitHub settings.

## 0. Make it yours

- Replace the title and description in `README.md`.
- Read the mandatory requirements and remove what does not apply, such as the database rules in a project without one.
- Rename the package `com.example.app`, in `pom.xml` and in the test folder.
- Review the ADRs. If the project decides otherwise, mark them as superseded.

## 1. Protect `main`

In **Settings → Rules → Rulesets**, create a branch ruleset for `main`:

- Require a pull request before merging. Leave required approvals at 0 when you work alone, because GitHub does not let you approve your own pull request.
- Require these status checks: `Build and tests`, `Secret scan`, `Dependency scan` and `Pull request rules`.
- Block force pushes and restrict deletions.

On GitHub Free this works only in public repositories. A private repository needs GitHub Pro.

## 2. Turn on secret protection

In the repository's security settings, check that secret scanning and push protection are on.

In a personal account, these are available for public repositories. In a private one, the pre-commit hook and the CI scan are the protection you have.

## 3. Install the local hooks

Every clone needs this once:

```
pipx install pre-commit
pre-commit install
```

The hooks block commits that contain a secret, commits made on `main` or `master`, and commit messages that do not follow Conventional Commits.

## 4. Set up Claude Code

Install Superpowers:

```
/plugin install superpowers@claude-plugins-official
```

Turn on the sandbox, which limits what the agent's shell commands can write and reach. It is a setting of your machine, so the template cannot turn it on for you. Type `/sandbox` and choose **Sandbox commands, with regular permissions**.

Maven needs two exceptions, in `~/.claude/settings.json`:

```json
{
  "sandbox": {
    "filesystem": { "allowWrite": ["~/.m2/repository"] },
    "network": { "allowedDomains": ["repo.maven.apache.org"] }
  }
}
```

Tests with Testcontainers need Docker, which the sandbox may block. Approve that command when asked instead of turning the sandbox off.

The guard in `.claude/hooks/guard-git.sh` needs `jq`. Without it, the guard blocks every command and says why.

## 5. Decide before the first feature

Record each answer as an ADR:

- Java version, 17 or later (the template is set to 21)
- Framework and version, such as Spring Boot
- Database, if the project needs one
- Where it will run, and the monthly cost estimate

## What protects what

| Risk | Sentence in `AGENTS.md` | Enforced by |
|---|---|---|
| Commit to `main` | Yes | Git hook, `guard-git.sh`, GitHub ruleset |
| Secret in a commit | Yes | Git hook, CI |
| Agent reads `.env` or cloud keys | No | `.claude/settings.json`, sandbox |
| Vulnerable dependency | Yes | CI |
| Mixed layers | Yes | ArchUnit |
| Oversized or duplicated code | No | PMD |
| Agent changes its own rules | Yes | `.claude/settings.json` asks first |
| Prompt injection | Yes | Nothing fully. The sandbox and limited credentials reduce the damage. |

`.claude/settings.json` works only in Claude Code. Other agents need their own equivalent.

## What the scanners do not cover

Issues, issue comments and the wiki are not scanned by the hook or by CI. There, SEC-1 depends on whoever is writing.
