package learning.phase7.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import framework.data.ExcelDataReader;
import org.testng.Assert;
import org.testng.SkipException;
import learning.phase4.context.ScenarioContext;
import learning.phase7.context.DataDrivenContext;

import java.util.Map;

public class AccountDataDrivenSteps {

    private final ScenarioContext scenarioContext;
    private final DataDrivenContext dataDrivenContext;
    private final ExcelDataReader excelDataReader;

    public AccountDataDrivenSteps(ScenarioContext scenarioContext, DataDrivenContext dataDrivenContext) {
        this.scenarioContext = scenarioContext;
        this.dataDrivenContext = dataDrivenContext;
        this.excelDataReader = new ExcelDataReader();
    }

    @Given("phase7 user opens the account page")
    public void phase7UserOpensTheAccountPage() {
        scenarioContext.getMyAccountPage().open();
        Assert.assertTrue(
                scenarioContext.getMyAccountPage().isLoginFormVisible(),
                "Expected login form to be visible on account page.");
    }

    @When("phase7 user logs in using excel row {string} from sheet {string}")
    public void phase7UserLogsInUsingExcelRow(String testCaseId, String sheetName) {
        Map<String, String> row = excelDataReader.getRowByKey(
                "testdata/account-login-data.xlsx",
                sheetName,
                "test_case_id",
                testCaseId);

        dataDrivenContext.setCurrentRow(row);

        String runFlag = dataDrivenContext.getValue("run_flag");
        if (runFlag == null || runFlag.length() == 0) {
            runFlag = "Y";
        }
        boolean shouldRun = "Y".equalsIgnoreCase(runFlag);
        dataDrivenContext.setShouldExecuteCurrentRow(shouldRun);
        if (!shouldRun) {
            throw new SkipException("Skipping test case '" + testCaseId + "' because run_flag is '" + runFlag + "'");
        }

        String username = dataDrivenContext.getValue("username");
        String password = dataDrivenContext.getValue("password");

        scenarioContext.getMyAccountPage().login(username, password);
    }

    @Then("phase7 account should show login error containing expected text from excel")
    public void phase7AccountShouldShowLoginErrorContainingExpectedTextFromExcel() {
        if (!dataDrivenContext.shouldExecuteCurrentRow()) {
            return;
        }

        String expectedSnippet = dataDrivenContext.getValue("expected_error_snippet");
        String actualError = scenarioContext.getMyAccountPage().getErrorText();

        Assert.assertNotNull(actualError, "Expected login error text, but value was null.");
        Assert.assertTrue(
                actualError.toLowerCase().contains(expectedSnippet.toLowerCase()),
                "Expected error to contain snippet '" + expectedSnippet + "' but was: " + actualError);
    }
}

