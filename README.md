# Playwright + TestNG + BDD Framework (Java)

## Architecture Map

This repository is intentionally split into two top-level test-code areas:

- `framework/*` -> reusable automation platform components (production-style foundation)
- `learning/*` -> phase-wise learning and implementation exercises (`phase1` to `phase9`)

Think of it like this in real life:

- `framework` is your company test-automation engine.
- `learning` is your training lab where concepts are practiced phase-by-phase.

## Folder Responsibilities

### `framework` (core reusable code)

- `framework.config` -> configuration loading and profile overlay (`ConfigReader`)
- `framework.drivers` -> browser/page lifecycle (`DriverFactory`)
- `framework.pages` -> page objects for site flows (`HomePage`, `StorePage`, `MyAccountPage`, etc.)
- `framework.data` -> external data readers (`ExcelDataReader`)
- `framework.listeners` -> TestNG runtime behavior (retry, execution audit)
- `framework.reporting` -> custom report generation (`CustomHtmlReportListener`)
- `framework.utils` -> supporting helpers (`WaitUtils`, `SafeNavigation`, `ScreenshotUtils`)
- `framework.exceptions` -> framework-specific exceptions

Rule of thumb:

- If code is reusable across many phases/suites, it belongs in `framework`.
- If code exists mainly to teach/implement a specific phase objective, it belongs in `learning`.

### `learning` (phase-oriented implementation)

- `learning.phase1` to `learning.phase9` contain the teaching progression.
- Cucumber runners, hooks, step definitions, and phase-focused tests stay here.
- These packages consume `framework` components instead of re-implementing them.

## Features Location

Feature files are aligned to learning phases:

- `src/test/resources/features/learning/phase3`
- `src/test/resources/features/learning/phase4`
- `src/test/resources/features/learning/phase7`

## Execution Quick Start

Run full suite:

```bash
mvn clean test
```

Run BDD-only suite:

```bash
mvn test "-Dsurefire.suiteXmlFiles=testng-bdd-only.xml"
```

Run framework-only suite (pure BDD via framework runner):

```bash
mvn test "-Dsurefire.suiteXmlFiles=testng-framework-only.xml"
```

Included by default:

- `framework.bdd.runner.FrameworkCucumberTestNGRunner` — executes framework feature files with hooks and step definitions

Run Phase 3 JUnit runner directly:

```bash
mvn -q "-Dtest=learning.phase3.runner.CucumberTestRunner" "-Dheadless=true" "-Dsurefire.suiteXmlFiles=" test
```

Run Phase 4 JUnit runner directly:

```bash
mvn -q "-Dtest=learning.phase4.runner.Phase4CucumberRunner" "-Dheadless=true" "-Dsurefire.suiteXmlFiles=" test
```

Run Phase 7 JUnit runner directly:

```bash
mvn -q "-Dtest=learning.phase7.runner.Phase7CucumberRunner" "-Dheadless=true" "-Dsurefire.suiteXmlFiles=" test
```

## Retry and Reporting (Framework-Level)

- Retry behavior is centralized in `framework.listeners`.
- Custom HTML reporting is centralized in `framework.reporting`.
- Retry policy is configuration-driven via:
  - `test.retry.max`
  - `test.retry.enabled.groups`
  - `test.retry.apply.to.ungrouped`

Example:

If a known flaky test is tagged appropriately, retry can be applied without changing test code, and retry usage is captured in `target/surefire-reports/phase9-execution-audit.txt`.
