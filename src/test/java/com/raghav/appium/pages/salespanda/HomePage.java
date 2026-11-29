
package com.raghav.appium.pages.salespanda;

import com.raghav.appium.pages.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page object for the first screen after a successful login.
 */
public class HomePage extends BasePage {

    // Not the "Hello, <name>" greeting: that text changes with the account.
    // "contains" match because the content-desc may wrap across lines.
    private static final By WELCOME_MESSAGE = AppiumBy.androidUIAutomator(
            "new UiSelector().descriptionContains(\"Welcome to SalesPanda\")");

    public HomePage(AndroidDriver driver, WebDriverWait wait) {
        super(driver, wait);
        waitForVisible(WELCOME_MESSAGE);
    }

    public boolean isWelcomeMessageVisible() {
        return isVisible(WELCOME_MESSAGE);
    }
}