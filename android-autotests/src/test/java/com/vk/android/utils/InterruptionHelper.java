package com.vk.android.utils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.appmanagement.ApplicationState;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public final class InterruptionHelper {

    private static final Logger LOG = LoggerFactory.getLogger(InterruptionHelper.class);

    private InterruptionHelper() {
    }

    public static void backgroundAndResume(AndroidDriver driver, String appPackage, Duration backgroundFor) {
        LOG.info("Backgrounding app {} for {}", appPackage, backgroundFor);
        driver.pressKey(new KeyEvent(AndroidKey.HOME));
        try {
            Thread.sleep(backgroundFor.toMillis());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
        driver.activateApp(appPackage);
    }

    public static void rotate(AndroidDriver driver) {
        String current = driver.getOrientation().name();
        if ("LANDSCAPE".equalsIgnoreCase(current)) {
            driver.rotate(org.openqa.selenium.ScreenOrientation.PORTRAIT);
        } else {
            driver.rotate(org.openqa.selenium.ScreenOrientation.LANDSCAPE);
        }
        LOG.info("Rotated to {}", driver.getOrientation());
    }

    public static boolean isAppInForeground(AndroidDriver driver, String appPackage) {
        return driver.queryAppState(appPackage) == ApplicationState.RUNNING_IN_FOREGROUND;
    }
}
