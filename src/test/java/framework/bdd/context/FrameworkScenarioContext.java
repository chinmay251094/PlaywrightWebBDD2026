package framework.bdd.context;

import com.microsoft.playwright.Page;
import framework.drivers.DriverFactory;
import framework.pages.HomePage;
import framework.pages.MyAccountPage;

public class FrameworkScenarioContext {

    private DriverFactory driverFactory;
    private Page page;
    private HomePage homePage;
    private MyAccountPage accountPage;

    public void start() {
        driverFactory = new DriverFactory();
        driverFactory.initDriver();
        page = driverFactory.getPage();
    }

    public void stop() {
        if (driverFactory != null) {
            driverFactory.closeDriver();
        }
        driverFactory = null;
        page = null;
        homePage = null;
        accountPage = null;
    }

    public Page getPage() {
        if (page == null) {
            throw new IllegalStateException("Framework scenario page is not initialized. Ensure @Before hook ran.");
        }
        return page;
    }

    public HomePage getHomePage() {
        if (homePage == null) {
            homePage = new HomePage(getPage());
        }
        return homePage;
    }

    public MyAccountPage getAccountPage() {
        if (accountPage == null) {
            accountPage = new MyAccountPage(getPage());
        }
        return accountPage;
    }
}
