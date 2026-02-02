package com.automation.mobile.tests;

import com.automation.mobile.screens.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WikipediaTests extends BaseMobileTest {

    @Test(groups = "mobile")
    public void appShouldOpenExploreAndShowSearch() {
        new OnboardingScreen(driver).dismissIfPresent();

        ExploreScreen explore = new ExploreScreen(driver);
        Assert.assertTrue(explore.isLoaded(), "Explore screen should be loaded (search container visible)");
    }

    @Test(groups = "mobile")
    public void searchShouldReturnResults() {
        new OnboardingScreen(driver).dismissIfPresent();

        ExploreScreen explore = new ExploreScreen(driver);
        explore.openSearch();

        SearchScreen search = new SearchScreen(driver);
        search.typeQuery("Appium");

        Assert.assertTrue(search.resultsCount() > 0, "Search results should be > 0");
    }

    @Test(groups = "mobile")
    public void shouldOpenArticleAndVerifyTitle() {
        new OnboardingScreen(driver).dismissIfPresent();

        ExploreScreen explore = new ExploreScreen(driver);
        explore.openSearch();

        SearchScreen search = new SearchScreen(driver);
        search.typeQuery("Selenium (software)");
        search.openResultContaining("Selenium");

        ArticleScreen article = new ArticleScreen(driver);
        Assert.assertTrue(article.getTitle().contains("Selenium"), "Article title should contain 'Selenium'");
    }
}
