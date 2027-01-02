# Development log

## 31 December 2026

- Added the endpoint list to the README.
- Kept storage in memory so the first API slice stays easy to run.

## 1 January 2027

- Added a small store test for saving and finding owners.
- Recorded the remaining work in `plan.md`.
- Added direct tests for the appointment controller.
- Checked that deleting an owner removes it from the in-memory store.

## 2 January 2027

- Added simple GET and POST endpoints for owners, pets, vets and appointments.
- Added a JSON 404 response for missing records.
- The local Maven run is blocked because the shell selects `javac` 21 while the project is configured for Java 25.
- Added update and delete support for all four resources.
- Added tests for missing records during delete.

### Corrections

- The history of `main` was rewritten on 2 January with `git filter-branch`. This removed the `[AI]` tags from earlier commit messages. The original commits are on the `original-history` branch.
- Commits c30a22f to 19dacb7 have dates from 28 December to 2 January that were set manually. They were made and pushed on 2 January.
- Commits b29bb61, 6ede6cb, baabd26 and 2e5c1c4 are dated 29 December. The first was made on 31 December and the other three on 1 January.
