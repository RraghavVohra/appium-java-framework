package com.raghav.appium.pages.salespanda;

import com.raghav.appium.pages.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page object for the "Enter your login credentials" screen.
 */
public class EmailLoginPage extends BasePage {

    private static final By TITLE = AppiumBy.accessibilityId("Enter your login credentials");

    // The text fields expose no resource-id or content-desc, so they are located by position.
    // Safe only inside this page (the constructor confirms the screen). Semantic labels requested from devs.
    private static final By EMAIL_FIELD = AppiumBy.androidUIAutomator(
            "new UiSelector().className(\"android.widget.EditText\").instance(0)");
    private static final By PASSWORD_FIELD = AppiumBy.androidUIAutomator(
            "new UiSelector().className(\"android.widget.EditText\").instance(1)");

    private static final By CONTINUE_BUTTON = AppiumBy.accessibilityId("Continue");

    public EmailLoginPage(AndroidDriver driver, WebDriverWait wait) {
        super(driver, wait);
        waitForVisible(TITLE);
    }

    public HomePage loginAs(String email, String password) {
        typeInto(EMAIL_FIELD, email);
        typeInto(PASSWORD_FIELD, password);
        tap(CONTINUE_BUTTON);
        return new HomePage(driver, wait);
    }
}