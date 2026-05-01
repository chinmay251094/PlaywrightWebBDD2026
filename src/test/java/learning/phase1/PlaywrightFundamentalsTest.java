package learning.phase1;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.WaitForSelectorState;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Paths;
import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class PlaywrightFundamentalsTest {

    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private Page page;

    private static final String BASE_URL = "https://askomdch.com";

    @BeforeMethod
    public void setUp() {
        playwright = Playwright.create();

        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(false)
                .setSlowMo(150));

        context = browser.newContext(new Browser.NewContextOptions()
                .setViewportSize(1440, 900));

        page = context.newPage();
    }

    @Test(description = "Verify homepage loads and key visual elements are visible")
    public void verifyHomePageLoadsSuccessfully() {
        page.navigate(BASE_URL);

        assertThat(page).hasURL(BASE_URL + "/");
        assertThat(page).hasTitle(Pattern.compile(".*AskOmDch.*"));

        Locator body = page.locator("body");
        assertThat(body).isVisible();

        Locator headerMenu = page.locator("#menu-primary-menu");
        assertThat(headerMenu).isVisible();
    }

    @Test(description = "Verify user can open store page and see products")
    public void verifyStorePageAndProducts() {
        page.navigate(BASE_URL + "/store");

        assertThat(page).hasURL(Pattern.compile(".*/store/?$"));

        Locator productsGrid = page.locator("ul.products");
        productsGrid.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        assertThat(productsGrid).isVisible();

        Locator productCards = page.locator("ul.products li.product");
        assertThat(productCards.first()).isVisible();
    }

    @Test(description = "Verify search flow on store page works for a sample keyword")
    public void verifyStoreSearchFlow() {
        page.navigate(BASE_URL + "/store");

        Locator searchInput = page.locator("input[type='search']");
        searchInput.fill("shirt");

        Locator searchButton = page.locator("button[value='Search']");
        searchButton.click();

        assertThat(page).hasURL(Pattern.compile(".*s=shirt.*"));

        Locator resultContainer = page.locator("main");
        assertThat(resultContainer).isVisible();

        page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get("target", "screenshots", "store-search-shirt.png"))
                .setFullPage(true));
    }

    @Test(description = "Verify My Account page displays login form for unauthenticated user")
    public void verifyMyAccountLoginFormVisible() {
        page.navigate(BASE_URL + "/account/");

        assertThat(page).hasURL(Pattern.compile(".*/account/?$"));

        Locator usernameInput = page.locator("#username");
        Locator passwordInput = page.locator("#password");
        Locator loginButton = page.locator("button[name='login']");

        assertThat(usernameInput).isVisible();
        assertThat(passwordInput).isVisible();
        assertThat(loginButton).isVisible();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (page != null) {
            page.close();
        }
        if (context != null) {
            context.close();
        }
        if (browser != null) {
            browser.close();
        }
        if (playwright != null) {
            playwright.close();
        }
    }
}

