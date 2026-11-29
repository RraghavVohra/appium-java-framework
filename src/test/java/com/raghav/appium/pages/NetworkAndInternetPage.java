package com.raghav.appium.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page object for the "Network & internet" screen.
 */
public class NetworkAndInternetPage extends BasePage {

    // Exists only on this screen, so it is a reliable page-loaded marker
    private static final By AIRPLANE_MODE = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"android:id/title\").text(\"Airplane mode\")");

    public NetworkAndInternetPage(AndroidDriver driver, WebDriverWait wait) {
        super(driver, wait);
        waitForVisible(AIRPLANE_MODE);
    }

    public boolean isAirplaneModeOptionVisible() {
        return isVisible(AIRPLANE_MODE);
    }
}
