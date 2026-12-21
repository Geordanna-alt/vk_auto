package com.vk.android.pages;

import io.appium.java_client.android.AndroidDriver;

/**
 * Accessibility submenu of ApiDemos.
 */
public class AccessibilityPage extends BasePage {

    public AccessibilityPage(AndroidDriver driver) {
        super(driver);
    }

    public boolean isOpened() {
        return isTextVisible("Accessibility Node Provider") || isTextVisible("Custom View");
    }

    public MainPage backToMain() {
        driver.navigate().back();
        return new MainPage(driver);
    }
}
