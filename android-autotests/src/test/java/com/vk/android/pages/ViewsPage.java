package com.vk.android.pages;

import io.appium.java_client.android.AndroidDriver;

public class ViewsPage extends BasePage {

    public ViewsPage(AndroidDriver driver) {
        super(driver);
    }

    public ControlsPage openControls() {
        clickByText("Controls");
        return new ControlsPage(driver);
    }

    public MainPage backToMain() {
        driver.navigate().back();
        log.info("Navigated back to main menu");
        return new MainPage(driver);
    }

    public boolean isViewsMenuVisible() {
        return isTextVisible("Controls") || isTextVisible("Auto Complete");
    }
}
