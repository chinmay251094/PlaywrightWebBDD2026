package framework.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CartPage {

    private final Locator cartRows;
    private final Locator firstQuantityInput;
    private final Locator updateCartButton;

    public CartPage(Page page) {
        this.cartRows = page.locator("tr.woocommerce-cart-form__cart-item");
        this.firstQuantityInput = page.locator("input.qty").first();
        this.updateCartButton = page.locator("button[name='update_cart']");
    }

    public int getLineItemCount() {
        return cartRows.count();
    }

    public void updateFirstItemQuantity(int quantity) {
        firstQuantityInput.fill(String.valueOf(quantity));
        updateCartButton.click();
    }

    public String getFirstItemQuantityValue() {
        return firstQuantityInput.inputValue();
    }
}
