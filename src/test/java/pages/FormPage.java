package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FormPage extends BasePage {

    public FormPage(WebDriver driver) {
        super(driver);
    }

    public void openPracticeForm() {
        driver.get("https://demoqa.com/automation-practice-form");
    }

    public void fillForm(String first, String last, String email, String mobile) {

        type(By.id("firstName"), first);
        type(By.id("lastName"), last);
        type(By.id("userEmail"), email);
        type(By.id("userNumber"), mobile);
    }

    public void submit() {
        jsClick(By.id("submit"));
    }
}