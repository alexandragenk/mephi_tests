package org.wikitest.web;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class WikipediaPage {
    private static final String BASE_URL = "https://ru.wikipedia.org/wiki/Заглавная_страница";
    private static final By SEARCH_INPUT = By.id("searchInput");
    private static final By ARTICLE_HEADING = By.id("firstHeading");
    private static final By FEATURED_PAGES_LINK = By.id("n-featured");
    private static final By BODY_CONTENT = By.id("bodyContent");
    private static final By ENG_LINK = By.xpath("//*[@class='interlanguage-link interwiki-en mw-list-item']/a");
    private final WebDriver driver;

    public WikipediaPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateMainPage() {
        driver.get(BASE_URL);
    }

    public boolean isMainPageContentDisplayed() {
        try {
            return driver.findElement(BODY_CONTENT).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public void searchFor(String query) {
        WebElement searchInput = driver.findElement(SEARCH_INPUT);
        searchInput.clear();
        searchInput.sendKeys(query);
        searchInput.submit();
    }

    public String getFirstHeadingText() {
        return driver.findElement(ARTICLE_HEADING).getText().trim();
    }

    public String clickFeaturedPagesLink() {
        driver.findElement(FEATURED_PAGES_LINK).click();
        return driver.findElement(ARTICLE_HEADING).getText();
    }

    public String clickEngVersionLink() {
        driver.findElement(ENG_LINK).click();
        return driver.findElement(ARTICLE_HEADING).getText();
    }

    public boolean isSearchInputDisplayedAndEnabled() {
        WebElement searchInput = driver.findElement(SEARCH_INPUT);
        return searchInput.isDisplayed() && searchInput.isEnabled();
    }
}