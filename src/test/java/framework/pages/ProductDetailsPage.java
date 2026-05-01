package framework.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import framework.utils.WaitUtils;

public class ProductDetailsPage {

    private final Locator productTitle;
    private final Locator productDescription;
    private final Locator productAddToCart;

    public ProductDetailsPage(Page page) {
        this.productTitle = page.locator(".product_title");
        this.productDescription = page.locator("#tab-description, .woocommerce-product-details__short-description").first();
        this.productAddToCart = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Add to cart"));
    }

    public boolean isProductVisibleUsingName(String name) {
        WaitUtils.waitForVisible(productTitle);
        String title = productTitle.textContent();
        if (title == null) {
            return false;
        }
        return title.trim().equalsIgnoreCase(name);
    }

    public boolean isProductDescriptionVisible() {
        WaitUtils.waitForVisible(productDescription);
        return productDescription.isVisible();
    }

    public boolean isProductAddToCartVisible() {
        WaitUtils.waitForVisible(productAddToCart);
        return productAddToCart.isVisible();
    }
}
