package com.raghav.appium.tests;

import com.raghav.appium.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Smoke test: verifies that a UiAutomator2 session can be created on the emulator
 * and that the Android Settings app is brought to the foreground.
 */
public class FirstSessionTest extends BaseTest {

    private static final String SETTINGS_PACKAGE = "com.android.settings";

    @Test(groups = "smoke")
    public void settingsAppShouldOpen() {
        // Ask the UiAutomator2 driver which package is currently in the foreground
        String currentPackage = (String) driver.executeScript("mobile: getCurrentPackage");

        Assert.assertEquals(currentPackage, SETTINGS_PACKAGE,
                "The Settings app is not in the foreground.");
    }
}