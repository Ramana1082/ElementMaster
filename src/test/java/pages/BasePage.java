package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // SAFE CLICK
    public void click(By locator) {

        WebElement el = wait.until(
                ExpectedConditions.presenceOfElementLocated(locator)
        );

        // scroll to center
        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].scrollIntoView({block:'center'});",
                        el
                );

        wait.until(ExpectedConditions.elementToBeClickable(locator));

        try {
            el.click();
        } catch (ElementClickInterceptedException e) {

            // fallback JS click
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", el);
        }
    }

    // TYPE
    public void type(By locator, String text) {

        WebElement el = wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );

        el.clear();
        el.sendKeys(text);
    }

    // GET TEXT
    public String getText(By locator) {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        ).getText();
    }

    // SCROLL
    public void scrollToElement(By locator) {

        WebElement el = driver.findElement(locator);

        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].scrollIntoView({block:'center'});",
                        el
                );
    }

    // JS CLICK
    public void jsClick(By locator) {

        WebElement el = driver.findElement(locator);

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", el);
    }
}