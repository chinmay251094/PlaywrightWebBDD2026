package learning.phase3.context;

import com.microsoft.playwright.Page;
import framework.drivers.DriverFactory;

public class BddContext {

    private static final ThreadLocal<DriverFactory> DRIVER_FACTORY = new ThreadLocal<DriverFactory>();

    private BddContext() {
        // Utility context holder
    }

    public static void startScenario() {
        DriverFactory factory = new DriverFactory();
        factory.initDriver();
        DRIVER_FACTORY.set(factory);
    }

    public static Page getPage() {
        DriverFactory factory = DRIVER_FACTORY.get();
        if (factory == null) {
            throw new IllegalStateException("DriverFactory is not initialized for current scenario.");
        }
        return factory.getPage();
    }

    public static void stopScenario() {
        DriverFactory factory = DRIVER_FACTORY.get();
        if (factory != null) {
            factory.closeDriver();
            DRIVER_FACTORY.remove();
        }
    }
}

