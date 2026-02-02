package com.automation.web.tests;

import com.automation.config.TestConfig;
import com.automation.web.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InternetSiteTests extends BaseWebTest {

    private final String baseUrl = TestConfig.get("web.baseUrl");

    @Test(groups = "web")
    public void openCheckboxesPage_shouldHaveTwoCheckboxes() {
        HomePage home = new HomePage(driver).open(baseUrl);
        home.openSection("Checkboxes");

        CheckboxesPage page = new CheckboxesPage(driver);
        Assert.assertEquals(page.h1(), "Checkboxes");
        Assert.assertEquals(page.countCheckboxes(), 2);
    }

    @Test(groups = "web")
    public void dropdown_shouldSelectOption2() {
        HomePage home = new HomePage(driver).open(baseUrl);
        home.openSection("Dropdown");

        DropdownPage page = new DropdownPage(driver);
        Assert.assertEquals(page.h1(), "Dropdown List");

        page.selectByVisibleText("Option 2");
        Assert.assertEquals(page.getSelectedText(), "Option 2");
    }

    @Test(groups = "web")
    public void addRemove_shouldAddAndDeleteElements() {
        HomePage home = new HomePage(driver).open(baseUrl);
        home.openSection("Add/Remove Elements");

        AddRemoveElementsPage page = new AddRemoveElementsPage(driver);
        Assert.assertEquals(page.h1(), "Add/Remove Elements");

        page.clickAdd();
        page.clickAdd();
        Assert.assertEquals(page.deleteButtonsCount(), 2);

        page.deleteFirst();
        Assert.assertEquals(page.deleteButtonsCount(), 1);
    }

    @Test(groups = "web")
    public void hovers_shouldShowCaptionOnHover() {
        HomePage home = new HomePage(driver).open(baseUrl);
        home.openSection("Hovers");

        HoversPage page = new HoversPage(driver);
        Assert.assertEquals(page.h1(), "Hovers");

        page.hoverFirstFigure();
        Assert.assertTrue(page.firstCaptionDisplayed());
        Assert.assertTrue(page.firstCaptionText().contains("name: user1"));
    }
}
