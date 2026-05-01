package learning.phase4.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import learning.phase4.context.ScenarioContext;

public class HomeSteps {

    private final ScenarioContext context;

    public HomeSteps(ScenarioContext context) {
        this.context = context;
    }

    @Given("phase4 user opens the home page")
    public void phase4UserOpensTheHomePage() {
        context.getHomePage().open();
    }

    @Then("phase4 home page header should be visible")
    public void phase4HomePageHeaderShouldBeVisible() {
        Assert.assertTrue(
                context.getHomePage().isHeaderMenuVisible(),
                "Expected header menu to be visible on home page.");
    }

    @Then("phase4 home page footer should be loaded")
    public void phase4HomePageFooterShouldBeLoaded() {
        Assert.assertTrue(
                context.getHomePage().isFooterSectionLoaded(),
                "Expected footer section and footer links to be visible.");
    }
}

