package com.raghav.appium.tests;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.URI;
import java.net.URL;
import java.time.Duration;

/**
 * Verifies navigation from the Settings home screen to the "Network & internet" screen.
 */
public class SettingsNavigationTest {

    private static final String APPIUM_SERVER_URL = "http://127.0.0.1:4723";
    private static final Duration EXPLICIT_WAIT = Duration.ofSeconds(10);

    // Locators verified in Appium Inspector (1 match each).
    // resource-id "android:id/title" is shared by every row, so text is combined with it.
    private static final By NETWORK_AND_INTERNET = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"android:id/title\").text(\"Network & internet\")");

    // "Airplane mode" exists only on the destination screen, so it proves navigation happened.
    private static final By AIRPLANE_MODE = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"android:id/title\").text(\"Airplane mode\")");

    private AndroidDriver driver;
    private WebDriverWait wait;

    @BeforeClass
    public void startSession() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
                .setUdid("emulator-5554")
                .setAppPackage("com.android.settings")
                .setAppActivity(".Settings")
                .setNewCommandTimeout(Duration.ofSeconds(120));

        URL serverUrl = URI.create(APPIUM_SERVER_URL).toURL();
        driver = new AndroidDriver(serverUrl, options);

        // One explicit wait object reused by all steps in this class
        wait = new WebDriverWait(driver, EXPLICIT_WAIT);
    }

    @Test
    public void openNetworkAndInternetScreen() {
        // Wait until the menu item is visible, then tap it
        WebElement networkItem = wait.until(
                ExpectedConditions.visibilityOfElementLocated(NETWORK_AND_INTERNET));
        networkItem.click();

        // Look the element up fresh on the new screen; never reuse references from the old screen
        WebElement airplaneMode = wait.until(
                ExpectedConditions.visibilityOfElementLocated(AIRPLANE_MODE));

        Assert.assertTrue(airplaneMode.isDisplayed(),
                "'Airplane mode' is not visible, so the Network & internet screen did not open.");
    }

    @AfterClass(alwaysRun = true)
    public void endSession() {
        if (driver != null) {
            driver.quit();
        }
    }
}
