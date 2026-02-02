package com.automation.mobile.screens;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ExploreScreen extends BaseScreen {
    private final By searchContainer = AppiumBy.id("org.wikipedia:id/search_container");

    public ExploreScreen(AppiumDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return !driver.findElements(searchContainer).isEmpty();
    }

    public void openSearch() {
        wait.until(ExpectedConditions.elementToBeClickable(searchContainer)).click();
    }
}
