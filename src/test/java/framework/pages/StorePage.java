package framework.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import framework.config.ConfigReader;
import framework.utils.SafeNavigation;
import framework.utils.WaitUtils;

public class StorePage {

    private final Page page;
    private final ConfigReader config = ConfigReader.getInstance();

    private final Locator searchInput;
    private final Locator searchButton;
    private final Locator productTitles;
    private final Locator addToCartButtons;
    private final Locator noProductsMessage;
    private final Locator viewCartLink;

    public StorePage(Page page) {
        this.page = page;
        this.searchInput = page.locator("#woocommerce-product-search-field-0");
        this.searchButton = page.locator("button[value='Search']");
        this.productTitles = page.locator(".woocommerce-loop-product__title");
        this.addToCartButtons = page.locator("a.add_to_cart_button");
        this.noProductsMessage = page.locator(".woocommerce-info");
        this.viewCartLink = page.locator("a.added_to_cart");
    }

    public void open() {
        SafeNavigation.navigateWithRetry(
                page,
                config.getBaseUrl() + "/store/",
                config.getInt("nav.retry.max"),
                config.getInt("nav.retry.delay.ms"));
    }

    public void search(String keyword) {
        searchProducts(keyword);
    }

    public void searchProducts(String keyword) {
        searchInput.fill(keyword);
        searchButton.click();
    }

    public boolean hasAtLeastOneTitleContaining(String keyword) {
        int count = productTitles.count();
        for (int i = 0; i < count; i++) {
            String text = productTitles.nth(i).textContent();
            if (text != null && text.toLowerCase().contains(keyword.toLowerCase())) {
                return true;
            }
        }
        return false;
    }

    public boolean validateInvalidSearchReturnsNoResult() {
        return noProductsMessage.isVisible() && noProductsMessage.textContent().contains("No products");
    }

    public void addFirstNProductsToCart(int n) {
        int count = addToCartButtons.count();
        int limit = Math.min(count, n);
        for (int i = 0; i < limit; i++) {
            Locator button = addToCartButtons.nth(i);
            button.click();
            WaitUtils.waitForVisible(viewCartLink.first());
        }
    }

    public void goToCartFromStore() {
        viewCartLink.first().click();
    }

    public void openFirstProductDetails() {
        productTitles.first().click();
    }

    public void userSelectsProductByName(String productName) {
        int count = productTitles.count();
        for (int i = 0; i < count; i++) {
            Locator title = productTitles.nth(i);
            String text = title.textContent();
            if (text != null && text.trim().equalsIgnoreCase(productName)) {
                title.click();
                return;
            }
        }
        throw new IllegalStateException("Product not found on store page: " + productName);
    }
}
