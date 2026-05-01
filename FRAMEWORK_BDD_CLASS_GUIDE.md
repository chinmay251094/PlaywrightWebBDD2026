# Framework BDD Class Guide (Simple Technical Notes)

## Why this document

This guide explains every class in the `framework.bdd` package in plain technical language:

- what each class does,
- why similar/close classes both exist,
- how one scenario flows through them.

If you are asking "Why do we have these separate classes?", this is the answer.

## Quick mental model

BDD execution is split by responsibility:

1. **Feature** = business-readable test steps
2. **Runner** = tells Cucumber/TestNG what to run
3. **Hooks** = setup/cleanup per scenario
4. **Context** = shared scenario state
5. **Steps** = Java implementation of feature steps
6. **Page Objects** = actual browser actions/assertion helpers

This split avoids flaky tests caused by mixed responsibilities and shared state leaks.

---

## 1) `framework.bdd.runner.FrameworkCucumberTestNGRunner`

### Purpose

- Entry point for TestNG to execute framework BDD scenarios.

### Key responsibilities

- points to feature location: `features/framework`
- points to glue packages: `framework.bdd.steps`, `framework.bdd.hooks`, `framework.bdd.context`
- enables PicoContainer (`objectFactory = PicoFactory.class`) so context can be injected
- enables parallel scenario execution through TestNG `@DataProvider(parallel = true)`

### Why this class exists separately

- Runner should only configure execution.
- It should not contain step logic, setup logic, or browser logic.

---

## 2) `framework.bdd.hooks.FrameworkHooks`

### Purpose

- Lifecycle control before and after each scenario.

### Key responsibilities

- `@Before`: starts browser/session via context
- `@After`: captures screenshot on failure and closes browser/session

### Why this class exists separately

- Setup/teardown is cross-cutting concern.
- Keeping it out of step classes prevents duplication and missed cleanup (major flakiness source).

Real-life example:

- If cleanup sits in step classes and one step fails early, teardown may not run.
- With hooks, teardown always runs for every scenario.

---

## 3) `framework.bdd.context.FrameworkScenarioContext`

### Purpose

- Holds scenario-scoped shared objects.

### Key responsibilities

- owns `DriverFactory` and current `Page`
- lazily creates page objects (`HomePage`) only when needed
- guarantees one clean browser/page lifecycle per scenario

### Why this class exists separately

- Steps need shared state, but should not create driver/page repeatedly.
- Context centralizes state so multiple steps in same scenario use same browser session safely.

Real-life example:

- Step 1 opens home page.
- Step 2 checks header.
- Step 3 checks footer.
- All 3 steps must use the same page instance -> context provides that.

---

## 4) `framework.bdd.steps.FrameworkHomeSteps`

### Purpose

- Implements Gherkin steps in Java.

### Key responsibilities

- maps step text to Java methods using `@Given`/`@Then`
- calls page-object methods through scenario context
- performs assertions

### Why this class exists separately

- Steps should express test behavior.
- They should not own driver lifecycle or raw selectors.

This keeps step code readable and stable when UI selectors change.

---

## 5) `src/test/resources/features/framework/framework-home-smoke.feature`

### Purpose

- Human-readable business test definition.

### Key responsibilities

- defines scenario in Gherkin:
  - open home page
  - verify header visible
  - verify footer loaded

### Why feature file exists separately

- Non-Java stakeholders (QA/BA/product) can read behavior.
- Java implementation can evolve without changing behavior text unless requirement changes.

---

## How they work together (single scenario flow)

1. TestNG launches `FrameworkCucumberTestNGRunner`.
2. Cucumber reads `framework-home-smoke.feature`.
3. Before scenario, `FrameworkHooks.beforeScenario()` runs -> `FrameworkScenarioContext.start()`.
4. Step methods in `FrameworkHomeSteps` execute and use `context.getHomePage()`.
5. If failure happens, `FrameworkHooks.afterScenario()` captures screenshot.
6. Scenario ends, `context.stop()` closes browser resources.

---

## "Close classes" clarification

These classes look close because they are all in BDD pipeline, but they are not duplicates:

- **Runner** = configuration
- **Hooks** = lifecycle
- **Context** = shared state
- **Steps** = behavior implementation
- **Feature** = behavior definition

If you merge them into one place, maintenance becomes hard and flaky behavior increases (state leaks, duplicate setup, inconsistent cleanup).

---

## What to modify when requirements change

- New business behavior -> add/modify **feature** first.
- New step wording -> update **steps** mapping.
- New reusable UI action -> update **page object**.
- New scenario-level setup/cleanup rule -> update **hooks**.
- New execution-level configuration -> update **runner**.

This change strategy keeps framework simple, robust, and durable.
