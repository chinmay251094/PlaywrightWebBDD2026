package framework.drivers;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import framework.config.ConfigReader;
import framework.exceptions.FrameworkException;

public class DriverFactory {

    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private Page page;

    public void initDriver() {
        ConfigReader config = ConfigReader.getInstance();
        String browserName = config.getRequired("browser");
        boolean headless = config.getBoolean("headless");
        int slowMo = config.getInt("slow.mo");

        try {
            playwright = Playwright.create();
            BrowserTypeLaunch launch = new BrowserTypeLaunch(headless, slowMo);
            if ("firefox".equalsIgnoreCase(browserName)) {
                browser = playwright.firefox().launch(launch.options);
            } else if ("webkit".equalsIgnoreCase(browserName)) {
                browser = playwright.webkit().launch(launch.options);
            } else {
                browser = playwright.chromium().launch(launch.options);
            }

            context = browser.newContext(new Browser.NewContextOptions()
                    .setViewportSize(config.getInt("viewport.width"), config.getInt("viewport.height")));
            page = context.newPage();
            page.setDefaultTimeout(config.getInt("default.timeout.ms"));
            page.setDefaultNavigationTimeout(config.getInt("navigation.timeout.ms"));
        } catch (Exception e) {
            throw new FrameworkException("Unable to initialize Playwright driver", e);
        }
    }

    public Page getPage() {
        return page;
    }

    public void closeDriver() {
        if (context != null) {
            context.close();
        }
        if (browser != null) {
            browser.close();
        }
        if (playwright != null) {
            playwright.close();
        }
        context = null;
        browser = null;
        playwright = null;
        page = null;
    }

    private static class BrowserTypeLaunch {
        private final BrowserType.LaunchOptions options;

        private BrowserTypeLaunch(boolean headless, int slowMo) {
            this.options = new BrowserType.LaunchOptions()
                    .setHeadless(headless)
                    .setSlowMo((double) slowMo);
        }
    }
}
