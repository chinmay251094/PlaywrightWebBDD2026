package learning.phase3.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import framework.pages.HomePage;
import learning.phase3.context.BddContext;

public class HomeSteps {

    @Given("user opens the home page")
    public void userOpensTheHomePage() {
        HomePage homePage = new HomePage(BddContext.getPage());
        homePage.open();
    }

    @Then("home page header menu should be visible")
    public void homePageHeaderMenuShouldBeVisible() {
        HomePage homePage = new HomePage(BddContext.getPage());
        Assert.assertTrue(homePage.isHeaderMenuVisible(), "Expected header menu to be visible on home page.");
    }

    @Then("home page footer section should be loaded")
    public void homePageFooterSectionShouldBeLoaded() {
        HomePage homePage = new HomePage(BddContext.getPage());
        Assert.assertTrue(homePage.isFooterSectionLoaded(), "Expected footer section and footer links to be visible.");
    }
}

