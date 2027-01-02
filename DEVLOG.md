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
