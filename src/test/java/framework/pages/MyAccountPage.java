package framework.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import framework.config.ConfigReader;
import framework.utils.SafeNavigation;

public class MyAccountPage {

    private final Page page;
    private final ConfigReader config = ConfigReader.getInstance();
    private final Locator usernameInput;
    private final Locator passwordInput;
    private final Locator loginButton;
    private final Locator errorBox;

    public MyAccountPage(Page page) {
        this.page = page;
        this.usernameInput = page.locator("#username");
        this.passwordInput = page.locator("#password");
        this.loginButton = page.locator("button[name='login']");
        this.errorBox = page.locator("ul.woocommerce-error");
    }

    public void open() {
        SafeNavigation.navigateWithRetry(
            page,
            config.getBaseUrl() + "/account/",
            config.getInt("nav.retry.max"),
            config.getInt("nav.retry.delay.ms"));
    }

    public void login(String username, String password) {
        usernameInput.fill(username);
        passwordInput.fill(password);
        loginButton.click();
    }

    public boolean isErrorVisible() {
        return errorBox.isVisible();
    }

    public boolean isLoginFormVisible() {
        return isUsernameInputVisible() && isPasswordInputVisible() && isLoginButtonVisible();
    }

    public String getErrorText() {
        return errorBox.textContent();
    }

    public boolean isUsernameInputVisible() {
        return usernameInput.isVisible();
    }

    public boolean isPasswordInputVisible() {
        return passwordInput.isVisible();
    }

    public boolean isLoginButtonVisible() {
        return loginButton.isVisible();
    }

    public void fillUsername(String username) {
        usernameInput.isVisible();
        usernameInput.fill(username);
    }

    public void fillPassword(String password) {
        passwordInput.isVisible();
        passwordInput.fill(password);
    }

    public void clickLogin() {
        loginButton.isVisible();
        loginButton.click();
    }
}
