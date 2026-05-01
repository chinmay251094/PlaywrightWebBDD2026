package learning.phase4.context;

import com.microsoft.playwright.Page;
import framework.drivers.DriverFactory;
import framework.pages.HomePage;
import framework.pages.MyAccountPage;
import framework.pages.ProductDetailsPage;
import framework.pages.StorePage;

/**
 * Scenario-scoped context shared through Cucumber DI (PicoContainer).
 * Keeps one browser/page per scenario and exposes reusable page objects.
 */
public class ScenarioContext {

    private DriverFactory driverFactory;
    private Page page;

    private HomePage homePage;
    private StorePage storePage;
    private MyAccountPage myAccountPage;
    private ProductDetailsPage productDetailsPage;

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
        storePage = null;
        myAccountPage = null;
        productDetailsPage = null;
    }

    public Page getPage() {
        if (page == null) {
            throw new IllegalStateException("Scenario page is not initialized. Ensure @Before hook ran.");
        }
        return page;
    }

    public HomePage getHomePage() {
        if (homePage == null) {
            homePage = new HomePage(getPage());
        }
        return homePage;
    }

    public StorePage getStorePage() {
        if (storePage == null) {
            storePage = new StorePage(getPage());
        }
        return storePage;
    }

    public MyAccountPage getMyAccountPage() {
        if (myAccountPage == null) {
            myAccountPage = new MyAccountPage(getPage());
        }
        return myAccountPage;
    }

    public ProductDetailsPage getProductDetailsPage() {
        if(productDetailsPage == null) {
            productDetailsPage = new ProductDetailsPage(getPage());
        }
        return productDetailsPage;
    }
}

