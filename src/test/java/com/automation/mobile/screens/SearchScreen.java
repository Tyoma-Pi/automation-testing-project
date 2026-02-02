package com.automation.mobile.screens;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SearchScreen extends BaseScreen {
    private final By searchInput = AppiumBy.id("org.wikipedia:id/search_src_text");
    private final By resultTitle = AppiumBy.id("org.wikipedia:id/page_list_item_title");

    public SearchScreen(AppiumDriver driver) {
        super(driver);
    }

    public void typeQuery(String query) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput)).sendKeys(query);
    }

    public int resultsCount() {
        wait.until(d -> d.findElements(resultTitle).size() > 0);
        return driver.findElements(resultTitle).size();
    }

    public void openResultContaining(String textPart) {
        By target = AppiumBy.androidUIAutomator(
                "new UiSelector().resourceId(\"org.wikipedia:id/page_list_item_title\").textContains(\"" + textPart + "\")"
        );
        wait.until(ExpectedConditions.elementToBeClickable(target)).click();
    }
}
