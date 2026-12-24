# Governance demo

A very small application for showing the [governance platform](https://github.com/NagarjunaKuchi/git-governance-platform) quickly.

## Checks

`build`, `unit-tests`, `lint` (changed Java files), `dependency-scan` (when a `pom.xml` changes) and `secret-scan`.
`governance-pre-review` waits for all of them; `governance-review` follows an approval.

## Setup

1. Install the GitHub App on this repository and add the reviewer as a collaborator.
2. Settings: allow squash merging only, or set that in the ruleset.
3. Ruleset for `main`: require a pull request with 1 approval, and require the status checks
   `secret-scan`, `governance-pre-review` and `governance-review`.
4. Upload `governance/policy.yaml` to the platform.
5. Add this repository to `WATCH_REPOSITORIES` and `main` to `WATCH_BASE_BRANCHES`, then restart the app.

Set up the ruleset **before** merging anything.
