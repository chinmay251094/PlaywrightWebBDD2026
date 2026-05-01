package framework.bdd.steps;

import framework.bdd.context.FrameworkScenarioContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.testng.Assert;

public class FrameworkHomeSteps {

    private final FrameworkScenarioContext context;

    public FrameworkHomeSteps(FrameworkScenarioContext context) {
        this.context = context;
    }

    @Given("framework user opens the home page")
    public void frameworkUserOpensTheHomePage() {
        context.getHomePage().open();
    }

    @Given("framework user opens the account page")
    public void frameworkUserOpensTheAccountPage() {
        context.getAccountPage().open();
    }

    @Then("framework home page header menu should be visible")
    public void frameworkHomePageHeaderMenuShouldBeVisible() {
        Assert.assertTrue(
                context.getHomePage().isHeaderMenuVisible(),
                "Expected framework home page header menu to be visible");
    }

    @Then("framework home page footer section should be loaded")
    public void frameworkHomePageFooterSectionShouldBeLoaded() {
        Assert.assertTrue(
                context.getHomePage().isFooterSectionLoaded(),
                "Expected framework home page footer section to be loaded");
    }
}
