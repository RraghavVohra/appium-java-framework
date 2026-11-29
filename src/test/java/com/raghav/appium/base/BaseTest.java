package com.raghav.appium.base;

import com.raghav.appium.utils.ConfigReader;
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
 * All session settings come from config.properties (overridable with -Dkey=value).
 */
public abstract class BaseTest {

    // protected: accessible to subclasses (the tests) and classes in the same package
    protected AndroidDriver driver;
    protected WebDriverWait wait;

    @BeforeClass(alwaysRun = true)
    public void startSession() {
        UiAutomator2Options options = new UiAutomator2Options()
                .setUdid(ConfigReader.get("device.udid"))
                .setAppPackage(ConfigReader.get(appUnderTest() + ".package"))
                .setAppActivity(ConfigReader.get(appUnderTest() + ".activity"))
                .setNewCommandTimeout(Duration.ofSeconds(ConfigReader.getInt("timeout.new.command")));

        driver = new AndroidDriver(buildServerUrl(), options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getInt("timeout.explicit.wait")));
    }

    // Which app's config keys to use; subclasses override this for other apps
    protected String appUnderTest() {
        return "settings";
    }

    @AfterClass(alwaysRun = true)
    public void endSession() {
        if (driver != null) {
            driver.quit();
        }
    }

    private static URL buildServerUrl() {
        String serverUrl = ConfigReader.get("appium.server.url");
        try {
            return URI.create(serverUrl).toURL();
        } catch (MalformedURLException | IllegalArgumentException e) {
            // A wrong server URL is a configuration error; fail fast with a clear message
            throw new IllegalStateException("Invalid appium.server.url in config: " + serverUrl, e);
        }
    }
}