package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AlertPage;

import java.util.ArrayList;

public class AlertTest extends TestBase {

    @Test
    public void testSimpleAlert() {

        AlertPage alertPage = new AlertPage(driver);

        alertPage.open();

        alertPage.clickSimpleAlert();

        driver.switchTo().alert().accept();

        Assert.assertTrue(true);
    }

    @Test
    public void testConfirmAlert() {

        AlertPage alertPage = new AlertPage(driver);

        alertPage.open();

        alertPage.clickConfirmAlert();

        driver.switchTo().alert().dismiss();

        Assert.assertTrue(
                alertPage.getConfirmResult().contains("Cancel")
        );
    }

    @Test
    public void testPromptAlert() {

        AlertPage alertPage = new AlertPage(driver);

        alertPage.open();

        alertPage.clickPromptAlert();

        driver.switchTo().alert().sendKeys("Sri");

        driver.switchTo().alert().accept();

        Assert.assertTrue(
                alertPage.getPromptResult().contains("Sri")
        );
    }

    @Test
    public void testNewTab() {

        driver.get("https://demoqa.com/browser-windows");

        driver.findElement(By.id("tabButton")).click();

        ArrayList<String> tabs =
                new ArrayList<>(driver.getWindowHandles());

        driver.switchTo().window(tabs.get(1));

        String text = driver.findElement(
                By.id("sampleHeading")
        ).getText();

        Assert.assertTrue(
                text.contains("This is a sample page")
        );
    }
}