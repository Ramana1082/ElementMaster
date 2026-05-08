package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;

public class FormPage {

    WebDriver driver;

    public FormPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get("https://demoqa.com/automation-practice-form");
    }

    public void fillForm(
            String first,
            String last,
            String email,
            String mobile
    ) {

        driver.findElement(By.id("firstName")).sendKeys(first);

        driver.findElement(By.id("lastName")).sendKeys(last);

        driver.findElement(By.id("userEmail")).sendKeys(email);

        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].click();",
                        driver.findElement(By.xpath("//label[text()='Male']"))
                );

        driver.findElement(By.id("userNumber")).sendKeys(mobile);

        ((JavascriptExecutor) driver)
                .executeScript(
                        "window.scrollBy(0,500)"
                );

        WebElement submit =
                driver.findElement(By.id("submit"));

        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].click();",
                        submit
                );
    }

    public boolean isSubmissionSuccess() {

        return driver.findElement(
                By.id("example-modal-sizes-title-lg")
        ).isDisplayed();
    }

    public void selectMaleRadio() {

        WebElement male =
                driver.findElement(
                        By.xpath("//label[text()='Male']")
                );

        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].click();",
                        male
                );
    }

    public boolean isMaleSelected() {

        return driver.findElement(
                By.id("gender-radio-1")
        ).isSelected();
    }

    public void selectHobby() {

        WebElement hobby =
                driver.findElement(
                        By.xpath("//label[text()='Sports']")
                );

        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].click();",
                        hobby
                );
    }

    public boolean isHobbySelected() {

        return driver.findElement(
                By.id("hobbies-checkbox-1")
        ).isSelected();
    }

    public void submitEmptyForm() {

        WebElement submit =
                driver.findElement(By.id("submit"));

        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].click();",
                        submit
                );
    }

    public boolean isValidationVisible() {

        WebElement firstName =
                driver.findElement(By.id("firstName"));

        String cls =
                firstName.getAttribute("class");

        return cls.contains("field-error");
    }
}