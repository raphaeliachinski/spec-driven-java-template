#!/bin/bash
# Blocks Git commands that break FLOW-2 or skip the local checks.
# Exit code 2 stops the command and shows the message to the agent.
# If the input cannot be read, the command is blocked too.

block() {
  echo "Blocked: $1" >&2
  exit 2
}

command -v jq >/dev/null || block "guard-git.sh needs jq. Install it, for example with: brew install jq"
input=$(cat)
cmd=$(printf '%s' "$input" | jq -er '.tool_input.command') || block "guard-git.sh could not read the command."
dir=$(printf '%s' "$input" | jq -r '.cwd // "."')

git_word='(^|[^[:alnum:]_-])git([[:space:]]+-[^[:space:]]+([[:space:]]+[^-[:space:]][^[:space:]]*)?)*[[:space:]]+'
is_commit() { printf '%s' "$cmd" | grep -Eq "${git_word}commit([[:space:]]|\$)"; }
is_push() { printf '%s' "$cmd" | grep -Eq "${git_word}push([[:space:]]|\$)"; }
has() { printf '%s' "$cmd" | grep -Eq -- "$1"; }

is_commit || is_push || exit 0

branch=$(git -C "$dir" symbolic-ref --short HEAD 2>/dev/null)
if [ "$branch" = "main" ] || [ "$branch" = "master" ]; then
  block "you are on '$branch' (FLOW-2). First create a branch, in a separate command: git switch -c feat/<issue>-<description>"
fi

has '--no-verify' && block "--no-verify skips the secret scan (SEC-1)."
if is_push; then
  has 'push[^;&|]*[[:space:]:/+](main|master)([[:space:]]|$)' && block "never push to main or master (FLOW-2). Open a pull request."
  has 'push[^;&|]*[[:space:]](--force|-f)([[:space:]]|$)' && block "force push can destroy work. Ask the owner."
fi
exit 0
