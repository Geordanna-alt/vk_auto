package com.vk.android.utils;

import io.appium.java_client.android.AndroidDriver;
import io.qameta.allure.Allure;
import org.openqa.selenium.logging.LogEntry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Collects device logcat logs and saves/attaches them.
 */
public final class LogcatHelper {

    private static final Logger LOG = LoggerFactory.getLogger(LogcatHelper.class);
    private static final DateTimeFormatter TS = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS");

    private LogcatHelper() {
    }

    public static Path saveLogcat(AndroidDriver driver, String name) {
        if (driver == null) {
            LOG.warn("Cannot collect logcat '{}': driver is null", name);
            return null;
        }
        try {
            List<LogEntry> entries = driver.manage().logs().get("logcat").getAll();
            String content = entries.stream()
                    .map(LogEntry::toString)
                    .collect(Collectors.joining(System.lineSeparator()));

            String safeName = sanitize(name) + "_" + LocalDateTime.now().format(TS) + ".log";
            Path dir = Paths.get("target", "logs", "logcat");
            Files.createDirectories(dir);
            Path dest = dir.resolve(safeName);
            Files.writeString(dest, content, StandardCharsets.UTF_8);
            LOG.info("Logcat saved: {} ({} lines)", dest.toAbsolutePath(), entries.size());

            // Attach to Allure as well
            Allure.addAttachment(name + " logcat", "text/plain",
                    new ByteArrayInputStream(content.getBytes(StandardCharsets.UTF_8)), "log");

            return dest;
        } catch (Exception e) {
            // Don't fail tests because of log collection
            LOG.warn("Failed to collect logcat '{}': {}", name, e.toString());
            return null;
        }
    }

    private static String sanitize(String name) {
        if (name == null || name.isBlank()) {
            return "logcat";
        }
        return name.replaceAll("[^a-zA-Z0-9._-]", "_");
    }
}
