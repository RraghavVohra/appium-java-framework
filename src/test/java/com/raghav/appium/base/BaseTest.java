package com.raghav.appium.base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;

/**
 * Parent class for all tests: opens one Appium session per test class and closes it afterwards.
 * Test classes extend this class and contain only test logic.
 */
public abstract class BaseTest {

    private static final String APPIUM_SERVER_URL = "http://127.0.0.1:4723";
    private static final Duration EXPLICIT_WAIT = Duration.ofSeconds(10);

    // protected: accessible to subclasses (the tests) and classes in the same package
    protected AndroidDriver driver;
    protected WebDriverWait wait;

    @BeforeClass(alwaysRun = true)
    public void startSession() {
        UiAutomator2Options options = new UiAutomator2Options()
                .setUdid("emulator-5554")
                .setAppPackage("com.android.settings")
                .setAppActivity(".Settings")
                .setNewCommandTimeout(Duration.ofSeconds(120));

        driver = new AndroidDriver(buildServerUrl(), options);
        wait = new WebDriverWait(driver, EXPLICIT_WAIT);
    }

    @AfterClass(alwaysRun = true)
    public void endSession() {
        if (driver != null) {
            driver.quit();
        }
    }

    private static URL buildServerUrl() {
        try {
            return URI.create(APPIUM_SERVER_URL).toURL();
        } catch (MalformedURLException e) {
            // A wrong server URL is a configuration error; fail fast with a clear message
            throw new IllegalStateException("Invalid Appium server URL: " + APPIUM_SERVER_URL, e);
        }
    }
}
