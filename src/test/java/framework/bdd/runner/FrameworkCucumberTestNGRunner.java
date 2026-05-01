package framework.bdd.runner;

import io.cucumber.picocontainer.PicoFactory;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "classpath:features/framework",
        glue = {"framework.bdd.steps", "framework.bdd.hooks", "framework.bdd.context"},
        objectFactory = PicoFactory.class,
        plugin = {
                "pretty",
                "html:target/cucumber-reports/framework-testng",
                "json:target/cucumber-json/framework.json",
                "summary"
        }
)
public class FrameworkCucumberTestNGRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
