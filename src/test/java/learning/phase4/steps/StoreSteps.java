package learning.phase4.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import learning.phase4.context.ScenarioContext;

public class StoreSteps {

    private final ScenarioContext context;

    public StoreSteps(ScenarioContext context) {
        this.context = context;
    }

    @Given("phase4 user opens the store page")
    public void phase4UserOpensTheStorePage() {
        context.getStorePage().open();
    }

    @When("phase4 user searches keyword {string}")
    public void phase4UserSearchesKeyword(String keyword) {
        context.getStorePage().searchProducts(keyword);
    }

    @Then("phase4 store should return titles containing {string}")
    public void phase4StoreShouldReturnTitlesContaining(String keyword) {
        Assert.assertTrue(
                context.getStorePage().hasAtLeastOneTitleContaining(keyword),
                "Expected at least one product title containing keyword: " + keyword);
    }

    @Then("phase4 store should show no-result message")
    public void phase4StoreShouldShowNoResultMessage() {
        Assert.assertTrue(
                context.getStorePage().validateInvalidSearchReturnsNoResult(),
                "Expected no products found message for invalid search.");
    }

    @When("phase4 user selects a product by {string}")
    public void phaseUserSelectsAProductBy(String prodName) {
        context.getStorePage().userSelectsProductByName(prodName);
    }

    @Then("phase4 user should be displayed product details on details page with {string}")
    public void phaseUserShouldBeDisplayedProductDetailsOnDetailsPage(String product) {
        Assert.assertTrue(
                context.getProductDetailsPage().isProductVisibleUsingName(product),
                "Expected selected product title to match: " + product);
        Assert.assertTrue(
                context.getProductDetailsPage().isProductDescriptionVisible(),
                "Expected product description to be visible on details page.");
        Assert.assertTrue(
                context.getProductDetailsPage().isProductAddToCartVisible(),
                "Expected Add to cart button to be visible on details page.");
    }
}

