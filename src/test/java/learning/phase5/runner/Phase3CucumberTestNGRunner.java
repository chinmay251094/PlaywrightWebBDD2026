package learning.phase5.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * Runs Phase 3 Cucumber features via TestNG.
 * Glue uses static {@code BddContext} (no PicoContainer factory required).
 */
@CucumberOptions(
        features = "classpath:features/learning/phase3",
        glue = {"learning.phase3.steps", "learning.phase3.hooks"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/phase3-testng",
                "json:target/cucumber-json/phase3.json",
                "summary"
        }
)
public class Phase3CucumberTestNGRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}

