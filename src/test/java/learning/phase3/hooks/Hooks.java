package learning.phase3.hooks;

import com.microsoft.playwright.Page;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import learning.phase3.context.BddContext;
import framework.utils.ScreenshotUtils;

public class Hooks {

    private static final Logger LOG = LoggerFactory.getLogger(Hooks.class);

    @Before(order = 0)
    public void beforeScenario(Scenario scenario) {
        LOG.info("Scenario START: {}", scenario.getName());
        BddContext.startScenario();
    }

    @After(order = 100)
    public void afterScenario(Scenario scenario) {
        if (scenario.isFailed()) {
            LOG.warn("Scenario FAILED: {}", scenario.getName());
            Page page = BddContext.getPage();
            String scenarioName = scenario.getName().replaceAll("[^a-zA-Z0-9_-]", "_");
            ScreenshotUtils.captureFailureScreenshot(page, "bdd_" + scenarioName);
        } else {
            LOG.info("Scenario END: {} — PASSED", scenario.getName());
        }
        BddContext.stopScenario();
    }
}

