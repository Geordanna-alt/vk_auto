package com.vk.android.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

/**
 * Views -> Controls screen with editable text fields.
 */
public class ControlsPage extends BasePage {

    private static final By EDIT_TEXT = AppiumBy.className("android.widget.EditText");

    public ControlsPage(AndroidDriver driver) {
        super(driver);
    }

    public boolean isOpened() {
        return isTextVisible("Controls") || !driver.findElements(EDIT_TEXT).isEmpty();
    }

    public void enterText(String value) {
        type(EDIT_TEXT, value);
    }

    public String getEnteredText() {
        return driver.findElement(EDIT_TEXT).getText();
    }

    public int editTextCount() {
        return driver.findElements(EDIT_TEXT).size();
    }

    public ViewsPage back() {
        driver.navigate().back();
        return new ViewsPage(driver);
    }
}
