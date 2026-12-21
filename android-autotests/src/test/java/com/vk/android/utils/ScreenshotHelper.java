package com.vk.android.utils;

import io.appium.java_client.android.AndroidDriver;
import io.qameta.allure.Allure;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Captures screenshots and attaches them to logs/Allure.
 */
public final class ScreenshotHelper {

    private static final Logger LOG = LoggerFactory.getLogger(ScreenshotHelper.class);
    private static final DateTimeFormatter TS = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS");

    private ScreenshotHelper() {
    }

    public static Path takeScreenshot(AndroidDriver driver, String name) {
        if (driver == null) {
            LOG.warn("Cannot take screenshot '{}': driver is null", name);
            return null;
        }
        try {
            File src = driver.getScreenshotAs(OutputType.FILE);
            String safeName = sanitize(name) + "_" + LocalDateTime.now().format(TS) + ".png";
            Path dir = Paths.get("target", "screenshots");
            Files.createDirectories(dir);
            Path dest = dir.resolve(safeName);
            FileUtils.copyFile(src, dest.toFile());
            LOG.info("Screenshot saved: {}", dest.toAbsolutePath());
            return dest;
        } catch (Exception e) {
            // Never fail the test because of screenshot issues
            LOG.error("Failed to capture screenshot '{}': {}", name, e.toString());
            return null;
        }
    }

    public static void attachToAllure(AndroidDriver driver, String name) {
        if (driver == null) {
            return;
        }
        try {
            byte[] bytes = driver.getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment(name, "image/png", new ByteArrayInputStream(bytes), "png");
        } catch (Exception e) {
            LOG.warn("Failed to attach screenshot to Allure: {}", e.toString());
        }
    }

    public static Path takeAndAttach(AndroidDriver driver, String name) {
        Path path = takeScreenshot(driver, name);
        attachToAllure(driver, name);
        return path;
    }

    private static String sanitize(String name) {
        if (name == null || name.isBlank()) {
            return "screenshot";
        }
        return name.replaceAll("[^a-zA-Z0-9._-]", "_");
    }
}
