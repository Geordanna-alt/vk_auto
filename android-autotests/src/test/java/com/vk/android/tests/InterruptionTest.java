package com.vk.android.tests;

import com.vk.android.pages.ControlsPage;
import com.vk.android.pages.MainPage;
import com.vk.android.pages.ViewsPage;
import com.vk.android.utils.DriverFactory;
import com.vk.android.utils.InterruptionHelper;
import com.vk.android.utils.ScreenshotHelper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class InterruptionTest extends BaseTest {

    @Test
    @DisplayName("App recovers after being sent to background")
    void survivesBackgroundAndResume() {
        MainPage main = new MainPage(driver);
        ViewsPage views = main.openViews();
        ControlsPage controls = views.openControls();

        controls.enterText("Before interruption");
        assertEquals("Before interruption", controls.getEnteredText());

        InterruptionHelper.backgroundAndResume(driver, DriverFactory.APP_PACKAGE, Duration.ofSeconds(3));

        assertTrue(InterruptionHelper.isAppInForeground(driver, DriverFactory.APP_PACKAGE),
                "App should return to foreground");
        assertEquals("Before interruption", controls.getEnteredText(),
                "Text should survive background interruption");
        ScreenshotHelper.takeAndAttach(driver, "after_background_resume");
    }

    @Test
    @DisplayName("App handles rotation without crashing")
    void survivesRotation() {
        MainPage main = new MainPage(driver);
        assertTrue(main.isOpened());

        InterruptionHelper.rotate(driver);
        ScreenshotHelper.takeAndAttach(driver, "after_rotation");
        assertEquals(DriverFactory.APP_PACKAGE, driver.getCurrentPackage());

        InterruptionHelper.rotate(driver);
        assertEquals(DriverFactory.APP_PACKAGE, driver.getCurrentPackage());
    }
}
