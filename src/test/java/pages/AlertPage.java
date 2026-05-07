package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AlertPage extends BasePage {

    public AlertPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://demoqa.com/alerts");
    }

    public void simpleAlert() {
        click(By.id("alertButton"));
        driver.switchTo().alert().accept();
    }

    public void timerAlert() {
        click(By.id("timerAlertButton"));
        wait.until(d -> driver.switchTo().alert()).accept();
    }

    public void confirmAlertAccept() {
        click(By.id("confirmButton"));
        driver.switchTo().alert().accept();
    }

    public void confirmAlertDismiss() {
        click(By.id("confirmButton"));
        driver.switchTo().alert().dismiss();
    }

    public void promptAlert(String text) {
        click(By.id("promtButton"));
        driver.switchTo().alert().sendKeys(text);
        driver.switchTo().alert().accept();
    }
}