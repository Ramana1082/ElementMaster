package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AlertPage {

    WebDriver driver;

    public AlertPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get("https://demoqa.com/alerts");
    }

    public void clickSimpleAlert() {
        driver.findElement(By.id("alertButton")).click();
    }

    public void clickConfirmAlert() {
        driver.findElement(By.id("confirmButton")).click();
    }

    public void clickPromptAlert() {
        driver.findElement(By.id("promtButton")).click();
    }

    public String getConfirmResult() {
        return driver.findElement(By.id("confirmResult")).getText();
    }

    public String getPromptResult() {
        return driver.findElement(By.id("promptResult")).getText();
    }
}