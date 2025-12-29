package org.wikitest.web;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class WikipediaTests {
    private WebDriver driver;
    private WikipediaPage page;

    @BeforeClass
    public void setUp() {
        driver = WebDriverFactory.createDriver();
        page = new WikipediaPage(driver);
    }

    @Test
    public void testMainPageLoadAndElementsDisplay() {
        page.navigateMainPage();
        Assert.assertTrue(page.isMainPageContentDisplayed(), "Main Wikipedia page content is not displayed.");
    }

    @Test
    public void testSearchFunctionality() {
        String query = "Linux";
        page.searchFor(query);
        String heading = page.getFirstHeadingText();
        Assert.assertEquals(query, heading);
    }

    @Test
    public void testFeaturedPageNavigation() {
        page.navigateMainPage();
        Assert.assertTrue(page.isMainPageContentDisplayed(), "Main page is not displayed");
        String originalUrl = driver.getCurrentUrl();
        page.clickFeaturedPagesLink();
        Assert.assertNotEquals(driver.getCurrentUrl(), originalUrl);
    }

    @Test
    public void testEnglishVersion() {
        page.navigateMainPage();
        Assert.assertTrue(page.isMainPageContentDisplayed(), "Main page is not displayed");
        page.clickEngVersionLink();
        Assert.assertEquals(driver.getCurrentUrl(), "https://en.wikipedia.org/wiki/Main_Page");
    }

    @Test
    public void testSearchInputInteractivity() {
        page.isMainPageContentDisplayed();
        Assert.assertTrue(page.isSearchInputDisplayedAndEnabled(), "Search input element is not displayed or enabled for interaction.");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}