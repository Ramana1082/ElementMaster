package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class WidgetPage extends BasePage {

    public WidgetPage(org.openqa.selenium.WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://demoqa.com/widgets");
    }

    // DATE PICKER
    public void selectDate() {

        click(By.xpath("//span[text()='Date Picker']"));
        click(By.id("datePickerMonthYearInput"));

        click(By.xpath("//div[contains(@class,'react-datepicker__day--015') " +
                "and not(contains(@class,'outside-month'))]"));
    }

    // SLIDER
    public void moveSlider() {

        click(By.xpath("//span[text()='Slider']"));

        WebElement slider = driver.findElement(By.cssSelector("input[type='range']"));

        Actions actions = new Actions(driver);
        actions.clickAndHold(slider)
                .moveByOffset(60, 0)
                .release()
                .perform();
    }

    // ACCORDION
    public void openAccordion() {
        click(By.id("section1Heading"));
    }
}