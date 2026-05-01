package framework.utils;

import com.microsoft.playwright.Page;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ScreenshotUtils {

    public static String captureFailureScreenshot(Page page, String methodName) {
        try {
            Path directory = Paths.get("target", "screenshots", "failures");
            Files.createDirectories(directory);
            String fileName = methodName + "_" + System.currentTimeMillis() + ".png";
            Path filePath = directory.resolve(fileName);
            page.screenshot(new Page.ScreenshotOptions().setPath(filePath).setFullPage(true));
            return filePath.toString();
        } catch (Exception e) {
            return null;
        }
    }
}
