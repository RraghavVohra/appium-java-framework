package com.raghav.appium.tests;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.URI;
import java.net.URL;
import java.time.Duration;

/**
 * Smoke test: verifies that a UiAutomator2 session can be created on the emulator
 * and that the Android Settings app is brought to the foreground.
 */
public class FirstSessionTest {

    private static final String APPIUM_SERVER_URL = "http://127.0.0.1:4723";
    private static final String SETTINGS_PACKAGE = "com.android.settings";

    private AndroidDriver driver;

    @BeforeClass
    public void startSession() throws Exception {
        // Capabilities: which device, which app, and which automation driver to use
        UiAutomator2Options options = new UiAutomator2Options()
                .setUdid("emulator-5554")                    // Device ID as reported by 'adb devices'
                .setAppPackage(SETTINGS_PACKAGE)             // Package of the app under test
                .setAppActivity(".Settings")                 // Launch activity of the app
                .setNewCommandTimeout(Duration.ofSeconds(120)); // End the session after 120 s of inactivity

        // URL(String) constructors are deprecated since Java 20; build the URL from a URI instead
        URL serverUrl = URI.create(APPIUM_SERVER_URL).toURL();

        // Creating the driver starts the session; the app is launched on the device here
        driver = new AndroidDriver(serverUrl, options);
    }

    @Test
    public void settingsAppShouldOpen() {
        // Ask the UiAutomator2 driver which package is currently in the foreground
        String currentPackage = (String) driver.executeScript("mobile: getCurrentPackage");
        System.out.println("Foreground package: " + currentPackage);

        Assert.assertEquals(currentPackage, SETTINGS_PACKAGE,
                "The Settings app is not in the foreground.");
    }

    @AfterClass(alwaysRun = true)
    public void endSession() {
        // Always close the session so it does not stay open on the Appium server
        if (driver != null) {
            driver.quit();
        }
    }
}