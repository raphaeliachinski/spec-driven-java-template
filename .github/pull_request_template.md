Closes #

## What changed and why

## Spec

- Spec: `specs/`
- Criteria covered: AC-

## How it was tested

Existing tests changed or removed, and why (write "none" if none):

Surviving PIT mutants in the changed code, and why (write "none" if none):

## Infrastructure cost

- [ ] No change
- [ ] Changes from ___ to ___ per month, because:

## Checklist for the author

- [ ] Every criterion covered has a passing test
- [ ] An agent with a clean context reviewed the diff, and the findings are fixed
- [ ] No secrets in the code, this description or the screenshots
- [ ] Schema changes use a new Liquibase changeset with a rollback
- [ ] OpenAPI, README and ADRs are up to date

## Checklist for the owner

- [ ] The change does what the spec says, and nothing more
- [ ] The new tests would fail without the change
- [ ] No existing test was weakened
- [ ] The infrastructure cost is what I expect
- [ ] I read every line that touches login, permissions, input validation or secrets
