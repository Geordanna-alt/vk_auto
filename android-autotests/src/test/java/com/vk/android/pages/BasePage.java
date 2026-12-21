package com.vk.android.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

/**
 * Base class for Page Objects.
 */
public abstract class BasePage {

    protected final Logger log = LoggerFactory.getLogger(getClass());
    protected final AndroidDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void click(By locator) {
        log.debug("Click: {}", locator);
        waitClickable(locator).click();
    }

    protected String textOf(By locator) {
        String text = waitVisible(locator).getText();
        log.debug("Text of {} -> '{}'", locator, text);
        return text;
    }

    protected void type(By locator, String value) {
        WebElement el = waitVisible(locator);
        el.clear();
        el.sendKeys(value);
        log.debug("Typed into {}: '{}'", locator, value);
    }

    protected boolean isDisplayed(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Finds a menu item by its visible text using UiScrollable (scrolls until found).
     * Works for the ApiDemos ListView menus.
     */
    protected WebElement scrollToText(String visibleText) {
        log.debug("Scrolling to text: {}", visibleText);
        By locator = AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))"
                        + ".scrollIntoView(new UiSelector().text(\"" + visibleText + "\"))");
        return driver.findElement(locator);
    }

    protected void clickByText(String visibleText) {
        scrollToText(visibleText).click();
        log.info("Clicked menu item: {}", visibleText);
    }

    protected boolean isTextVisible(String visibleText) {
        try {
            By locator = AppiumBy.androidUIAutomator(
                    "new UiSelector().text(\"" + visibleText + "\")");
            return waitVisible(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String currentPackage() {
        return driver.getCurrentPackage();
    }

    public String currentActivity() {
        return driver.currentActivity();
    }

    protected void pause(Duration duration) {
        try {
            Thread.sleep(duration.toMillis());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Interrupted during pause", e);
        }
    }
}
