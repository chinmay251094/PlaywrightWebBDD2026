package framework.utils;

import com.microsoft.playwright.Page;
import framework.exceptions.FrameworkException;

public final class SafeNavigation {

    private SafeNavigation() {
    }

    public static void navigateWithRetry(Page page, String url, int maxAttempts, long delayBetweenMs) {
        Throwable last = null;
        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            try {
                page.navigate(url);
                return;
            } catch (Throwable t) {
                last = t;
                if (attempt < maxAttempts) {
                    try {
                        Thread.sleep(delayBetweenMs);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        throw new FrameworkException("Navigation retry sleep interrupted", ie);
                    }
                }
            }
        }
        throw new FrameworkException("Navigation failed after " + maxAttempts + " attempts: " + url, last);
    }
}
