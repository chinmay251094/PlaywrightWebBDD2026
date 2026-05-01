# Enterprise Test Automation Notebook

**Program:** Playwright Java + TestNG + Cucumber BDD Mastery  
**Practice System:** `https://askomdch.com/`  
**Author:** Chinmay Bhagat  
**Mentor Track:** QA Automation Architecture (Phase-Based)  
**Notebook Version:** `v2.1`  
**Last Updated:** `2026-04-18`

---

## How To Use This Notebook

This notebook is designed as a long-term, revision-friendly academic record of your framework journey:

- Capture concepts in plain language and production context.
- Keep implementation standards explicit and reusable.
- Track practical tasks and outcomes per phase.
- Maintain a stable, evolving test case bank for automation reuse.

Treat this as your personal lab journal: concise theory, validated patterns, and lessons learned.

---

## Curriculum Map (Locked Learning Sequence)

1. **Phase 1:** Playwright Java Fundamentals (Refresh + Standardization)
2. **Phase 2:** Framework Foundation (Without BDD)
3. **Phase 3:** Introduction to BDD (Cucumber)
4. **Phase 4:** Playwright + Cucumber Integration
5. **Phase 5:** TestNG Integration
6. **Phase 6:** Advanced Framework Design
7. **Phase 7:** Data-Driven Testing
8. **Phase 8:** Custom Reporting
9. **Phase 9:** TestNG Listeners & Advanced Features
10. **Phase 10:** Advanced Topics (Parallel + CI/CD + Scale)

---

## Phase 1 Notebook Entry

### 1) Learning Objective

Establish reliable, maintainable Playwright Java test fundamentals before introducing framework abstractions:

- Maven project setup with production-ready dependencies.
- Browser/context/page lifecycle management.
- Stable element interactions and assertions.
- Wait strategy based on Playwright auto-waiting and explicit locator waits.
- Clean, readable, and review-friendly test design.

### 2) Core Concepts (Simple + Practical)

- **Playwright runtime:** Initializes automation engine and browsers.
- **Browser context isolation:** Each test gets a clean session to avoid cross-test side effects.
- **Locator-first approach:** Use resilient selectors and assert visibility/state.
- **Assertion-driven testing:** Every user action must produce a meaningful validation.
- **Deterministic cleanup:** Ensure page/context/browser close even when tests fail.

### 3) Standardized Project Structure (Phase 1)

```text
PlaywrightWebBDD/
 ├─ pom.xml
 ├─ testng.xml
 └─ src/
    └─ test/
       └─ java/
          └─ phase1/
             ├─ PlaywrightFundamentalsTest.java
             └─ RegressionTests.java
```

### 4) Phase 1 Code Scope (Implemented)

- `pom.xml` with:
  - Playwright dependency
  - TestNG dependency
  - Surefire plugin suite binding
- `testng.xml` suite for Phase 1 execution
- `PlaywrightFundamentalsTest.java` with:
  - lifecycle methods (`@BeforeMethod`, `@AfterMethod`)
  - homepage validation test
  - store listing validation test
  - store search flow test
  - account login form visibility test

### 5) Engineering Standards Applied

- **Code style (learner preference):** Use classic Java (loops, explicit conditions) in tests and framework code for now; avoid **Streams** and **lambda** expressions until you choose to adopt them — they are not required for strong automation.
- Prefer semantic and stable selectors over brittle CSS paths.
- Avoid `Thread.sleep`; use locator waits/assertions.
- Keep one clear behavioral objective per test method.
- Name tests to communicate intent (`verify...` style).
- Keep test artifacts under `target/` (for cleanup compatibility).

### 6) Real-World Analogy

Think of a hospital quality audit:

- Opening the department checklist = opening the page.
- Verifying required equipment is present = element assertions.
- Waiting for lab report readiness = synchronization strategy.
- Closing all records and audit session = deterministic teardown.

Without those checks, the audit cannot be trusted; similarly, automation without strong assertions and waits is unreliable.

### 7) Common Errors To Avoid (Phase 1)

- Overusing hard waits (`Thread.sleep`) and creating flaky tests.
- Coupling unrelated validations in a single test.
- Ignoring teardown, leading to hanging browser processes.
- Using fragile selectors tied to presentation layout only.
- Treating clicks as success without validating business outcome.

### 8) Hands-On Task Status

- **Current owner:** Chinmay
- **Task:** Implement/execute the 12 starter regression cases progressively.
- **Mentor checkpoint:** Code review and optimization guidance after submission.

---

## Reusable Regression Test Case Bank (Starter 12)

> These are baseline functional/UI checks for `askomdch.com`.  
> Status legend: `Not Started | In Progress | Automated | Stable | Needs Refactor`

| ID | Test Case | Type | Priority | Suggested Status |
|---|---|---|---|---|
| TC-001 | Verify homepage loads and primary navigation is visible | Functional/UI | High | Stable (refined) |
| TC-002 | Verify store page loads and product grid renders | Functional/UI | High | Stable (refined) |
| TC-003 | Verify search returns expected results for valid keyword (`shirt`) | Functional | High | Stable (refined) |
| TC-004 | Verify search with invalid keyword shows no-results behavior | Edge/Functional | Medium | Stable (refined) |
| TC-005 | Verify product detail page opens from store listing | Functional/UI | High | Stable (refined) |
| TC-006 | Verify add-to-cart updates cart state/count | Functional | High | Stable (refined) |
| TC-007 | Verify cart page displays added product(s) accurately | Functional | High | Stable (refined) |
| TC-008 | Verify cart quantity update recalculates totals correctly | Functional | High | Stable (refined) |
| TC-009 | Verify removing item from cart updates cart and totals | Functional | High | Stable (refined) |
| TC-010 | Verify Account page shows login form for guest user | Functional/UI | High | Stable (refined) |
| TC-011 | Verify invalid login shows appropriate validation/error messaging | Negative | High | Stable (refined) |
| TC-012 | Verify header links visible and navigable (sample: Store) | UI/Navigation | Medium | Stable (refined) |

### Test Case Authoring Notes

- Keep each case independent and rerunnable.
- Attach evidence for failures (screenshot, URL, assertion output).
- For failures, log observed behavior vs expected behavior.
- Favor deterministic data/setup whenever user state is involved.

---

## Phase Progress Ledger

| Phase | Topic | Implementation Status | Review Status | Notes |
|---|---|---|---|---|
| 1 | Fundamentals | Complete | Round 2 complete | Runtime / flakiness hardening documented; see Review Round 2 |
| 2 | Framework Foundation | Complete | Round 1 review complete | POM foundation validated and refined; ready for Phase 3 |
| 3 | BDD Intro | Complete | Round 1 review complete | Tags, new scenarios, and step refinements validated |
| 4 | Playwright + Cucumber | Complete | Reviewed | DI + hooks + parallel + PDP smoke validated |
| 5 | TestNG + Cucumber Runner | Complete | Initial implementation complete | `cucumber-testng` + suite XML + parallel methods |
| 6 | Advanced Framework | Complete | Initial implementation + docs | SLF4J/Logback, profiles, exceptions, safe navigation |
| 7 | Data-Driven | Complete | Initial implementation + validation | Excel (`.xlsx`) + Cucumber data-driven scenarios |
| 8 | Custom Reporting | In Progress | Initial implementation complete | Custom HTML report listener + Cucumber JSON insights |
| 9 | Listeners + Retry | Not Started | Not Started |  |
| 10 | CI/CD + Scale | Not Started | Not Started |  |

---

## Mentor Review Journal

Use this section to record review rounds after each submission.

### Review Round Template (for future rounds)

- **Date:**
- **Scope Reviewed:**
- **Strengths:**
- **Issues Found (Severity-tagged):**
- **Refactoring Suggestions:**
- **Action Items for Next Iteration:**

---

### Review Round 1 — `RegressionTests.java` (2026-04-18)

**Scope reviewed:** `phase1.RegressionTests.java` (12-case regression attempt), lifecycle, selectors, assertions, TestNG wiring.

#### Strengths (keep doing this)

- Clear mapping from business descriptions to `@Test` methods.
- Good instinct to cover end-to-end commerce flows (search, cart, login).
- Use of WooCommerce-oriented locators (e.g. `.woocommerce-loop-product__title`) shows domain awareness.
- `tearDown` included resource cleanup (directionally correct).

#### Issues found (severity-tagged)

| ID | Severity | Topic | Observation |
|---|---|---|---|
| R1-01 | **Blocker** | Lifecycle / NPE | `setUp()` called `browser.newContext(...)` **before** `browser = playwright.chromium().launch(...)`. `browser` was null → guaranteed `NullPointerException` on every test. |
| R1-02 | **Blocker** | Playwright model | Page was created with `browser.newPage()` while a `BrowserContext` was intended. Best practice: **`context.newPage()`** for isolation, cookies, and future parallel runs. |
| R1-03 | **Blocker** | TestNG | `@Test` methods declared parameters (`validateSearchResults(String search)`) **without** `@DataProvider` or factory injection → TestNG cannot execute those tests as written. |
| R1-04 | **High** | Assertion semantics | `validateHomePageLoadsSuccessfully` asserted URL equals `BASEURL` only; did not validate **navigation/menu** per the test title. |
| R1-05 | **High** | Test–description mismatch | “Product **detail page**” test actually drove **add to cart → cart** flow. Misalignment confuses maintenance and defects triage. |
| R1-06 | **High** | Commerce logic | Expecting **one** `.quantity input` value `3` after adding **three different products** is usually **false** on WooCommerce (often **three line items** with quantity `1` each). |
| R1-07 | **High** | Selector bug | `page.locator("woocommerce-form-login__submit")` is not a valid CSS/XPath id selector (missing `#`). Login click would not hit the real button reliably. |
| R1-08 | **High** | Wrong entry URL | Invalid login test navigated to **homepage** while credentials were filled with XPath locators that may not exist there; login belongs on **`/account/`**. |
| R1-09 | **High** | Locator bug | `page.locator("Update cart").click()` treats `"Update cart"` as a **selector string**, not button text → incorrect / no element. |
| R1-10 | **Medium** | Flakiness | `setSlowMo(3000)` slows every action by 3s → painful locally and unusable in CI; prefer low slowMo (or 0) and rely on Playwright waits. |
| R1-11 | **Medium** | Dead / incomplete test | `validateAllLinksWorking` loop did nothing with `headerLinks.get(i)` and had **no assertions** → always “passes” without validating behavior. |
| R1-12 | **Medium** | NPE risk | `textContent()` on possibly missing nodes (e.g. no-results container) without waiting/visibility guard. |
| R1-13 | **Low** | Hygiene | `@AfterMethod` without `alwaysRun = true` can skip cleanup on some failure paths; prefer guaranteed teardown. |

#### Refinements applied in codebase (summary)

| Area | What changed | Why it matters |
|---|---|---|
| Lifecycle | Order is now: `Playwright.create()` → `launch` → `newContext` → `newPage` | Eliminates NPE; matches Playwright’s intended isolation model. |
| TestNG data | `@DataProvider` for valid and nonsense search strings | Parameterized tests become legal, repeatable, and ready for more rows later. |
| TC-005 | New flow: open store → click **product link** → assert URL `/product/` + title | Test behavior now matches the written intent (PDP). |
| TC-006 | Assert **three cart line items** after three adds | Aligns assertion with typical WooCommerce line-item behavior. |
| TC-008 | `getByRole(BUTTON, name: "Update cart")` | Uses accessible role + name instead of a mistaken CSS string. |
| TC-010 / TC-011 | Navigate to **`/account/`**; login button `button[name='login']` | Correct page object for authentication UX. |
| TC-012 | Assert link count + visibility sample + optional **Store** navigation | Converts placeholder into a real check with bounded scope (avoids hundreds of full-site link crawls in Phase 1). |
| Assertions | Mix of `assertThat` (locator auto-wait) + `Assert` with messages | Improves stability and failure diagnosability. |
| Evidence | Failure screenshots under `target/screenshots/failures/` via `ITestResult` | Production-minded debugging without manual re-run. |
| Suite | `testng.xml` includes `phase1.RegressionTests` | `mvn test` discovers the regression class explicitly. |

#### Action items for your next iteration (you practice)

1. Re-read the refined `RegressionTests.java` side-by-side with your original and annotate **why** each blocker would have failed in CI.  
2. Add one **footer** assertion (visible links or copyright region) without turning the test into a full spider.  
3. Replace remaining `Assert.assertTrue(boolean)` chains with **single** `assertThat` where it improves auto-waiting (optional polish).  
4. When you are ready for Phase 2, extract navigation + cart + auth into **Page Objects** so selectors live in one place.

---

### Review Round 2 — Runtime, flakiness, and production readiness (2026-04-18)

**Scope reviewed:** `RegressionTests.java` after Round 1 fixes — synchronization, AJAX add-to-cart, navigation timeouts, CI vs local execution, assertion strength, and residual risk.

**Note:** A full `mvn test` run against the live site was not executed in this review cycle (environment skipped). Round 2 combines **static analysis** of the suite with **standard Playwright + WooCommerce** failure modes you should expect in the wild.

#### Strengths (current baseline)

- Correct Playwright isolation model (`context` + `page`) and guaranteed teardown.
- Good use of `assertThat` for visibility and URL checks (auto-wait semantics).
- Failure screenshots provide actionable artifacts for triage.
- Cart flows use realistic WooCommerce selectors (`cart_item`, `shop_table`, etc.).

#### Issues identified (Round 2 severity)

| ID | Severity | Topic | Observation |
|---|---|---|---|
| R2-01 | **High** | AJAX / DOM refresh | Reusing one `Locator` list across multiple add-to-cart clicks can go **stale** after each AJAX response; the DOM may reorder or re-render product tiles. |
| R2-02 | **High** | Race after add-to-cart | Clicking **“View cart”** immediately can fail if the mini-cart / title link is not yet attached or visible. |
| R2-03 | **Medium** | Default timeouts | Without explicit `setDefaultNavigationTimeout` / `setDefaultTimeout`, slow networks or heavy WordPress pages can hit **30s defaults** unpredictably or fail with opaque timeouts. |
| R2-04 | **Medium** | CI vs local | Hardcoding `headless(false)` blocks unattended runners (GitHub Actions, Azure DevOps) and slows feedback loops. |
| R2-05 | **Medium** | URL assertion precision | Search URL patterns vary (`?s=`, `&post_type=product`); an overly narrow regex causes **false failures** on valid builds. |
| R2-06 | **Low** | TC-008 assertion depth | Quantity field alone does not prove **monetary** recalculation; confirming subtotal/total text (or data attribute) is stronger for finance-adjacent flows. |
| R2-07 | **Low** | TC-012 branch coverage | If no “Store” link matches the role+name filter, the test still **passes** after header visibility checks only — acceptable for Phase 1 smoke, but not full navigation coverage. |
| R2-08 | **Info** | External dependency | All tests hit production `askomdch.com`; rate limits, deploys, or A/B changes can cause **environmental** failures unrelated to code quality. |

#### Refinements applied (Round 2 codebase)

| Area | Change | Why |
|---|---|---|
| Add-to-cart loop | Re-query `ul.products a.add_to_cart_button` **per iteration** at `.nth(i)` | Reduces stale-handle risk after each AJAX update. |
| Feedback wait | `waitFor(...VISIBLE)` with **15s** cap on `.woocommerce-message, .added_to_cart` | Ties the next step to a real server/UI acknowledgment instead of racing ahead. |
| View cart | `waitFor(VISIBLE)` on **“View cart”** before `click()` in TC-006, TC-007, TC-008, TC-009 | Eliminates common “element not stable / not visible” flakes. |
| Timeouts | `page.setDefaultNavigationTimeout(60_000)` and `setDefaultTimeout(20_000)` | Makes slow WordPress loads and distant regions more tolerable in automation. |
| Headless / CI | `isHeadless()`: `CI` env → headless + **slowMo 0**; local default visible + slowMo 200; override with `-Dheadless=true` | Aligns local learning with CI headless execution without editing code. |
| TC-003 URL | Regex allows `?s=` / `&s=` and `post_type=product` | Fewer false negatives across WP/WooCommerce search URL shapes. |
| TC-008 copy | Assert notice contains **“updated”** or **“cart”** (case-insensitive) | Confirms user-visible confirmation, not only that a node exists. |

#### How to run (reference)

- **Local (browser visible):** `mvn test`  
- **Headless (faster, closer to CI):** `mvn test -Dheadless=true`  
- **CI agents:** set environment variable `CI` (many platforms set this automatically) → headless + no slowMo.

#### Action items for Round 3 (preview — still Phase 1 if you choose)

1. Run the full suite locally **and** with `-Dheadless=true`; archive logs + any failure screenshots.  
2. Strengthen TC-008 with **subtotal** or **order total** text assertion before vs after quantity change (parse currency carefully).  
3. Decide TC-012 policy: **require** Store link (strict) vs **optional** navigation (smoke) — document in test JavaDoc.  
4. Optional: enable **Playwright trace on failure** (zip under `target/`) for one-run debugging in Phase 6+.

---

## Phase 2 Notebook Entry

### 1) Learning Objective

Refactor test scripts into a maintainable, reusable non-BDD framework foundation:

- central base setup and teardown,
- shared driver lifecycle,
- page object encapsulation,
- utility abstraction (config, waits, screenshots),
- environment-driven execution controls.

### 2) Implemented Framework Structure (Phase 2)

```text
src/test/
 ├─ java/
 │  ├─ core/
 │  │  ├─ BaseTest.java
 │  │  └─ DriverFactory.java
 │  ├─ pages/
 │  │  ├─ HomePage.java
 │  │  ├─ StorePage.java
 │  │  ├─ CartPage.java
 │  │  └─ MyAccountPage.java
 │  ├─ utils/
 │  │  ├─ ConfigReader.java
 │  │  ├─ WaitUtils.java
 │  │  └─ ScreenshotUtils.java
 │  ├─ phase1/
 │  │  └─ (existing phase 1 tests retained)
 │  └─ phase2/
 │     └─ FrameworkFoundationTest.java
 └─ resources/
    └─ config/
       └─ config.properties
```

### 3) What This Refactor Achieves

- **Single source of setup truth:** browser/context/page creation now lives in `core`.
- **Reusable page behaviors:** navigation and element logic are moved out of test methods into page classes.
- **Cleaner tests:** phase2 tests focus on intent (business behavior), not low-level locator wiring.
- **Configurable environments:** base URL, browser, headless mode, timeout, and viewport are controlled via `config.properties` + JVM overrides.
- **Failure evidence centralized:** screenshot-on-failure captured from `BaseTest` teardown flow.
- **Simple Java style preserved:** loops and explicit conditions are used; no Streams/lambdas in the framework code.

### 4) Real-Life Example (Why POM Matters)

If the Store search input locator changes tomorrow:

- **Without POM:** you update 8-15 tests manually.
- **With POM:** you update one locator in `StorePage`, and all tests keep working.

This is similar to updating a company address in one ERP master record versus editing it in every invoice manually.

### 5) Phase 2 Exercise (Your turn)

Implement these yourself before we start Phase 3:

1. Add a new page object method in `StorePage` for invalid search and verifying no-results text.
2. Add a new phase2 test that validates invalid search end-to-end through page objects only.
3. Add a footer visibility check into `HomePage`.
4. Update `FrameworkFoundationTest` with one assertion using that footer method.
5. Run `mvn test -Dheadless=true` and capture pass/fail summary.

### 6) Review Checkpoint

After your implementation, I will perform a senior review on:

- page object design quality,
- locator resilience,
- assertion depth,
- utility usage consistency,
- and readiness to move to Phase 3 (BDD introduction).

### 7) Phase 2 Senior Review (Round 1)

#### Findings (ordered by severity)

| ID | Severity | Area | Finding |
|---|---|---|---|
| P2-R1-01 | **High** | Auth page navigation | `MyAccountPage.open()` used `/account/` instead of `/account/`, which can break login-form flows and invalid-login checks. |
| P2-R1-02 | **Medium** | Invalid search robustness | `validateInvalidSearchReturnsNoResult()` read text directly without visibility wait/null guard; this is flaky under slow page load. |
| P2-R1-03 | **Medium** | Cart action guard | `addFirstNProductsToCart(int count)` had no check for available product buttons, risking index-based runtime failures. |
| P2-R1-04 | **Low** | Footer assertion depth | Footer check validated only section visibility; stronger check should include at least one footer child/link for structural confidence. |
| P2-R1-05 | **Low** | Assertion clarity | Some tests had assertions without messages, making diagnostics less readable in CI reports. |

#### Refinements Applied

- Fixed `MyAccountPage.open()` to navigate to `.../account/`.
- Added product-count guard in `StorePage.addFirstNProductsToCart(...)` with a clear error message.
- Hardened invalid-search validator with explicit wait, null-safe text handling, and case-insensitive content check.
- Added richer footer method `isFooterSectionLoaded()` in `HomePage` (footer visible + at least one footer link present).
- Updated phase2 tests to use stronger assertion messages and the richer footer validation.

#### Why this is better (practical outcome)

- **Fewer false failures:** waits and guards reduce race-condition and indexing failures.
- **Cleaner diagnostics:** when a test fails, messages now explain what business expectation was violated.
- **More trustworthy checks:** footer validation now confirms both container and usable content.
- **Correct environment routing:** account tests now target the correct page URL consistently.

#### Phase 2 Exit Decision

Phase 2 is complete and stable enough to proceed.  
You are ready for **Phase 3: Introduction to BDD (Cucumber)**.

---

## Next Update Contract

This notebook will be updated after every phase with:

- refined architecture decisions,
- improved coding standards,
- updated test bank status,
- and review outcomes from your implementation submissions.

---

## Phase 3 Notebook Entry

### 1) Learning Objective

Introduce BDD foundations using Cucumber while keeping framework code simple and readable:

- understand Gherkin syntax and scenario design,
- map feature steps to Java step definitions,
- execute setup/teardown through Cucumber hooks,
- reuse Phase 2 page objects inside step definitions.

### 2) Implemented BDD Structure (Phase 3)

```text
src/test/
 ├─ java/
 │  └─ phase3/
 │     ├─ context/
 │     │  └─ BddContext.java
 │     ├─ hooks/
 │     │  └─ Hooks.java
 │     ├─ steps/
 │     │  ├─ HomeSteps.java
 │     │  ├─ StoreSteps.java
 │     │  └─ AccountSteps.java
 │     └─ runner/
 │        └─ CucumberTestRunner.java
 └─ resources/
    └─ features/
       └─ phase3/
          ├─ home.feature
          ├─ store-search.feature
          └─ account-login.feature
```

### 3) What Was Added

- Added Cucumber + JUnit Platform dependencies in `pom.xml`.
- Added 3 feature files to model account, home, and store-search behavior.
- Added step definitions that call existing page objects (no locator duplication).
- Added `Hooks` for per-scenario browser startup and cleanup.
- Added `BddContext` as a simple scenario-level driver holder.
- Added `CucumberTestRunner` to execute feature files from classpath.

### 4) Execution Result Snapshot

- **Scenarios:** 5 passed
- **Steps:** 14 passed
- **Execution time:** ~52s (headless)
- Command used:
  - `mvn -q "-Dtest=learning.phase3.runner.CucumberTestRunner" "-Dheadless=true" "-Dsurefire.suiteXmlFiles=" test`

### 5) Gherkin Design Notes (Simple + Practical)

- Use **Given** for precondition/navigation.
- Use **When** for business action.
- Use **Then** for observable outcome/assertion.
- Keep one business intent per scenario.

Real-life analogy: A BDD scenario is like a legal case statement:
- context of incident (Given),
- action that occurred (When),
- evidence expected by court (Then).

### 6) Phase 3 Hands-On Task (Your implementation)

Implement these before Phase 4:

1. Add one new scenario in `store-search.feature` for keyword `"jeans"` and map it using existing steps.
2. Add one new scenario in `account-login.feature` to verify login form fields are present (username + password + login button).
3. Add one new tag strategy:
   - `@smoke` for quick checks,
   - `@regression` for wider checks.
4. Run only smoke scenarios and share output.

### 7) Upcoming Boundary Reminder

Phase 3 covers BDD basics only (feature, steps, hooks, runner).
Deeper Playwright-Cucumber execution architecture and parallel strategies will be handled in **Phase 4**.

### 8) Phase 3 Senior Review (Round 1)

#### Findings (ordered by severity)

| ID | Severity | Area | Finding |
|---|---|---|---|
| P3-R1-01 | **High** | Account field checks | `isPasswordInputVisible()` and `isLoginButtonVisible()` were both checking `usernameInput`, causing false-positive pass risk. |
| P3-R1-02 | **Low** | Step hygiene | `PendingException` import existed but was unused in `AccountSteps`. |
| P3-R1-03 | **Low** | Assertion diagnostics | New login-field step had assertions without failure messages, reducing report readability. |
| P3-R1-04 | **Low** | Tag consistency | Some scenarios were missing intended `@regression` / `@smoke` grouping consistency. |

#### Refinements Applied

- Fixed `MyAccountPage` field-specific visibility methods:
  - `isPasswordInputVisible()` now validates `passwordInput`.
  - `isLoginButtonVisible()` now validates `loginButton`.
- Removed unused `PendingException` import from `AccountSteps`.
- Added explicit assertion messages for all login-field checks in `AccountSteps`.
- Tagged `home.feature` with `@smoke` and aligned invalid store search scenario under `@regression`.

#### Validation Run (post-refinement)

- Smoke-only execution command:
  - `mvn -q "-Dtest=learning.phase3.runner.CucumberTestRunner" "-Dcucumber.filter.tags=@smoke" "-Dheadless=true" "-Dsurefire.suiteXmlFiles=" test`
- Result:
  - **2 scenarios passed**
  - **6 steps passed**
  - runtime ~35s

#### Why this is better

- Prevents silent false-passes in field visibility checks.
- Improves debugging speed with clearer assertion errors.
- Enables predictable selective execution through stable tag groups.
- Keeps Phase 3 BDD layer clean and ready for Phase 4 integration work.

### 9) BDD Command Cheat Sheet (Ready To Use)

> All commands below are copy-paste ready for this project.
> They target `learning.phase3.runner.CucumberTestRunner` and run headless.

#### A) Compile check only (fast sanity)

- `mvn -q test-compile`

#### B) Run all Phase 3 Cucumber scenarios

- `mvn -q "-Dtest=learning.phase3.runner.CucumberTestRunner" "-Dheadless=true" "-Dsurefire.suiteXmlFiles=" test`

#### C) Tag-based execution

- **Smoke only**
  - `mvn -q "-Dtest=learning.phase3.runner.CucumberTestRunner" "-Dcucumber.filter.tags=@smoke" "-Dheadless=true" "-Dsurefire.suiteXmlFiles=" test`

- **Regression only**
  - `mvn -q "-Dtest=learning.phase3.runner.CucumberTestRunner" "-Dcucumber.filter.tags=@regression" "-Dheadless=true" "-Dsurefire.suiteXmlFiles=" test`

- **Smoke OR Regression**
  - `mvn -q "-Dtest=learning.phase3.runner.CucumberTestRunner" "-Dcucumber.filter.tags=@smoke or @regression" "-Dheadless=true" "-Dsurefire.suiteXmlFiles=" test`

- **Phase3 AND Smoke**
  - `mvn -q "-Dtest=learning.phase3.runner.CucumberTestRunner" "-Dcucumber.filter.tags=@phase3 and @smoke" "-Dheadless=true" "-Dsurefire.suiteXmlFiles=" test`

- **Exclude WIP**
  - `mvn -q "-Dtest=learning.phase3.runner.CucumberTestRunner" "-Dcucumber.filter.tags=not @wip" "-Dheadless=true" "-Dsurefire.suiteXmlFiles=" test`

#### D) Local debugging mode (browser visible)

- `mvn -q "-Dtest=learning.phase3.runner.CucumberTestRunner" "-Dcucumber.filter.tags=@smoke" "-Dheadless=false" "-Dsurefire.suiteXmlFiles=" test`

#### E) Failure triage flow (recommended order)

1. Compile check:
   - `mvn -q test-compile`
2. Run smoke:
   - `mvn -q "-Dtest=learning.phase3.runner.CucumberTestRunner" "-Dcucumber.filter.tags=@smoke" "-Dheadless=true" "-Dsurefire.suiteXmlFiles=" test`
3. Run regression:
   - `mvn -q "-Dtest=learning.phase3.runner.CucumberTestRunner" "-Dcucumber.filter.tags=@regression" "-Dheadless=true" "-Dsurefire.suiteXmlFiles=" test`
4. Inspect screenshots (if failed):
   - `target/screenshots/failures/`

#### F) Which Command When? (Decision Table)

| Situation | Goal | Command Pattern |
|---|---|---|
| You changed only step definitions/page methods | Quick confidence before full run | `mvn -q "-Dtest=learning.phase3.runner.CucumberTestRunner" "-Dcucumber.filter.tags=@smoke" "-Dheadless=true" "-Dsurefire.suiteXmlFiles=" test` |
| You are about to push code | Catch common breakages fast | `mvn -q test-compile` then smoke command |
| You completed a feature branch | Wider validation before PR | `mvn -q "-Dtest=learning.phase3.runner.CucumberTestRunner" "-Dcucumber.filter.tags=@regression" "-Dheadless=true" "-Dsurefire.suiteXmlFiles=" test` |
| Local investigation of flaky scenario | Observe behavior in real browser | `mvn -q "-Dtest=learning.phase3.runner.CucumberTestRunner" "-Dcucumber.filter.tags=@smoke" "-Dheadless=false" "-Dsurefire.suiteXmlFiles=" test` |
| You need full BDD confidence run | Execute all current Phase 3 scenarios | `mvn -q "-Dtest=learning.phase3.runner.CucumberTestRunner" "-Dheadless=true" "-Dsurefire.suiteXmlFiles=" test` |
| Nightly or scheduled pipeline run | Broad stable coverage | regression command + artifacts collection (`target/screenshots/failures/`) |
| Hotfix verification | Validate only impacted critical path | use smoke or focused tag expression: `"-Dcucumber.filter.tags=@phase3 and @smoke"` |

---

## Phase 4 Notebook Entry

### 1) Learning Objective

Integrate Playwright and Cucumber in a production-minded structure with:

- explicit scenario-level driver management,
- dependency injection for step classes,
- reusable context instead of static access in steps,
- baseline parallel execution configuration.

### 2) What was implemented

- Added `cucumber-picocontainer` dependency for constructor-based DI in glue classes.
- Added `phase4.context.ScenarioContext` to hold one `DriverFactory`/`Page` per scenario and provide page objects.
- Added `phase4.hooks.Hooks`:
  - `@Before` starts scenario context,
  - `@After` captures screenshot on failure and closes driver.
- Added Phase 4 step definitions:
  - `phase4.steps.HomeSteps`
  - `phase4.steps.StoreSteps`
  - `phase4.steps.AccountSteps`
- Added Phase 4 runner:
  - `learning.phase4.runner.Phase4CucumberRunner`
- Added dedicated Phase 4 features:
  - `features/phase4/home-integration.feature`
  - `features/phase4/store-integration.feature`
  - `features/phase4/account-integration.feature`
- Added parallel execution basics via `src/test/resources/junit-platform.properties`.

### 3) Parallel execution basics configured

```properties
cucumber.execution.parallel.enabled=true
cucumber.execution.parallel.config.strategy=fixed
cucumber.execution.parallel.config.fixed.parallelism=2
cucumber.execution.parallel.config.fixed.max-pool-size=2
```

Practical note: parallel runs interleave log lines from multiple scenarios; this is expected behavior and confirms concurrent execution.

### 4) Validation run snapshot (Phase 4)

- Command:
  - `mvn -q "-Dtest=learning.phase4.runner.Phase4CucumberRunner" "-Dcucumber.filter.tags=@phase4" "-Dheadless=true" "-Dsurefire.suiteXmlFiles=" test`
- Result:
  - **4 scenarios passed**
  - **13 steps passed**
  - runtime ~39s

### 5) Why this is better than Phase 3 baseline

- Step classes no longer pull page via static context calls.
- DI-based context gives cleaner ownership and easier scale-out for larger suites.
- Hooks become predictable scenario lifecycle boundaries.
- Parallel properties provide a controlled first step toward faster pipelines.

### 6) Hands-on task for you (Phase 4)

1. Add one new Phase 4 scenario tagged `@phase4 @smoke @parallel` that validates account form fields visibility.
2. Add one new Phase 4 scenario tagged `@phase4 @regression @parallel` that validates invalid search no-result copy contains `"No products"`.
3. Run:
   - smoke only: `@phase4 and @smoke`
   - regression only: `@phase4 and @regression`
4. Share execution output and I will do a senior review before moving to Phase 5.

### 7) Phase 4 Hands-on Micro Review (Account UI smoke scenario)

#### What you did well

- Added a new smoke scenario under `@phase4 @smoke @parallel` in `account-integration.feature`.
- Scenario intent is correct for a foundational UI health check.

#### What was refined

- Fixed step mapping in `phase4.steps.AccountSteps`:
  - username step now validates username input,
  - password step now validates password input,
  - login-button step now validates login button.
- Replaced generic parameterized step text (`phase{int} ...`) with explicit stable step texts (`phase4 ...`) to avoid accidental broad matching.
- Removed unused `PendingException` import.
- Added clear assertion messages for faster failure diagnosis.

#### Why this is better

- Prevents false-pass outcomes where the wrong element was being validated.
- Makes step definitions easier to read and maintain.
- Improves CI/debug visibility when a field is actually missing.

#### Validation result after refinement

- Smoke run command:
  - `mvn -q "-Dtest=learning.phase4.runner.Phase4CucumberRunner" "-Dcucumber.filter.tags=@phase4 and @smoke" "-Dheadless=true" "-Dsurefire.suiteXmlFiles=" test`
- Result:
  - **2 scenarios passed**
  - **8 steps passed**

### 8) Phase 4 Hands-on Review (PDP smoke scenario)

#### Findings (ordered by severity)

| ID | Severity | Area | Finding |
|---|---|---|---|
| P4-R2-01 | **High** | PDP selectors | `ProductDetailsPage` used weak/incorrect selectors for description and add-to-cart (`tab-description`, `"add-to-cart"` role name), which can fail on real product pages. |
| P4-R2-02 | **Medium** | Synchronization | PDP description and add-to-cart checks had no explicit wait before visibility checks, increasing flake risk under slower loads. |
| P4-R2-03 | **Low** | Step hygiene | `PendingException` import remained in `phase4.steps.StoreSteps` but was unused. |
| P4-R2-04 | **Low** | Assertion readability | New PDP assertions in steps had no explanatory message text for failure triage. |

#### Refinements applied

- Updated PDP description locator to robust fallback:
  - `#tab-description, .woocommerce-product-details__short-description`
- Updated add-to-cart locator to accessible button name:
  - role button with name `"Add to cart"`.
- Added explicit waits in PDP checks before visibility assertions.
- Added null safety in product-title text comparison.
- Removed unused `PendingException` import in `StoreSteps`.
- Added assertion messages for PDP step validations.

#### Validation result after refinement

- Smoke run command:
  - `mvn -q "-Dtest=learning.phase4.runner.Phase4CucumberRunner" "-Dcucumber.filter.tags=@phase4 and @smoke" "-Dheadless=true" "-Dsurefire.suiteXmlFiles=" test`
- Result:
  - **3 scenarios passed**
  - **11 steps passed**
  - runtime ~23s

#### Why this is better

- PDP checks now rely on realistic WooCommerce DOM patterns.
- Reduced false negatives due to delayed element rendering.
- Failures (if any) are now easier to diagnose from assertion output.

---

## Phase 5 Notebook Entry: TestNG + Cucumber

### 1) Learning Objective

Run Cucumber scenarios through **TestNG** so you can:

- use **TestNG XML** suites for CI and local batches,
- apply **TestNG parallel execution** at scenario level (via Cucumber’s scenario `DataProvider`),
- keep **JUnit Platform runners** (`phase3.runner.*`, `phase4.runner.*`) as an optional alternate entry (IDE / quick `-Dtest` runs).

### 2) What Was Implemented

| Item | Purpose |
|---|---|
| `io.cucumber:cucumber-testng` | Bridges Cucumber to TestNG lifecycle. |
| `learning.phase5.runner.Phase3CucumberTestNGRunner` | Runs `classpath:features/learning/phase3` with glue `learning.phase3.steps`, `learning.phase3.hooks`. |
| `learning.phase5.runner.Phase4CucumberTestNGRunner` | Runs `classpath:features/learning/phase4` with glue `learning.phase4.steps`, `learning.phase4.hooks` and **`PicoFactory`** for DI. |
| `@DataProvider(parallel = true) scenarios()` | Enables Cucumber scenario-level parallel execution when TestNG runs methods in parallel. |
| `testng.xml` | Suite: Phase 2 + Phase 3 Cucumber + Phase 4 Cucumber; Cucumber tests use `parallel="methods"` and `thread-count="4"`. |
| `testng-bdd-only.xml` | Optional suite: **only** BDD runners (no Phase 2). |

### 3) HTML Reports (TestNG Cucumber plugin)

- Phase 3: `target/cucumber-reports/phase3-testng`
- Phase 4: `target/cucumber-reports/phase4-testng`

### 4) Commands (copy-paste)

**Default suite (Phase 2 + all BDD via TestNG)**

```bash
mvn test "-Dheadless=true"
```

**BDD-only suite (Cucumber TestNG runners only)**

```bash
mvn test "-Dsurefire.suiteXmlFiles=testng-bdd-only.xml" "-Dheadless=true"
```

**Override suite file explicitly (same as default if unchanged)**

```bash
mvn test "-Dsurefire.suiteXmlFiles=testng.xml" "-Dheadless=true"
```

> **Note:** `-Dheadless=true` is read by `ConfigReader` / `DriverFactory` (same as earlier phases).

### 5) Parallel Execution Model (Phase 5)

- **TestNG** `parallel="methods"` + `thread-count="4"` on each `<test>` that runs a `*CucumberTestNGRunner` class.
- **Cucumber** `scenarios()` `DataProvider(parallel = true)` supplies scenarios to TestNG as separate “methods”, so they can run concurrently.

Tune `thread-count` to match agent CPU and site stability.

### 6) Phase 5 Hands-On (your turn)

1. Run `mvn test "-Dheadless=true"` and confirm Phase 2 + Phase 3 + Phase 4 all report in Surefire / console.
2. Run BDD-only suite and compare total time vs full suite.
3. Experiment with `thread-count="2"` vs `"4"` and record flake rate (informal note is enough).

### 7) Next Phase Preview

**Phase 6** will deepen framework design: logging, exception strategy, config profiles, and richer reporting on top of this TestNG + Cucumber baseline.

---

## Phase 6 Notebook Entry: Advanced Framework Design

### 1) Learning Objective

- Central **structured logging** (not `System.out.println`) for CI-friendly diagnostics.
- **Configuration profiles** (default vs CI) with clear override rules.
- **Typed framework exceptions** for configuration vs general automation failures.
- **Resilient navigation** (retry) for environment instability, with tunable parameters.
- **Consistent evidence** (screenshot path logged when captured).

### 2) What Was Implemented

| Item | Location / behavior |
|------|---------------------|
| SLF4J + Logback | `pom.xml` (test scope); `logback-test.xml` writes to console and `target/automation.log`. |
| `framework.FrameworkException` | Base runtime error for infrastructure/guarded actions. |
| `framework.ConfigurationException` | Missing/invalid config; used by `ConfigReader.getRequired`. |
| Profile-aware `ConfigReader` | Loads `config/config.properties`, resolves profile (`config.profile` JVM / `CONFIG_PROFILE` env / file), merges optional `config/config-<profile>.properties`. |
| `config-ci.properties` | Example CI overlay: `headless=true`, `slow.mo=0`, tighter nav retries. |
| `getBaseUrl()` | Safer than raw `get("base.url")` for navigation entry points. |
| `utils.SafeNavigation` | Retries `page.navigate` with delay; logs each attempt. |
| Page `open()` methods | `HomePage`, `StorePage`, `MyAccountPage` use `SafeNavigation` + retry settings from config. |
| `DriverFactory` | Logs profile, headless, browser; wraps Playwright bootstrap failures in `FrameworkException`. |
| `BaseTest` | Logs test start/end and failure path. |
| Phase 3 & 4 `Hooks` | Log scenario start; warn on failure; info on pass. |
| `ScreenshotUtils` | Logs saved path or warn if capture fails. |

### 3) Configuration quick reference

| Mechanism | Precedence (highest first) |
|----------|----------------------------|
| JVM `-Dkey=value` | Overrides file values in `get()` / `getRequired`. |
| Base file | `config/config.properties` |
| Profile overlay | `config/config-<profile>.properties` if present |

| Profile switch | Example |
|----------------|---------|
| JVM | `mvn test "-Dconfig.profile=ci" "-Dheadless=true"` |
| Environment | set `CONFIG_PROFILE=ci` then `mvn test` |

### 4) Phase 6 hands-on (your turn)

1. Run a local test with **default** profile and confirm `target/automation.log` is created and contains `DriverFactory` and scenario lines.
2. Run with **CI** profile: `mvn test "-Dconfig.profile=ci" "-Dsurefire.suiteXmlFiles=testng-bdd-only.xml"` and confirm `headless` behavior in logs.
3. Temporarily set `base.url` to an invalid host in a **copy** of config (or JVM override) and observe a clear `ConfigurationException` or `FrameworkException` message (then revert).
4. (Optional) Tighten `nav.retry` values for a slow network and document what worked on your machine.

### 5) Next: Phase 7

**Data-driven testing** (Excel + BDD parameters) on top of this configuration and logging baseline.

---

## Phase 7 Notebook Entry: Data-Driven Testing

### 1) Learning Objective

- Drive scenario behavior from **external Excel data** instead of hardcoded credentials.
- Keep BDD steps reusable while only swapping test-case IDs.
- Build a clear data access layer with explicit framework exceptions for bad data.

### 2) What Was Implemented

| Item | Location / behavior |
|------|---------------------|
| Apache POI support | `pom.xml` (`poi-ooxml`) for `.xlsx` access in Java tests. |
| Data exception type | `framework.DataAccessException` for missing file/sheet/row/column failures. |
| Excel utility | `utils.ExcelDataReader` with `getRowByKey(file, sheet, keyColumn, keyValue)`. |
| Scenario data container | `phase7.context.DataDrivenContext` stores loaded row values for each scenario. |
| Phase 7 hooks | `phase7.hooks.Hooks` starts/stops scenario context and clears data context. |
| Phase 7 steps | `phase7.steps.AccountDataDrivenSteps` loads row by `test_case_id` and executes login. |
| Phase 7 feature | `features/phase7/account-data-driven.feature` uses Scenario Outline with test case IDs. |
| Excel source file | `src/test/resources/testdata/account-login-data.xlsx` (sheet: `LoginData`). |
| TestNG integration | `learning.phase5.runner.Phase7CucumberTestNGRunner` + suite XML entries (`testng.xml`, `testng-bdd-only.xml`). |
| JUnit runner | `learning.phase7.runner.Phase7CucumberRunner` for direct focused Phase 7 execution. |

### 3) Data Management Strategy (Phase 7 baseline)

- Keep **one sheet per business area** (here: account login).
- Use `test_case_id` as stable key.
- Keep expected output in data file (`expected_error_snippet`) to avoid brittle step logic.
- Prefer robust snippets (e.g., `not registered`, `Unknown email address`) over exact full paragraph text.

### 4) Validation Snapshot

Command:

```bash
mvn -q "-Dtest=learning.phase7.runner.Phase7CucumberRunner" "-Dheadless=true" "-Dsurefire.suiteXmlFiles=" test
```

Result:

- **2 scenarios passed**
- **6 steps passed**
- data source: Excel `LoginData` rows:
  - `TC_LOGIN_INVALID_USER`
  - `TC_LOGIN_INVALID_EMAIL`

### 5) Why this is better than hardcoded data

- Same step definitions support multiple cases with no code duplication.
- Test case expansion means adding rows first, not rewriting logic first.
- Data issues are reported with clear `DataAccessException` messages.

### 6) Hands-On Task (your turn)

1. Add two new rows in `account-login-data.xlsx`:
   - one invalid username variant,
   - one invalid password variant.
2. Extend Scenario Outline examples with those new `test_case_id` values.
3. Re-run Phase 7 command and share output.
4. Optional: add one additional column (e.g., `run_flag`) and skip rows in step logic when `run_flag != Y`.

### 7) Next: Phase 8

Custom reporting integration (HTML detail, screenshot links, and richer execution insights).

### 8) Advanced Step Completed: `run_flag` row gating

Your intuition was strong: yes, this required a code change.  
The best design is **not** to hardcode skipping deep in generic file I/O only; instead:

- normalize headers/values robustly in `ExcelDataReader`,
- evaluate `run_flag` in the phase7 step layer where scenario behavior is controlled.

#### What was refined

- `ExcelDataReader` now normalizes non-breaking spaces (`\u00A0`) and trims keys/values.
  - This prevents hidden Excel formatting from breaking column lookups (e.g., `run_flag ` with invisible space).
- `ExcelDataReader` now caches sheet rows in memory on first access, so the Excel file is read once per file+sheet, not repeatedly on each lookup.
- `DataDrivenContext` stores execution intent for the current row.
- `AccountDataDrivenSteps` keeps run-flag logic centralized in one place (`@When` data-load step) and avoids repeating checks in every future domain step.

#### Why this is better

- Data parsing is robust against real-world Excel quirks.
- Execution policy (`run_flag`) remains a test-behavior concern, not a low-level parsing side effect.
- You can disable rows without deleting historical test data.
- Excel I/O overhead is reduced because row data is cached in memory for the scenario run.

#### Validation

Command:

```bash
mvn -q "-Dtest=learning.phase7.runner.Phase7CucumberRunner" "-Dheadless=true" "-Dsurefire.suiteXmlFiles=" test
```

Result:

- **4 scenarios passed**
- **12 steps passed**
- includes rows with mixed `run_flag` values.

---

## Phase 8 Notebook Entry: Custom Reporting

### 1) Learning Objective

- Generate a **single custom HTML report** with useful execution insights.
- Combine:
  - TestNG pass/fail/skip summary,
  - Cucumber scenario-level summary (from JSON),
  - failure screenshots inventory.

### 2) What Was Implemented

| Item | Purpose |
|------|---------|
| Cucumber JSON plugins in TestNG runners | Emit `target/cucumber-json/phase3.json`, `phase4.json`, `phase7.json` |
| `framework.reporting.CustomHtmlReportListener` | Builds `custom-automation-report.html` at suite end |
| TestNG XML listener registration | Listener wired in `testng.xml` and `testng-bdd-only.xml` |
| Jackson dependency | Parses Cucumber JSON for scenario status summary |

### 2.1) Refinement pass completed

- Reworked report parser logic to use classic loops (no stream/lambda style) for maintainability consistency.
- Added **Cucumber per-file breakdown table** (phase-wise JSON insight).
- Added **clickable screenshot links** (`file://` URIs) in report.
- Kept report generation resilient (best effort on unreadable JSON/screenshot paths).

### 3) Report output

- Generated file path (when TestNG suite listener executes):  
  `target/surefire-reports/custom-automation-report.html`

### 4) Sections included in custom report

1. TestNG Summary (passed / failed / skipped counts)
2. Cucumber Scenario Summary from JSON (total / passed / failed / skipped)
3. Failed and skipped test details with timing and message snippet
4. Failure screenshots list from `target/screenshots/failures`

### 5) Design note

- Reporting logic is framework-level and reusable across future phases.
- Cucumber JSON parsing keeps report independent of a single runner format.

---

## Phase 9 Notebook Entry: TestNG Listeners & Advanced Features

### 1) Learning Objective

- Add listener-driven controls so the suite is more resilient and easier to debug.
- Implement retry for flaky/transient failures without changing each test class.
- Generate a lightweight execution audit for triage.

### 2) What Was Implemented

- Added `test.retry.max=1` in `config.properties`.
- Added `framework.listeners.RetryAnalyzer`:
  - Reads retry limit from config.
  - Retries failed TestNG tests up to configured count.
  - Tracks retry usage per `class#method`.
- Added `framework.listeners.RetryTransformer`:
  - Auto-attaches `RetryAnalyzer` to all `@Test` methods.
  - Keeps test code clean (no per-method retry boilerplate).
- Added `framework.listeners.ExecutionAuditListener`:
  - Runs at suite finish.
  - Writes execution summary to `target/surefire-reports/phase9-execution-audit.txt`.
  - Includes passed/failed/skipped totals, failed/skipped test list, and retry usage snapshot.
- Registered both listeners in:
  - `testng.xml`
  - `testng-bdd-only.xml`

### 3) Why this is better

- Retry policy is centralized and configurable.
- Flaky, one-off issues (for example transient UI render delay) get one controlled second chance.
- Triage is faster because failure and retry information is captured in one plain text artifact.

### 4) Real-life example

Suppose a login scenario fails once because the site is briefly slow and the click times out.

- Without retry: run is marked failed immediately.
- With `test.retry.max=1`: framework retries once automatically.
- If second attempt passes:
  - run remains stable,
  - retry is recorded in `phase9-execution-audit.txt`,
  - team sees this as a flaky signal and can monitor if it becomes frequent.

### 5) Command pattern (Phase 9)

Run complete suite:

```bash
mvn clean test
```

Run only BDD suite:

```bash
mvn test "-Dsurefire.suiteXmlFiles=testng-bdd-only.xml"
```

Tune retry count from CLI (example: 2 retries):

```bash
mvn test "-Dtest.retry.max=2"
```

### 6) Hardening pass: retry only for selected groups

To avoid retrying every failure blindly, retry is now restricted by TestNG groups.

- `test.retry.enabled.groups=flaky,transient`
- `test.retry.apply.to.ungrouped=false`

What this means:

- A test in group `flaky` or `transient` gets retry behavior.
- A test with no group does not get retry by default.
- Policy can be changed from CLI without code edits.

Example CLI overrides:

```bash
mvn test "-Dtest.retry.enabled.groups=flaky" "-Dtest.retry.apply.to.ungrouped=false"
```

```bash
mvn test "-Dtest.retry.enabled.groups=flaky,regression" "-Dtest.retry.max=2"
```

### 7) CI flaky-tag strategy (practical)

1. Mark known intermittent tests with a dedicated TestNG group: `flaky`.
2. Keep normal suite strict (no retries for ungrouped tests).
3. Allow 1 retry for `flaky` only in CI profile.
4. Use `phase9-execution-audit.txt` to track which tests are repeatedly retried and prioritize permanent fixes.

