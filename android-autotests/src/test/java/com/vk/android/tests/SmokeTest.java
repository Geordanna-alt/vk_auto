package com.vk.android.tests;

import com.vk.android.pages.MainPage;
import com.vk.android.utils.DriverFactory;
import com.vk.android.utils.ScreenshotHelper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SmokeTest extends BaseTest {

    @Test
    @DisplayName("App launches and main menu is visible")
    void appLaunchesAndMenuIsVisible() {
        ScreenshotHelper.takeAndAttach(driver, "app_launch");

        MainPage main = new MainPage(driver);
        assertTrue(main.isOpened(), "Main menu should be visible");
        assertEquals("API Demos", main.getTitleText());
        assertEquals(DriverFactory.APP_PACKAGE, driver.getCurrentPackage());

        ScreenshotHelper.takeAndAttach(driver, "main_menu");
    }
}
