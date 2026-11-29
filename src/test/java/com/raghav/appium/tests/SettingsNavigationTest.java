package com.raghav.appium.tests;

import com.raghav.appium.base.BaseTest;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Verifies navigation from the Settings home screen to the "Network & internet" screen.
 */
public class SettingsNavigationTest extends BaseTest {

    // Locators verified in Appium Inspector (1 match each).
    // resource-id "android:id/title" is shared by every row, so text is combined with it.
    private static final By NETWORK_AND_INTERNET = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"android:id/title\").text(\"Network & internet\")");

    // "Airplane mode" exists only on the destination screen, so it proves navigation happened.
    private static final By AIRPLANE_MODE = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"android:id/title\").text(\"Airplane mode\")");

    @Test
    public void openNetworkAndInternetScreen() {
        WebElement networkItem = wait.until(
                ExpectedConditions.visibilityOfElementLocated(NETWORK_AND_INTERNET));
        networkItem.click();

        // Look the element up fresh on the new screen; never reuse references from the old screen
        WebElement airplaneMode = wait.until(
                ExpectedConditions.visibilityOfElementLocated(AIRPLANE_MODE));

        Assert.assertTrue(airplaneMode.isDisplayed(),
                "'Airplane mode' is not visible, so the Network & internet screen did not open.");
    }
}