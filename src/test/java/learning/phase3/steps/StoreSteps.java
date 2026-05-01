package learning.phase3.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import framework.pages.StorePage;
import learning.phase3.context.BddContext;

public class StoreSteps {

    @Given("user opens the store page")
    public void userOpensTheStorePage() {
        StorePage storePage = new StorePage(BddContext.getPage());
        storePage.open();
    }

    @When("user searches for product keyword {string}")
    public void userSearchesForProductKeyword(String keyword) {
        StorePage storePage = new StorePage(BddContext.getPage());
        storePage.searchProducts(keyword);
    }

    @Then("at least one product title should contain {string}")
    public void atLeastOneProductTitleShouldContain(String keyword) {
        StorePage storePage = new StorePage(BddContext.getPage());
        boolean found = storePage.hasAtLeastOneTitleContaining(keyword);
        Assert.assertTrue(found, "Expected at least one product title containing keyword: " + keyword);
    }

    @Then("store should show no products found message")
    public void storeShouldShowNoProductsFoundMessage() {
        StorePage storePage = new StorePage(BddContext.getPage());
        boolean noResult = storePage.validateInvalidSearchReturnsNoResult();
        Assert.assertTrue(noResult, "Expected no products found message for invalid search.");
    }
}

