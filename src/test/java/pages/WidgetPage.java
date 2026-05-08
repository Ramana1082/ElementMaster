package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;

public class WidgetPage {

    WebDriver driver;

    public WidgetPage(WebDriver driver) {
        this.driver = driver;
    }

    // DATE PICKER

    public void openDatePicker() {

        driver.get("https://demoqa.com/date-picker");
    }

    public void selectDate(String date) {

        WebElement dateBox =
                driver.findElement(
                        By.id("datePickerMonthYearInput")
                );

        dateBox.sendKeys(Keys.CONTROL + "a");

        dateBox.sendKeys(date);

        dateBox.sendKeys(Keys.ENTER);
    }

    public String getDateValue() {

        return driver.findElement(
                By.id("datePickerMonthYearInput")
        ).getAttribute("value");
    }

    // SLIDER

    public void openSlider() {

        driver.get("https://demoqa.com/slider");
    }

    public void moveSlider() {

        WebElement slider =
                driver.findElement(
                        By.xpath("//input[@type='range']")
                );

        Actions actions = new Actions(driver);

        actions.dragAndDropBy(slider, 50, 0).perform();
    }

    public String getSliderValue() {

        return driver.findElement(
                By.id("sliderValue")
        ).getAttribute("value");
    }

    // ACCORDION

    public void openAccordion() {

        driver.get("https://demoqa.com/accordian");
    }

    public void clickAccordion() {

        WebElement accordion =
                driver.findElement(
                        By.id("section1Heading")
                );

        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].click();",
                        accordion
                );
    }

    public boolean isAccordionVisible() {

        return driver.findElement(
                By.id("section1Content")
        ).isDisplayed();
    }
}