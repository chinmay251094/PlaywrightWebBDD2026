package framework.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import framework.config.ConfigReader;
import framework.utils.SafeNavigation;

public class HomePage {

    private final Page page;
    private final ConfigReader config = ConfigReader.getInstance();
    private final Locator headerMenu;
    private final Locator footerSection;
    private final Locator footerLinks;

    public HomePage(Page page) {
        this.page = page;
        this.headerMenu = page.locator(".main-header-menu").first();
        this.footerSection = page.locator(".site-primary-footer-wrap").first();
        this.footerLinks = page.locator(".site-primary-footer-wrap a");
    }

    public void open() {
        SafeNavigation.navigateWithRetry(
                page,
                config.getBaseUrl() + "/",
                config.getInt("nav.retry.max"),
                config.getInt("nav.retry.delay.ms"));
    }

    public boolean isHeaderMenuVisible() {
        return headerMenu.isVisible();
    }

    public boolean isFooterSectionLoaded() {
        return footerSection.isVisible() && footerLinks.count() > 0;
    }
}
