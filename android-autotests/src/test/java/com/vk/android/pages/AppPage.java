package com.vk.android.pages;

import io.appium.java_client.android.AndroidDriver;

/**
 * App submenu of ApiDemos.
 */
public class AppPage extends BasePage {

    public AppPage(AndroidDriver driver) {
        super(driver);
    }

    public boolean isAppMenuVisible() {
        return isTextVisible("Action Bar") || isTextVisible("Activity");
    }

    public void openMenuItem(String name) {
        clickByText(name);
    }

    public MainPage backToMain() {
        driver.navigate().back();
        return new MainPage(driver);
    }
}
