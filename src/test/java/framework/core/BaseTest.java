package framework.core;

import com.microsoft.playwright.Page;
import framework.drivers.DriverFactory;
import framework.utils.ScreenshotUtils;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected DriverFactory driverFactory;
    protected Page page;

    @BeforeMethod
    public void setUp() {
        driverFactory = new DriverFactory();
        driverFactory.initDriver();
        page = driverFactory.getPage();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (!result.isSuccess() && page != null) {
            ScreenshotUtils.captureFailureScreenshot(page, result.getMethod().getMethodName());
        }
        if (driverFactory != null) {
            driverFactory.closeDriver();
        }
        page = null;
        driverFactory = null;
    }
}
