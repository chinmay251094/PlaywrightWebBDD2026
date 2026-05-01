package learning.phase2;

import framework.core.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import framework.pages.CartPage;
import framework.pages.HomePage;
import framework.pages.MyAccountPage;
import framework.pages.StorePage;

public class FrameworkFoundationTest extends BaseTest {

    @Test(description = "Phase 2: Validate homepage using HomePage object")
    public void validateHomePageWithPageObject() {
        HomePage homePage = new HomePage(page);
        homePage.open();

        Assert.assertTrue(homePage.isHeaderMenuVisible(), "Header menu should be visible on homepage");
    }

    @Test(description = "Phase 2: Validate store search for valid keyword using StorePage object")
    public void validateStoreSearchWithPageObject() {
        StorePage storePage = new StorePage(page);
        storePage.open();
        storePage.search("shirt");

        Assert.assertTrue(
                storePage.hasAtLeastOneTitleContaining("shirt"),
                "Expected at least one search result to contain the keyword 'shirt'"
        );
    }

    @Test(description = "Phase 2: Validate invalid login using MyAccountPage object")
    public void validateInvalidLoginWithPageObject() {
        MyAccountPage myAccountPage = new MyAccountPage(page);
        myAccountPage.open();
        myAccountPage.login("invalid_username", "invalid_password");

        Assert.assertTrue(myAccountPage.isErrorVisible(), "Error box should be visible for invalid login");
    }

    @Test(description = "Phase 2: Validate cart item count and quantity update with page objects")
    public void validateCartFlowWithPageObjects() {
        StorePage storePage = new StorePage(page);
        CartPage cartPage = new CartPage(page);

        storePage.open();
        storePage.addFirstNProductsToCart(2);
        storePage.goToCartFromStore();

        Assert.assertEquals(cartPage.getLineItemCount(), 2, "Expected two cart line items");

        cartPage.updateFirstItemQuantity(3);
        Assert.assertEquals(cartPage.getFirstItemQuantityValue(), "3", "Quantity should be updated to 3");
    }

    @Test(description = "Phase 2: Validate invalid search no-results text")
    public void validateInvalidSearchNoResultText() {
        StorePage storePage = new StorePage(page);

        storePage.open();
        storePage.searchProducts("noodles");
        boolean invalidSearchReturnsNoResult = storePage.validateInvalidSearchReturnsNoResult();

        Assert.assertTrue(invalidSearchReturnsNoResult, "Expected no-results message for invalid search keyword.");
    }

    @Test(description = "Phase 2: Validate footer menu is visible")
    public void validateFooterMenuVisible() {
        HomePage homePage = new HomePage(page);

        homePage.open();
        boolean isfooterMenuVisible = homePage.isFooterSectionLoaded();

        Assert.assertTrue(isfooterMenuVisible, "Expected footer section and footer links to be present.");
    }
}

