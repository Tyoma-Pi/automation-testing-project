package com.automation.web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddRemoveElementsPage extends BasePage {
    private final By addButton = By.cssSelector("button[onclick='addElement()']");
    private final By deleteButtons = By.cssSelector("#elements button.added-manually");

    public AddRemoveElementsPage(WebDriver driver) {
        super(driver);
    }

    public void clickAdd() {
        driver.findElement(addButton).click();
    }

    public int deleteButtonsCount() {
        return driver.findElements(deleteButtons).size();
    }

    public void deleteFirst() {
        driver.findElements(deleteButtons).get(0).click();
    }
}
