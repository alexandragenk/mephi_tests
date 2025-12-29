package org.wikitest.android;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;

public class WikipediaAppPage {
    private static final By SEARCH_CONTAINER = By.id("org.wikipedia:id/search_container");
    private static final By SEARCH_FIELD = By.id("org.wikipedia:id/search_src_text");
    private static final By FIRST_RESULT_TITLE = By.id("org.wikipedia:id/page_list_item_title");
    private static final By SKIP_BUTTON = By.id("org.wikipedia:id/fragment_onboarding_skip_button");
    private static final By CLOSE_POPUP_BUTTON = By.id("org.wikipedia:id/closeButton");
    private static final By ARTICLE_TITLE = By.xpath("//android.webkit.WebView//*[1]");
    private static final String YEAR_IN_REVIEW_ACTIVITY = ".yearinreview.YearInReviewOnboardingActivity";
    private final AndroidDriver driver;

    public WikipediaAppPage(AndroidDriver driver) {
        this.driver = driver;
    }

    public void skipOnboardingIfPresent() {
        try {
            driver.findElement(SKIP_BUTTON).click();
        } catch (NoSuchElementException ignored) {
        }
    }

    public void closePopupIfPresent() {
        try {
            driver.findElement(CLOSE_POPUP_BUTTON).click();
        } catch (NoSuchElementException ignored) {
        }
    }

    public void closeYearInReviewIfNeed() {
        if (YEAR_IN_REVIEW_ACTIVITY.equals(driver.currentActivity())) {
            navigateBack();
        }
    }

    public boolean searchContainerIsDisplayed() {
        try {
            return driver.findElement(SEARCH_CONTAINER).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public void searchAndOpenArticle(String query) {
        skipOnboardingIfPresent();
        driver.findElement(SEARCH_CONTAINER).click();
        closeYearInReviewIfNeed();
        driver.findElement(SEARCH_FIELD).sendKeys(query);
        driver.findElement(FIRST_RESULT_TITLE).click();
        closePopupIfPresent();
    }

    public String getArticleTitle() {
        return driver.findElement(ARTICLE_TITLE).getText();
    }

    public void navigateBack() {
        driver.pressKey(new KeyEvent(AndroidKey.BACK));
    }
}