package com.example.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Helper {
    private static final Logger logger = LogManager.getLogger(Helper.class);

    public static String takeScreenshot(WebDriver driver, String name) {
        try {
            Path destDir = Paths.get("reports", "screenshots");
            Files.createDirectories(destDir);
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Path out = destDir.resolve(name + ".png");
            Files.copy(src.toPath(), out);
            logger.info("Saved screenshot: " + out.toString());
            return out.toString();
        } catch (Exception e) {
            logger.error("Failed to take screenshot", e);
            return null;
        }
    }
}
