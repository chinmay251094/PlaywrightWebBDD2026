# Automation Architecture Source of Truth

## 1) Purpose and Scope

This document is the **authoritative reference** for the current automation framework architecture in this repository.

Use this document when:

- onboarding a new automation engineer,
- replicating the same architecture in a new project,
- reviewing PRs for architectural compliance,
- making framework-level design changes.

If implementation and this document diverge, update this document in the same change set.

---

## 2) Architectural Principles

1. **Separation of concerns**
   - Framework core and reusable components live under `framework.*`.
   - Phase/learning implementations live under `learning.*`.
2. **BDD-first execution model**
   - Behavior in feature files, implementation in step definitions, lifecycle in hooks.
3. **Single source of browser lifecycle**
   - Browser/session creation and teardown are centralized via `DriverFactory` usage through context classes.
4. **Config-driven behavior**
   - Runtime behavior (browser mode, retries, profile overlays, timeouts) is controlled from properties/JVM args.
5. **Diagnostics-first**
   - Failures capture screenshots, listeners generate audit + custom HTML report.
6. **Simplicity over over-engineering**
   - Avoid abstraction layers unless there is repeated usage or proven pain.

---

## 3) Technology Stack and Versions

From `pom.xml` (current):

- Java: `17`
- Maven Surefire: `3.2.5`
- Playwright Java: `1.52.0`
- TestNG: `7.10.2`
- Cucumber: `7.22.1` (`cucumber-java`, `cucumber-testng`, `cucumber-picocontainer`, `cucumber-junit-platform-engine`)
- JUnit Platform: `1.12.2` (used by JUnit-style Cucumber runners in learning package)
- Logging: `slf4j-api 2.0.16` + `logback-classic 1.5.16`
- Data: `poi-ooxml 5.3.0`
- Reporting JSON parsing: `jackson-databind 2.18.2`

---

## 4) Current Repository Architecture

## 4.1 Java Package Structure (Source of Truth)

### Framework layer (`src/test/java/framework`)

- `framework.config`
  - `ConfigReader`
- `framework.core`
  - `BaseTest`
- `framework.drivers`
  - `DriverFactory`
- `framework.pages`
  - `HomePage`
  - `StorePage`
  - `MyAccountPage`
  - `CartPage`
  - `ProductDetailsPage`
- `framework.utils`
  - `SafeNavigation`
  - `WaitUtils`
  - `ScreenshotUtils`
- `framework.data`
  - `ExcelDataReader`
- `framework.exceptions`
  - `FrameworkException`
  - `ConfigurationException`
  - `DataAccessException`
- `framework.listeners`
  - `RetryAnalyzer`
  - `RetryTransformer`
  - `ExecutionAuditListener`
- `framework.reporting`
  - `CustomHtmlReportListener`
- `framework.bdd`
  - `framework.bdd.context.FrameworkScenarioContext`
  - `framework.bdd.hooks.FrameworkHooks`
  - `framework.bdd.steps.FrameworkHomeSteps`
  - `framework.bdd.steps.FrameworkLoginSteps`
  - `framework.bdd.runner.FrameworkCucumberTestNGRunner`

### Learning layer (`src/test/java/learning`)

- `learning.phase1` (baseline scripts/tests)
- `learning.phase2` (non-BDD framework foundation tests)
- `learning.phase3` (initial BDD with static ThreadLocal context)
- `learning.phase4` (DI-based scenario context)
- `learning.phase5.runner` (TestNG Cucumber runners for phases)
- `learning.phase7` (data-driven flow + context/hooks/runner/steps)

## 4.2 Feature Structure (`src/test/resources/features`)

- `features/framework`
  - `framework-home-smoke.feature`
  - `framework-login-smoke.feature`
- `features/learning/phase3`
- `features/learning/phase4`
- `features/learning/phase7`

---

## 5) Runtime Execution Architecture

## 5.1 Suite Files

- `testng.xml`
  - mixed suite: phase2 + learning phase3/4/7 TestNG Cucumber runners
  - listeners: retry, execution audit, custom HTML report
- `testng-bdd-only.xml`
  - only learning BDD runners (phase3/4/7)
- `testng-framework-only.xml`
  - only framework BDD runner: `framework.bdd.runner.FrameworkCucumberTestNGRunner`

## 5.2 Default Maven Entry

Surefire default suite is `testng.xml` unless overridden with `-Dsurefire.suiteXmlFiles=...`.

---

## 6) End-to-End Flow (BDD Scenario)

Real-life analogy:  
Feature = recipe, Runner = kitchen scheduler, Hooks = prep/cleanup staff, Context = shared countertop, Steps = cook actions, Page Object = appliance controls.

Technical flow:

1. TestNG loads suite XML.
2. Runner class (`AbstractTestNGCucumberTests`) discovers feature files + glue.
3. Cucumber starts scenario.
4. `@Before` hook starts browser via scenario context (`DriverFactory`).
5. Step definitions call context -> page objects -> Playwright actions.
6. Assertions validate behavior.
7. `@After` hook captures screenshot on failure and stops driver.
8. TestNG listeners gather retry/audit/report artifacts.

---

## 7) Class-Level Responsibilities (Framework Core)

## 7.1 Driver and Core

- `DriverFactory`
  - Creates Playwright -> Browser -> Context -> Page.
  - Supports browser selection via config (`chromium|firefox|webkit`).
  - Applies viewport/timeouts from config.
  - Owns safe close order.
- `BaseTest`
  - TestNG `@BeforeMethod/@AfterMethod`.
  - Uses `DriverFactory`.
  - Captures failure screenshot for non-BDD tests.

## 7.2 Config and Utilities

- `ConfigReader`
  - Loads `config/config.properties`.
  - Resolves profile from JVM -> env -> file.
  - Overlays optional `config/config-<profile>.properties`.
  - JVM property override supported for each key.
- `SafeNavigation`
  - Retry wrapper for page navigation to reduce transient network flakiness.
- `WaitUtils`
  - Explicit visible wait helper.
- `ScreenshotUtils`
  - Saves failure screenshots under `target/screenshots/failures`.

## 7.3 Page Objects

- `HomePage`
  - open/home navigation, header/footer visibility checks.
- `StorePage`
  - search, title checks, add-to-cart flow, product selection.
- `MyAccountPage`
  - open/login/error/form-visibility helpers.
- `CartPage`
  - line count and quantity update checks.
- `ProductDetailsPage`
  - PDP visibility/content/add-to-cart checks.

## 7.4 Data and Exceptions

- `ExcelDataReader`
  - Reads `.xlsx` from classpath.
  - Normalizes values, caches sheet rows in memory.
  - Fetches row by key column/value.
- Custom exceptions separate framework/config/data failure semantics.

## 7.5 Listeners and Reporting

- `RetryAnalyzer` + `RetryTransformer`
  - Retry policy is config-driven and group-scoped.
  - Attached centrally (not per-test boilerplate).
- `ExecutionAuditListener`
  - Writes text audit report with totals, failed/skipped details, retry usage.
  - Output: `target/surefire-reports/phase9-execution-audit.txt`.
- `CustomHtmlReportListener`
  - Builds HTML report with TestNG summary + Cucumber JSON summary + screenshot links.
  - Output: `target/surefire-reports/custom-automation-report.html`.

---

## 8) Framework BDD Sub-Architecture

Current framework BDD components:

- Context: `FrameworkScenarioContext`
  - owns scenario `DriverFactory`, `Page`, lazy page objects (`HomePage`, `MyAccountPage`)
- Hooks: `FrameworkHooks`
  - start/stop scenario + screenshot-on-failure
- Steps:
  - `FrameworkHomeSteps`
  - `FrameworkLoginSteps`
- Runner:
  - `FrameworkCucumberTestNGRunner`
- Features:
  - `framework-home-smoke.feature`
  - `framework-login-smoke.feature`

Design rule:

- Step classes do not own locators.
- Context owns shared scenario objects.
- Hooks own lifecycle.
- Runner owns Cucumber wiring.

---

## 9) Parallelism and Isolation Strategy

- TestNG uses `parallel="methods"` in BDD suite sections.
- Each scenario creates its own driver lifecycle through context start/stop.
- `learning.phase3.context.BddContext` retains `ThreadLocal<DriverFactory>` due to static context design in that phase.
- `learning.phase4` and `framework.bdd` rely on DI contexts (preferred approach).

---

## 10) Configuration Contract (Current Keys)

From `config.properties`:

- `config.profile`
- `base.url`
- `browser`
- `headless`
- `slow.mo`
- `viewport.width`
- `viewport.height`
- `default.timeout.ms`
- `navigation.timeout.ms`
- `nav.retry.max`
- `nav.retry.delay.ms`
- `test.retry.max`
- `test.retry.enabled.groups`
- `test.retry.apply.to.ungrouped`

From `config-ci.properties` overlay:

- `headless=true`
- `slow.mo=0`
- reduced navigation retry values
- retry policy keys repeated for CI clarity

Rule:

- Missing required key -> `ConfigurationException`.

---

## 11) Artifacts Produced by Runs

- Cucumber JSON:
  - `target/cucumber-json/*.json`
- Cucumber HTML:
  - `target/cucumber-reports/*`
- Failure screenshots:
  - `target/screenshots/failures/*.png`
- Execution audit:
  - `target/surefire-reports/phase9-execution-audit.txt`
- Custom HTML consolidated report:
  - `target/surefire-reports/custom-automation-report.html`
- Standard surefire reports:
  - `target/surefire-reports/*`

---

## 12) Exact Replication Blueprint for Another Project

Use this section to clone architecture 1:1.

## 12.1 Bootstrapping

1. Create Maven Java 17 project.
2. Copy dependency + plugin model from current `pom.xml`.
3. Add suite XML files:
   - `testng.xml`
   - `testng-bdd-only.xml`
   - `testng-framework-only.xml`
4. Add base config:
   - `config/config.properties`
   - `config/config-ci.properties`
5. Add `logback-test.xml` and `junit-platform.properties`.

## 12.2 Package Skeleton

Create exact package categories:

- `framework.config/core/drivers/pages/utils/data/exceptions/listeners/reporting/bdd`
- `learning.phase1...phaseN`

## 12.3 Mandatory Class Roles

Replicate these class responsibilities exactly:

- `ConfigReader` profile overlay resolution contract
- `DriverFactory` lifecycle contract
- `ScenarioContext`-style per-scenario ownership
- `Hooks` screenshot-on-failure + guaranteed cleanup
- page-object-only locator ownership
- retry + reporting listeners registered in suite XML

## 12.4 Execution Wiring

- Register listeners in every active TestNG suite.
- Framework suite points only to framework BDD runner.
- Learning suites point only to learning runners/tests.

## 12.5 Validation Checklist

Run these to certify architecture replication:

1. `mvn -q test-compile`
2. `mvn test "-Dsurefire.suiteXmlFiles=testng-framework-only.xml" "-Dheadless=true"`
3. `mvn test "-Dsurefire.suiteXmlFiles=testng-bdd-only.xml" "-Dheadless=true"`
4. verify audit + custom HTML report files generated.

---

## 13) Governance Rules (Must Follow)

1. New reusable capabilities go to `framework.*`, not `learning.*`.
2. New feature behavior starts in `.feature` first, then steps.
3. No raw locators inside step definitions.
4. No static global page/context in new code.
5. Keep retry conservative; do not hide real product bugs behind retries.
6. Update this document whenever package boundaries, lifecycle, or suite wiring changes.

---

## 14) Known Intentional Design Decisions

- Both `learning` and `framework` BDD layers exist intentionally:
  - `learning` = training progression and historical phase path
  - `framework` = production-style reusable architecture path
- Some naming and class duplication across phases is accepted in `learning` by design.
- Framework layer remains intentionally simpler than a large enterprise plugin architecture (to reduce complexity and onboarding time).

---

## 15) Change Log Control for this Document

For any architecture-impacting PR, include:

- what changed,
- why changed,
- migration impact,
- rollback strategy.

This keeps this file trustworthy as the long-term **source of truth**.
