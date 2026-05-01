package learning.phase7.hooks;

import com.microsoft.playwright.Page;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import learning.phase4.context.ScenarioContext;
import learning.phase7.context.DataDrivenContext;
import framework.utils.ScreenshotUtils;

public class Hooks {

    private static final Logger LOG = LoggerFactory.getLogger(Hooks.class);

    private final ScenarioContext scenarioContext;
    private final DataDrivenContext dataContext;

    public Hooks(ScenarioContext scenarioContext, DataDrivenContext dataContext) {
        this.scenarioContext = scenarioContext;
        this.dataContext = dataContext;
    }

    @Before(order = 0)
    public void beforeScenario(Scenario scenario) {
        LOG.info("Phase7 Scenario START: {}", scenario.getName());
        scenarioContext.start();
    }

    @After(order = 100)
    public void afterScenario(Scenario scenario) {
        if (scenario.isFailed()) {
            LOG.warn("Phase7 Scenario FAILED: {}", scenario.getName());
            Page page = scenarioContext.getPage();
            String scenarioName = scenario.getName().replaceAll("[^a-zA-Z0-9_-]", "_");
            ScreenshotUtils.captureFailureScreenshot(page, "phase7_" + scenarioName);
        } else {
            LOG.info("Phase7 Scenario END: {} — PASSED", scenario.getName());
        }
        dataContext.clear();
        scenarioContext.stop();
    }
}

