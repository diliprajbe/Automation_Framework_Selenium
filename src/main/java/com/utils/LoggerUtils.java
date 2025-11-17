package com.utils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.MediaEntityBuilder;

public class LoggerUtils {

    private static final String SCREENSHOT_DIR = System.getProperty("user.dir") + "/target/ExtentReports/screenshots/";

    // Ensure screenshot folder exists
    static {
        File dir = new File(SCREENSHOT_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    // Simple text log
    public static void Log(String message) {
        System.out.println("[INFO] " + message);
        ExtentReportListener.getExtentTest().info(message);
    }

 // Log with screenshot as clickable link
    public static void Log(String message, WebDriver driver) {
        try {
            String screenshotPath = captureScreenshot(message, driver);
            System.out.println("[INFO] " + message);

            // Log message with clickable screenshot link in report
            String clickableLink = "<a href='" + screenshotPath + "' target='_blank'>View Screenshot</a>";
            ExtentReportListener.getExtentTest().info(message + " - " + clickableLink);

        } catch (Exception e) {
            System.err.println("[ERROR] Failed to log with screenshot: " + message);
            ExtentReportListener.getExtentTest().fail("❌ Failed to log: " + message);
        }
    }


    // Take screenshot and return relative path for ExtentReports
    private static String captureScreenshot(String message, WebDriver driver) throws IOException {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String safeMessage = message.replaceAll("[^a-zA-Z0-9_-]", "_");
        String screenshotPath = SCREENSHOT_DIR + safeMessage + "_" + timestamp + ".png";

        // Capture screenshot
        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File destFile = new File(screenshotPath);
        FileUtils.copyFile(srcFile, destFile);

        // Return relative path for report
        return "screenshots/" + destFile.getName();
    }

    // Pass log
    public static void pass(String message) {
        System.out.println("[PASS] " + message);
        ExtentReportListener.getExtentTest().pass("✅ " + message);
    }

    // Fail log
    public static void fail(String message) {
        System.err.println("[FAIL] " + message);
        ExtentReportListener.getExtentTest().fail("❌ " + message);
    }

    // Warning log
    public static void warn(String message) {
        System.out.println("[WARN] " + message);
        ExtentReportListener.getExtentTest().warning("⚠️ " + message);
    }
}
