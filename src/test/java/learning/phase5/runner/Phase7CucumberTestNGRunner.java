package learning.phase5.runner;

import io.cucumber.picocontainer.PicoFactory;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * Runs Phase 7 data-driven cucumber features via TestNG with PicoContainer DI.
 */
@CucumberOptions(
        features = "classpath:features/learning/phase7",
        glue = {"learning.phase7.steps", "learning.phase7.hooks", "learning.phase4.context"},
        objectFactory = PicoFactory.class,
        plugin = {
                "pretty",
                "html:target/cucumber-reports/phase7-testng",
                "json:target/cucumber-json/phase7.json",
                "summary"
        }
)
public class Phase7CucumberTestNGRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}

