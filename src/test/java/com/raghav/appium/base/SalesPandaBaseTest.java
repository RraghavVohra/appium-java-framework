package com.raghav.appium.base;

import com.raghav.appium.utils.ConfigReader;
import org.testng.annotations.BeforeClass;

import java.util.Map;

/**
 * Base class for SalesPanda tests: selects the SalesPanda app and starts every test class
 * from a clean, logged-out state (fresh launch, no saved session).
 */
public abstract class SalesPandaBaseTest extends BaseTest {

    @Override
    protected String appUnderTest() {
        return "salespanda";
    }

    // Runs after BaseTest.startSession(): TestNG runs parent-class @BeforeClass methods first
    @BeforeClass(alwaysRun = true)
    public void resetAppToLoggedOutState() {
        String appId = ConfigReader.get("salespanda.package");
        driver.executeScript("mobile: terminateApp", Map.of("appId", appId));
        driver.executeScript("mobile: clearApp", Map.of("appId", appId));   // wipes app data, so the user is logged out
        driver.executeScript("mobile: activateApp", Map.of("appId", appId));
    }
}
