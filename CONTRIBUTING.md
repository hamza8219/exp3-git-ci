# Contributing guide

## Branch strategy
- `main` is always buildable and its CI is green. Nobody commits feature work directly to it.
- Create one short-lived branch per task from the latest `main`:

  | Prefix | Use | Example |
  |---|---|---|
  | `feature/` | new functionality | `feature/user-search` |
  | `fix/` | bug fix | `fix/null-email` |
  | `docs/` | documentation only | `docs/readme-update` |

- Merge into `main` only through a Pull Request (PR), then delete the branch.

## Commit messages
Use the form `type: short description` in the imperative mood, for example:

```
feat: add user search by username
test: cover blank keyword in user search
fix: return 404 when the user id does not exist
docs: describe the branch strategy
ci: run unit tests on every pull request
```

## Pull request process
1. Push your branch and open a PR to `main`; fill in the PR template.
2. The **CI** workflow must pass (build + unit tests).
3. A **human reviewer** reads the diff and approves or requests changes.
4. Merge with "Create a merge commit". If the PR has conflicts, merge `main` into your branch locally,
   resolve the conflicts, run `mvn test`, and push again.

## Working with AI tools
- AI may draft code, tests, PR summaries and first-pass review notes; its output is only a suggestion.
- The author must understand every line they submit; the human reviewer is responsible for approving it.
- Mark AI-assisted code with a `// AI-assisted` comment and disclose it in the PR template.
- Never paste passwords, API keys or tokens into a prompt, a commit or a PR.

## Secrets
Database passwords come from the `DB_PASSWORD` environment variable. Do not commit real passwords,
`.env` files or `application-local.yml` (they are listed in `.gitignore`).

## Run the tests
```
mvn test
```
