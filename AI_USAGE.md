# AI usage

Commit hashes up to fd03955 refer to the `original-history` branch, because the history of `main` was rewritten on 2 January 2027.

| Date | Tool and version | Purpose | Prompt (summary) | What was generated | What you changed and why | Commit hash |
|---|---|---|---|---|---|---|
| 2026-12-31 | Claude Opus 5.6 (Claude Code) | Planning | Explain the spec and what to do first | Work plan, `.gitignore` entry for course notes | TODO | 9c5c849 |
| 2026-12-31 | Claude Opus 5.6 (Claude Code) | Boilerplate | Help creating Owner | Fields, constructor, getters and setters | TODO | b29bb61 |
| 2026-12-31 | Claude Opus 5.6 (Claude Code) | Debugging | Fix the build and the missing name check | Java version changed to 21 in `pom.xml`, name check in `Owner`, this file, date correction in `DEVLOG.md` | Name check reverted in ffe71ef so I can write my own | 1320b3e, e3527f5 |
| 2026-12-31 | Claude Opus 5.6 (Claude Code) | Test scaffolding | Add more files | 3 test methods in `OwnerTest` | Reverted in ffe71ef so I can write my own | e3527f5 |
| 2027-01-01 | Claude Opus 5.6 (Claude Code) | Debugging | Restore the name check and tests, go back to Java 25 | Name check in `Owner` and 3 tests in `OwnerTest` restored from e3527f5 (AI-generated; 4cb489d has no [AI] tag), Java version changed to 25 in `pom.xml` | TODO | 4cb489d, 1209fc0 |
| 2027-01-01 | Claude Opus 5.6 (Claude Code) | Documentation | Add other required files | `README.md` outline, new rows in this file, date correction in `DEVLOG.md` | TODO | TODO |
| 2027-01-02 | Claude Opus 5.6 (Claude Code) | Boilerplate | Continue the project, finish Vet | Constructor, getters and setters in `Vet` (no validation) | TODO | 1134d78 |
| 2027-01-02 | Claude Opus 5.6 (Claude Code) | Planning and debugging | Complete the project | Work order, explanation of Variant A, cause of the Java 25 build error (no `javac` installed), `.gitignore` fix | TODO | ccb7203 |
| 2027-01-02 | Claude Opus 5.6 (Claude Code) | Boilerplate and test scaffolding | Do the Vet checks and tests for me | Null and blank checks in `Vet`, 3 test methods in `VetTest` | TODO | b56a32a |
| 2027-01-02 | Claude Opus 5.6 (Claude Code) | Test scaffolding | Continue other things | 4 test methods in `PetTest` | TODO | aba0597 |
| 2027-01-02 | Claude Opus 5.6 (Claude Code) | Documentation | Continue other things | Variant line in `README.md` | TODO | ab66a68 |
| 2027-01-02 | Claude Opus 5.6 (Claude Code) | Boilerplate and test scaffolding | Do whatever is allowed | `AppointmentStatus`, fields, constructor, getters and setters in `Appointment` (no validation), 1 test method | TODO | 0cfef70 |
| 2027-01-02 | Claude Opus 5.6 (Claude Code) | Boilerplate | Do whatever is allowed | 3 exception classes (no handler) | TODO | a58ce58 |
| 2027-01-02 | Claude Opus 5.6 (Claude Code) | Suggesting test cases | Do whatever is allowed | Checklist of work, test cases and video steps, kept outside the repository | TODO | n/a |
| 2027-01-02 | Claude Opus 5.6 (Claude Code) | Debugging | Review the project and fix the issues found | Null checks in `Appointment`, generated IDs, 201 on create, 404 when updating a missing record, owner check for pets, messages for invalid values, 5 test methods | TODO | 8644d6f, 6af78c7, 314d4f2, cd15d15 |
| 2027-01-02 | Claude Opus 5.6 (Claude Code) | Documentation | Fix the issues found in the history | Corrections in `DEVLOG.md`, note at the top of this file | TODO | This commit |
| 2027-01-02 | Claude Opus 5.6 (Claude Code) | Documentation | Continue | `@Operation` summaries on the 20 existing endpoints | TODO | e73f59f |
| 2027-01-02 | Claude Opus 5.6 (Claude Code) | Test scaffolding | Continue | 2 test methods in `OwnerControllerWebTest` | TODO | 0facce4 |
