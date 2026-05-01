package framework.bdd.hooks;

import com.microsoft.playwright.Page;
import framework.bdd.context.FrameworkScenarioContext;
import framework.utils.ScreenshotUtils;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FrameworkHooks {

    private static final Logger LOG = LoggerFactory.getLogger(FrameworkHooks.class);
    private final FrameworkScenarioContext context;

    public FrameworkHooks(FrameworkScenarioContext context) {
        this.context = context;
    }

    @Before(order = 0)
    public void beforeScenario(Scenario scenario) {
        LOG.info("Framework Scenario START: {}", scenario.getName());
        context.start();
    }

    @After(order = 100)
    public void afterScenario(Scenario scenario) {
        if (scenario.isFailed()) {
            LOG.warn("Framework Scenario FAILED: {}", scenario.getName());
            Page page = context.getPage();
            String scenarioName = scenario.getName().replaceAll("[^a-zA-Z0-9_-]", "_");
            ScreenshotUtils.captureFailureScreenshot(page, "framework_" + scenarioName);
        } else {
            LOG.info("Framework Scenario END: {} - PASSED", scenario.getName());
        }
        context.stop();
    }
}
