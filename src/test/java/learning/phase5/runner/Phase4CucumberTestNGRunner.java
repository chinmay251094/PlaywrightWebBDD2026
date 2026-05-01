package learning.phase5.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.picocontainer.PicoFactory;
import org.testng.annotations.DataProvider;

/**
 * Runs Phase 4 Cucumber features via TestNG with PicoContainer DI
 * ({@link learning.phase4.context.ScenarioContext}, constructor-injected steps).
 */
@CucumberOptions(
        features = "classpath:features/learning/phase4",
        glue = {"learning.phase4.steps", "learning.phase4.hooks"},
        objectFactory = PicoFactory.class,
        plugin = {
                "pretty",
                "html:target/cucumber-reports/phase4-testng",
                "json:target/cucumber-json/phase4.json",
                "summary"
        }
)
public class Phase4CucumberTestNGRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}

