package com.automation.web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class CheckboxesPage extends BasePage {
    private final By checkboxes = By.cssSelector("#checkboxes input[type='checkbox']");

    public CheckboxesPage(WebDriver driver) {
        super(driver);
    }

    public int countCheckboxes() {
        List<?> els = driver.findElements(checkboxes);
        return els.size();
    }
}
