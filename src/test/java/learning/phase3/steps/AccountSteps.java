package learning.phase3.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import framework.pages.MyAccountPage;
import learning.phase3.context.BddContext;

public class AccountSteps {

    @Given("user opens the account page")
    public void userOpensTheAccountPage() {
        MyAccountPage myAccountPage = new MyAccountPage(BddContext.getPage());
        myAccountPage.open();
    }

    @Then("account login form should be visible")
    public void accountLoginFormShouldBeVisible() {
        MyAccountPage myAccountPage = new MyAccountPage(BddContext.getPage());
        Assert.assertTrue(myAccountPage.isLoginFormVisible(), "Expected login form to be visible on account page.");
    }

    @When("user logs in with username {string} and password {string}")
    public void userLogsInWithUsernameAndPassword(String username, String password) {
        MyAccountPage myAccountPage = new MyAccountPage(BddContext.getPage());
        myAccountPage.login(username, password);
    }

    @Then("account page should show login error")
    public void accountPageShouldShowLoginError() {
        MyAccountPage myAccountPage = new MyAccountPage(BddContext.getPage());
        Assert.assertTrue(myAccountPage.isErrorVisible(), "Expected login error box to be visible.");
    }

    @Then("all fields to login should be displayed to the user")
    public void allFieldsToLoginShouldBeDisplayedToTheUser() {
        MyAccountPage myAccountPage = new MyAccountPage(BddContext.getPage());
        Assert.assertTrue(myAccountPage.isUsernameInputVisible(), "Expected username input to be visible.");
        Assert.assertTrue(myAccountPage.isPasswordInputVisible(), "Expected password input to be visible.");
        Assert.assertTrue(myAccountPage.isLoginButtonVisible(), "Expected login button to be visible.");
    }
}

