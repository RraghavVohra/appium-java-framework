package com.raghav.appium.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page object for the Settings home screen.
 */
public class SettingsHomePage extends BasePage {

    // resource-id "android:id/title" is shared by every row, so text is combined with it
    private static final By NETWORK_AND_INTERNET = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"android:id/title\").text(\"Network & internet\")");

    public SettingsHomePage(AndroidDriver driver, WebDriverWait wait) {
        super(driver, wait);
        // Single page-loaded check: fails fast if we are not on the Settings home screen
        waitForVisible(NETWORK_AND_INTERNET);
    }

    public NetworkAndInternetPage openNetworkAndInternet() {
        tap(NETWORK_AND_INTERNET);
        return new NetworkAndInternetPage(driver, wait);
    }
}
