package com.vk.android.tests;

import com.vk.android.utils.DriverFactory;
import com.vk.android.utils.LogcatHelper;
import com.vk.android.utils.ScreenshotHelper;
import io.appium.java_client.android.AndroidDriver;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.extension.TestWatcher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class BaseTest {

    private static final Logger LOG = LoggerFactory.getLogger(BaseTest.class);

    protected AndroidDriver driver;

    @RegisterExtension
    final TestWatcher watcher = new TestWatcher() {
        @Override
        public void testFailed(ExtensionContext context, Throwable cause) {
            String name = context.getDisplayName();
            LOG.error("FAILED: {}", name, cause);
            ScreenshotHelper.takeAndAttach(driver, "FAILED_" + name);
            LogcatHelper.saveLogcat(driver, "FAILED_" + name);
        }

        @Override
        public void testSuccessful(ExtensionContext context) {
            LOG.info("PASSED: {}", context.getDisplayName());
        }
    };

    @BeforeEach
    void setUp() {
        driver = DriverFactory.create();
        LOG.info("Driver started");
    }

    @AfterEach
    void tearDown() {
        try {
            ScreenshotHelper.takeAndAttach(driver, "final_screen");
            LogcatHelper.saveLogcat(driver, "final");
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}
