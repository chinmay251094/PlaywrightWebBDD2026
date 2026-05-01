package framework.bdd.steps;

import framework.bdd.context.FrameworkScenarioContext;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.testng.Assert;

public class FrameworkLoginSteps {
    private final FrameworkScenarioContext context;

    public FrameworkLoginSteps(FrameworkScenarioContext context) {
        this.context = context;
    }

    @Then("user should be displayed username field")
    public void userShouldBeDisplayedUsernameField() {
        Assert.assertTrue(
            context.getAccountPage().isUsernameInputVisible(),
            "Expected username field to be visible on account page"
        );
    }

    @And("user should be displayed password field")
    public void userShouldBeDisplayedPasswordField() {
        Assert.assertTrue(
            context.getAccountPage().isPasswordInputVisible(),
            "Expected password field to be visible on account page"
        );
    }

    @And("user should be displayed login button")
    public void userShouldBeDisplayedLoginButton() {
        Assert.assertTrue(
            context.getAccountPage().isLoginButtonVisible(),
            "Expected login button to be visible on account page"
        );
    }

    @When("user logs in with username {string} and password {string}")
    public void userLogsInWithUsernameAndPassword(String uname, String pwd) {
        context.getAccountPage().login(uname, pwd);
    }

    @Then("user should be displayed error on invalid login")
    public void userShouldBeDisplayedErrorOnInvalidLogin() {
        Assert.assertTrue(
            context.getAccountPage().isErrorVisible(),
            "Expected error banner to be displayed for invalid login"
        );
    }

    @And("error text should contain {string}")
    public void errorTextShouldContain(String expectedSnippet) {
        String actualError = context.getAccountPage().getErrorText();
        Assert.assertNotNull(actualError, "Expected login error text, but value was null.");
        Assert.assertTrue(
                actualError.toLowerCase().contains(expectedSnippet.toLowerCase()),
                "Expected error text to contain '" + expectedSnippet + "' but was: " + actualError);
    }
}
