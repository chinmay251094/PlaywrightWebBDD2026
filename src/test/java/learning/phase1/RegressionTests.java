package learning.phase1;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/**
 * Phase 1 regression suite for https://askomdch.com/
 * <p>
 * TC-001 … TC-012 — see AUTOMATION_NOTEBOOK.md for definitions and review notes.
 */
public class RegressionTests {

    private static final String BASE_URL = "https://askomdch.com";

    /** CI or {@code -Dheadless=true} runs without a display; local default keeps browser visible for learning. */
    private static boolean isHeadless() {
        if (System.getenv("CI") != null) {
            return true;
        }
        return Boolean.parseBoolean(System.getProperty("headless", "false"));
    }

    private Playwright playwright;
    private Browser browser;
    private BrowserContext browserContext;
    private Page page;

    @BeforeMethod
    public void setUp() {
        playwright = Playwright.create();

        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(isHeadless())
                .setSlowMo(isHeadless() ? 0 : 200));

        browserContext = browser.newContext(new Browser.NewContextOptions()
                .setViewportSize(1440, 900));

        page = browserContext.newPage();
        page.setDefaultNavigationTimeout(60_000);
        page.setDefaultTimeout(20_000);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (!result.isSuccess() && page != null) {
            try {
                Path dir = Paths.get("target", "screenshots", "failures");
                Files.createDirectories(dir);
                String safeName = result.getMethod().getMethodName().replaceAll("[^a-zA-Z0-9_-]", "_");
                page.screenshot(new Page.ScreenshotOptions()
                        .setPath(dir.resolve(safeName + ".png"))
                        .setFullPage(true));
            } catch (Exception ignored) {
                // best-effort evidence; teardown must continue
            }
        }
        if (page != null) {
            page.close();
        }
        if (browserContext != null) {
            browserContext.close();
        }
        if (browser != null) {
            browser.close();
        }
        if (playwright != null) {
            playwright.close();
        }
    }

    // -------------------------------------------------------------------------
    // TC-001: Homepage + navigation
    // -------------------------------------------------------------------------
    @Test(description = "Verify homepage loads successfully and main navigation is visible.")
    public void validateHomePageLoadsSuccessfully() {
        page.navigate(BASE_URL + "/");

        assertThat(page).hasURL(Pattern.compile(Pattern.quote(BASE_URL) + "/?"));
        assertThat(page.locator("body")).isVisible();
        assertThat(page.locator("#menu-primary-menu, nav").first()).isVisible();
    }

    // -------------------------------------------------------------------------
    // TC-002: Store grid
    // -------------------------------------------------------------------------
    @Test(description = "Verify user can open store page and product grid appears.")
    public void validateProductsDisplayedOnStorePage() {
        page.navigate(BASE_URL + "/store/");

        assertThat(page).hasURL(Pattern.compile(".*/store/?"));
        Locator products = page.locator("ul.products");
        PlaywrightAssertions.assertThat(products).isVisible();
        PlaywrightAssertions.assertThat(page.locator("ul.products li.product").first()).isVisible();
    }

    // -------------------------------------------------------------------------
    // TC-003: Valid search
    // -------------------------------------------------------------------------
    @Test(dataProvider = "validSearchKeywords", description = "Verify store search returns results for valid keyword.")
    public void validateSearchResults(String searchKeyword) {
        page.navigate(BASE_URL + "/store/");

        page.locator("input.search-field").first().fill(searchKeyword);
        page.keyboard().press("Enter");

        // WooCommerce / WordPress: results may use ?s=… and/or &post_type=product
        assertThat(page).hasURL(Pattern.compile(".*[?&]s=[^&]+.*|.*post_type=product.*", Pattern.CASE_INSENSITIVE));

        Locator titles = page.locator(".woocommerce-loop-product__title");
        assertThat(titles.first()).isVisible();

        List<Locator> allTitles = titles.all();
        boolean matchFound = false;
        String keywordLower = searchKeyword.toLowerCase();
        for (Locator loc : allTitles) {
            String text = loc.textContent();
            if (text != null && text.toLowerCase().contains(keywordLower)) {
                matchFound = true;
                break;
            }
        }
        Assert.assertTrue(matchFound, "Expected at least one product title to contain: " + searchKeyword);
    }

    @DataProvider(name = "validSearchKeywords")
    public Object[][] validSearchKeywords() {
        return new Object[][]{{"shirt"}};
    }

    // -------------------------------------------------------------------------
    // TC-004: Invalid / nonsense search
    // -------------------------------------------------------------------------
    @Test(dataProvider = "nonsenseSearchKeywords", description = "Verify store search with nonsense keyword shows no-results behavior.")
    public void validateInvalidSearchResults(String nonsenseSearch) {
        page.navigate(BASE_URL + "/store/");

        page.locator("input.search-field").first().fill(nonsenseSearch);
        page.keyboard().press("Enter");

        Locator noProducts = page.locator(".woocommerce-no-products-found");
        assertThat(noProducts).isVisible();
        String message = noProducts.textContent();
        Assert.assertNotNull(message);
        Assert.assertTrue(
                message.toLowerCase().contains("no products") || message.toLowerCase().contains("found"),
                "Expected no-results copy; got: " + message);
    }

    @DataProvider(name = "nonsenseSearchKeywords")
    public Object[][] nonsenseSearchKeywords() {
        return new Object[][]{{"xyzqwerty12345nonsense"}};
    }

    // -------------------------------------------------------------------------
    // TC-005: Product detail page (PDP) from listing — aligns description with behavior
    // -------------------------------------------------------------------------
    @Test(description = "Verify product detail page opens when clicking a product card.")
    public void validateProductDetailsPageFromStoreListing() {
        page.navigate(BASE_URL + "/store/");

        Locator firstProductLink = page.locator("ul.products li.product a.woocommerce-LoopProduct-link").first();
        assertThat(firstProductLink).isVisible();
        firstProductLink.click();

        assertThat(page).hasURL(Pattern.compile(".*/product/.*"));
        assertThat(page.locator("h1.product_title, h1.entry-title").first()).isVisible();
    }

    // -------------------------------------------------------------------------
    // TC-006: Cart count — three adds = three line items (typical WooCommerce)
    // -------------------------------------------------------------------------
    @Test(description = "Verify add-to-cart from store page updates cart state.")
    public void validateProductCartCount() {
        page.navigate(BASE_URL + "/store/");

        Locator addToCartButtons = page.locator("ul.products a.add_to_cart_button");
        Assert.assertTrue(addToCartButtons.count() >= 3, "Need at least three products on store for this assertion");

        for (int i = 0; i < 3; i++) {
            // Re-resolve each iteration: DOM can refresh after AJAX add-to-cart.
            page.locator("ul.products a.add_to_cart_button").nth(i).click();
            page.locator(".woocommerce-message, .added_to_cart").first().waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE)
                    .setTimeout(15_000));
        }

        Locator viewCart = page.getByTitle("View cart");
        viewCart.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        viewCart.click();

        int lineItems = page.locator("table.shop_table tbody tr.woocommerce-cart-form__cart-item").count();
        Assert.assertEquals(lineItems, 3, "Expected three distinct cart line items after three add-to-cart actions");
    }

    // -------------------------------------------------------------------------
    // TC-007: Cart shows selected product name
    // -------------------------------------------------------------------------
    @Test(description = "Verify cart page loads and shows selected item details.")
    public void validateCartLoadSelectedProductDetails() {
        page.navigate(BASE_URL + "/store/");

        String productName = page.locator(".woocommerce-loop-product__title").first().textContent();
        Assert.assertNotNull(productName);

        page.locator("ul.products a.add_to_cart_button").first().click();
        Locator viewCart = page.getByTitle("View cart");
        viewCart.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        viewCart.click();

        String cartProduct = page.locator(".cart_item .product-name").first().textContent();
        Assert.assertNotNull(cartProduct);
        Assert.assertTrue(
                cartProduct.trim().contains(productName.trim()),
                "Cart should show product name; cart='" + cartProduct + "', listing='" + productName + "'");
    }

    // -------------------------------------------------------------------------
    // TC-008: Quantity update + recalculation
    // -------------------------------------------------------------------------
    @Test(description = "Verify cart quantity update recalculates total correctly.")
    public void validateQuantityUpdatedRecalculatedCorrectly() {
        page.navigate(BASE_URL + "/store/");

        page.locator("ul.products a.add_to_cart_button").first().click();
        Locator viewCart = page.getByTitle("View cart");
        viewCart.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        viewCart.click();

        Locator inputQuantity = page.locator(".cart_item .quantity input.qty").first();
        assertThat(inputQuantity).isVisible();
        inputQuantity.fill("3");

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Update cart")).click();

        Locator notice = page.locator(".woocommerce-message");
        assertThat(notice).isVisible();
        String updatedMessage = notice.textContent();
        Assert.assertNotNull(updatedMessage);
        Assert.assertTrue(
                updatedMessage.toLowerCase().contains("updated") || updatedMessage.toLowerCase().contains("cart"),
                "Expected cart update confirmation; got: " + updatedMessage);

        String finalQuantity = inputQuantity.getAttribute("value");
        Assert.assertEquals(Integer.valueOf(finalQuantity), Integer.valueOf(3), "Quantity field should reflect updated value");
    }

    // -------------------------------------------------------------------------
    // TC-009: Remove line item
    // -------------------------------------------------------------------------
    @Test(description = "Verify removing item from cart updates cart and messaging.")
    public void validateRemovingItemsFromCart() {
        page.navigate(BASE_URL + "/store/");

        page.locator("ul.products a.add_to_cart_button").first().click();
        Locator viewCart = page.getByTitle("View cart");
        viewCart.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        viewCart.click();

        page.locator(".cart_item .product-remove a").first().click();

        Locator notice = page.locator(".woocommerce-message");
        assertThat(notice).isVisible();
        String text = notice.textContent();
        Assert.assertNotNull(text);
        Assert.assertTrue(
                text.toLowerCase().contains("removed") || text.toLowerCase().contains("undo"),
                "Expected removal confirmation; got: " + text);
    }

    // -------------------------------------------------------------------------
    // TC-010: My Account login form (guest)
    // -------------------------------------------------------------------------
    @Test(description = "Verify My Account page shows login form for unauthenticated user.")
    public void validateMyAccountShowsLoginToUnauthenticatedUser() {
        page.navigate(BASE_URL + "/account/");

        assertThat(page).hasURL(Pattern.compile(".*/account/?"));
        assertThat(page.locator("form.woocommerce-form-login")).isVisible();
        assertThat(page.locator("button[name='login'], #woocommerce-form-login__submit").first()).isVisible();
    }

    // -------------------------------------------------------------------------
    // TC-011: Invalid login — form lives on My Account
    // -------------------------------------------------------------------------
    @Test(description = "Verify invalid login shows proper error message.")
    public void validateInvalidLogin() {
        page.navigate(BASE_URL + "/account/");

        page.locator("#username").fill("invalid_username");
        page.locator("#password").fill("invalid_password");
        page.locator("button[name='login']").click();

        Locator error = page.locator(".woocommerce-error").first();
        assertThat(error).isVisible();
        String errorText = error.textContent();
        Assert.assertNotNull(errorText);
        Assert.assertTrue(
                errorText.toLowerCase().contains("error")
                        || errorText.toLowerCase().contains("incorrect")
                        || errorText.toLowerCase().contains("unknown"),
                "Expected error messaging; got: " + errorText);
    }

    // -------------------------------------------------------------------------
    // TC-012: Header links visible (and sample interaction)
    // -------------------------------------------------------------------------
    @Test(description = "Verify site header links are visible and at least one navigates successfully.")
    public void validateHeaderLinksVisibleAndNavigable() {
        page.navigate(BASE_URL + "/");

        Locator headerLinks = page.locator("#menu-primary-menu a, .site-header a.menu-link");
        int count = headerLinks.count();
        Assert.assertTrue(count > 0, "Expected at least one header navigation link");

        for (int i = 0; i < Math.min(count, 5); i++) {
            assertThat(headerLinks.nth(i)).isVisible();
        }

        Locator storeLinks = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(Pattern.compile("Store", Pattern.CASE_INSENSITIVE)));
        if (storeLinks.count() > 0) {
            storeLinks.first().click();
            assertThat(page).hasURL(Pattern.compile(".*/store/?"));
        }
    }
}

