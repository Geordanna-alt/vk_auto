package com.vk.android.tests;

import com.vk.android.pages.ControlsPage;
import com.vk.android.pages.MainPage;
import com.vk.android.pages.ViewsPage;
import com.vk.android.utils.ScreenshotHelper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ControlsTest extends BaseTest {

    @ParameterizedTest(name = "Enter text: {0}")
    @ValueSource(strings = {"Hello Appium", "Тест 123"})
    @DisplayName("Text can be entered into EditText")
    void textInputWorks(String value) {
        MainPage main = new MainPage(driver);
        ViewsPage views = main.openViews();
        assertTrue(views.isViewsMenuVisible(), "Views menu should be visible");

        ControlsPage controls = views.openControls();
        assertTrue(controls.isOpened(), "Controls screen should be visible");

        controls.enterText(value);
        ScreenshotHelper.takeAndAttach(driver, "controls_text");

        assertEquals(value, controls.getEnteredText(), "Entered text should match");
    }
}
