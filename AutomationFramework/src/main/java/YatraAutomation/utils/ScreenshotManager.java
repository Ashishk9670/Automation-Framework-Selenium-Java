package YatraAutomation.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotManager {
    private static final Logger logger = LogManager.getLogger(ScreenshotManager.class);

    public static String captureScreenshot(WebDriver driver, String testName) {
        try {
            if (driver == null) {
                logger.warn("WebDriver is null, cannot capture screenshot");
                return null;
            }
            
            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
            String screenshotPath = ConfigManager.getProperty("screenshotPath", "test-output/screenshots/");
            
            // Create directory if it doesn't exist
            Path path = Paths.get(screenshotPath);
            if (!Files.exists(path)) {
                Files.createDirectories(path);
            }
            
            String fileName = testName + "_" + timestamp + ".png";
            String fullPath = screenshotPath + fileName;
            
            TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
            File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
            File destinationFile = new File(fullPath);
            
            // Copy file to destination
            Files.copy(sourceFile.toPath(), destinationFile.toPath());
            
            logger.info("Screenshot captured: " + fullPath);
            return fullPath;
        } catch (Exception e) {
            logger.error("Error capturing screenshot: " + e.getMessage());
            return null;
        }
    }

    public static String captureScreenshotOnFailure(WebDriver driver, String testName) {
        boolean captureOnFailure = ConfigManager.getBooleanProperty("screenshotOnFailure", true);
        if (captureOnFailure) {
            return captureScreenshot(driver, testName + "_FAILURE");
        }
        return null;
    }
}
