package com.vk.android.utils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URI;
import java.nio.file.Path;

public final class DriverFactory {

    public static final String APP_PACKAGE = "io.appium.android.apis";
    public static final String APP_ACTIVITY = "io.appium.android.apis.ApiDemos";
    private static final String APPIUM_URL = "http://127.0.0.1:4723";

    private DriverFactory() {
    }

    public static AndroidDriver create() {
        String appPath = Path.of(System.getProperty("user.dir"),
                "src", "test", "resources", "ApiDemos-debug.apk").toString();

        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName(System.getProperty("deviceName", "Android Emulator"))
                .setApp(appPath)
                .setAppPackage(APP_PACKAGE)
                .setAppActivity(APP_ACTIVITY)
                .setAutoGrantPermissions(true);

        try {
            return new AndroidDriver(URI.create(APPIUM_URL).toURL(), options);
        } catch (MalformedURLException e) {
            throw new RuntimeException("Bad Appium URL: " + APPIUM_URL, e);
        }
    }
}
