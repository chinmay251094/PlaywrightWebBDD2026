# Contributing Guide

## Purpose

This guide keeps the project structure clean and scalable as new tests, utilities, and learning phases are added.

## Core Principle

- Put **reusable framework logic** in `framework/*`.
- Put **phase-specific learning implementations** in `learning/*`.

Real-life analogy:

- `framework` = shared product library used by every team.
- `learning` = classroom exercises and phase-based labs.

## Where New Code Goes

### Framework area (`src/test/java/framework`)

- `framework.config` -> configuration/profile readers
- `framework.drivers` -> browser/context/page lifecycle
- `framework.pages` -> reusable page objects and page actions
- `framework.data` -> data readers/parsers (Excel, JSON, CSV, etc.)
- `framework.listeners` -> TestNG listeners and retry/audit controls
- `framework.reporting` -> reporting engines and report builders
- `framework.utils` -> focused technical helpers
- `framework.exceptions` -> custom framework exceptions
- `framework.bdd` -> framework-level BDD assets (runner, hooks, context, steps) executed by `testng-framework-only.xml`

Use this area when:

- The component is used (or expected to be used) by multiple phases/suites.
- The component reflects framework capability, not one teaching exercise.

### Learning area (`src/test/java/learning`)

- `learning.phase1` ... `learning.phaseN`
- phase-specific tests, runners, hooks, and step definitions
- incremental teaching implementations

Use this area when:

- The code exists for a specific phase objective.
- The implementation may be replaced/refined in later phases.

## Feature File Placement

Place feature files under:

- `src/test/resources/features/learning/<phase>`

Examples:

- `features/learning/phase3`
- `features/learning/phase4`
- `features/learning/phase7`

## Naming Conventions

- Class names: `PascalCase`
- Methods/fields: `camelCase`
- Constants: `UPPER_SNAKE_CASE`
- Packages: lowercase dotted notation
- Test methods: behavior-oriented names (what is validated, not just action performed)

Examples:

- Good: `validateInvalidLoginShowsError()`
- Avoid: `test1()` or `loginTest()`

## Writing New Page Objects

Checklist:

1. Add or update page object in `framework.pages`.
2. Keep selectors robust and intention-revealing.
3. Keep UI actions inside page methods, not spread across tests/steps.
4. Keep assertions in tests/steps unless page-level state checks are natural.

## Writing New Hooks/Steps/Runners

- Add to `framework.bdd` when building reusable framework-level BDD checks, or to `learning.phaseX` for phase-specific work.
- Reuse framework components instead of duplicating setup or utility logic.
- Update runner glue paths if new step/hook packages are introduced.

## Retry, Listener, and Reporting Policy

- Retry and listener behavior must remain in `framework.listeners`.
- Reporting logic must remain in `framework.reporting`.
- Configure behavior from properties/JVM args, not hardcoded values in tests.

## Do / Do Not

Do:

- Reuse existing framework components before creating new ones.
- Keep learning packages focused on pedagogy and phase progression.
- Keep commands and docs updated when package names/runners change.

Do Not:

- Add shared utilities to `learning.*`.
- Copy-paste page action logic into step definitions or tests.
- Put environment-specific constants directly in tests.

## Validation Before Submitting Changes

Run at minimum:

```bash
mvn -q test-compile
```

If you modified runners/listeners/suite config, also run:

```bash
mvn clean test
```

## Documentation Update Rule

When structure, runner names, or command patterns change, update:

- `README.md`
- `AUTOMATION_NOTEBOOK.md` (if learning flow or command examples are impacted)
- this `CONTRIBUTING.md` when conventions evolve

## Decision Tree: Where Should New Code Go?

Use this quick path:

1. Is the code reusable across multiple phases/suites?
   - Yes -> put it in `framework/*`
   - No -> go to step 2
2. Is it created mainly for a single phase learning objective?
   - Yes -> put it in `learning/phaseX/*`
   - No -> go to step 3
3. Does it control runtime behavior globally (retry/report/listeners/config)?
   - Yes -> put it in `framework.listeners`, `framework.reporting`, or `framework.config`
   - No -> go to step 4
4. Is it UI action abstraction for pages/components?
   - Yes -> put it in `framework.pages`
   - No -> go to step 5
5. Is it external data parsing/lookup?
   - Yes -> put it in `framework.data`
   - No -> place it in the most specific `learning.phaseX` package and revisit when reuse emerges.

Example decisions:

- "New reusable JSON test data loader" -> `framework.data`
- "Phase 4 only experimental step implementation" -> `learning.phase4.steps`
- "Suite-level flaky retry policy update" -> `framework.listeners`
