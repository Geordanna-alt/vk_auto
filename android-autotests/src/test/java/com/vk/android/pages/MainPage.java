package com.vk.android.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

/**
 * Main menu screen of the ApiDemos app.
 */
public class MainPage extends BasePage {

    private static final By ACTION_BAR = AppiumBy.id("android:id/action_bar");
    private static final By TITLE = AppiumBy.androidUIAutomator(
            "new UiSelector().text(\"API Demos\")");

    public MainPage(AndroidDriver driver) {
        super(driver);
    }

    public boolean isOpened() {
        return isDisplayed(TITLE) || isDisplayed(ACTION_BAR);
    }

    public String getTitleText() {
        return textOf(TITLE);
    }

    public ViewsPage openViews() {
        clickByText("Views");
        return new ViewsPage(driver);
    }

    public AppPage openApp() {
        clickByText("App");
        return new AppPage(driver);
    }

    public AccessibilityPage openAccessibility() {
        clickByText("Accessibility");
        return new AccessibilityPage(driver);
    }

    public void openMenuItem(String name) {
        clickByText(name);
    }
}
