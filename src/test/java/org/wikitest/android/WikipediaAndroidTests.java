package org.wikitest.android;

import io.appium.java_client.android.AndroidDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class WikipediaAndroidTests {
    private WikipediaAppPage appPage;
    private AndroidDriver driver;

    @BeforeClass
    public void setup() throws Exception {
        driver = AndroidDriverFactory.createAndroidDriver();
        appPage = new WikipediaAppPage(driver);
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void mainScreenSearchIsDisplayed() {
        appPage.skipOnboardingIfPresent();
        Assert.assertTrue(appPage.searchContainerIsDisplayed(), "Search field is not displayed");
    }

    @Test
    public void searchAndOpenArticle() {
        String query = "Android";
        appPage.searchAndOpenArticle(query);
        String title = appPage.getArticleTitle();
        appPage.navigateBack();
        appPage.navigateBack();
        appPage.navigateBack();
        Assert.assertEquals(title, query);
    }

    @Test
    public void searchAndNavigateBack() {
        String query = "Selenium";
        appPage.searchAndOpenArticle(query);
        String title = appPage.getArticleTitle();
        Assert.assertEquals(title, query);
        appPage.navigateBack();
        appPage.navigateBack();
        appPage.navigateBack();
        Assert.assertTrue(appPage.searchContainerIsDisplayed(), "Search field is not displayed");
    }
}