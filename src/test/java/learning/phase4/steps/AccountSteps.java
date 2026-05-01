package learning.phase4.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import learning.phase4.context.ScenarioContext;

public class AccountSteps {

    private final ScenarioContext context;

    public AccountSteps(ScenarioContext context) {
        this.context = context;
    }

    @Given("phase4 user opens the account page")
    public void phase4UserOpensTheAccountPage() {
        context.getMyAccountPage().open();
    }

    @Then("phase4 account login form should be visible")
    public void phase4AccountLoginFormShouldBeVisible() {
        Assert.assertTrue(
                context.getMyAccountPage().isLoginFormVisible(),
                "Expected login form to be visible on account page.");
    }

    @When("phase4 user logs in with invalid username {string} and password {string}")
    public void phase4UserLogsInWithInvalidUsernameAndPassword(String username, String password) {
        context.getMyAccountPage().login(username, password);
    }

    @Then("phase4 account should show login error")
    public void phase4AccountShouldShowLoginError() {
        Assert.assertTrue(
                context.getMyAccountPage().isErrorVisible(),
                "Expected login error box to be visible.");
    }

    @Then("phase4 username field is visible to the user")
    public void phase4UsernameFieldIsVisibleToTheUser() {
        Assert.assertTrue(
                context.getMyAccountPage().isUsernameInputVisible(),
                "Expected username input to be visible.");
    }

    @Then("phase4 login button is visible to the user")
    public void phase4LoginButtonIsVisibleToTheUser() {
        Assert.assertTrue(
                context.getMyAccountPage().isLoginButtonVisible(),
                "Expected login button to be visible.");
    }

    @Then("phase4 password field is visible to the user")
    public void phase4PasswordFieldIsVisibleToTheUser() {
        Assert.assertTrue(
                context.getMyAccountPage().isPasswordInputVisible(),
                "Expected password input to be visible.");
    }
}

