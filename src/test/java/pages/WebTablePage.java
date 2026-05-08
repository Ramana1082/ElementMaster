package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WebTablePage {

    WebDriver driver;

    public WebTablePage(WebDriver driver) {
        this.driver = driver;
    }

    By addBtn = By.id("addNewRecordButton");
    By firstName = By.id("firstName");
    By lastName = By.id("lastName");
    By email = By.id("userEmail");
    By age = By.id("age");
    By salary = By.id("salary");
    By department = By.id("department");
    By submitBtn = By.id("submit");

    By searchBox = By.id("searchBox");

    public void open() {
        driver.get("https://demoqa.com/webtables");
    }

    public void addRecord(String fn, String ln, String mail,
                          String ag, String sal, String dept) {

        driver.findElement(addBtn).click();

        driver.findElement(firstName).sendKeys(fn);
        driver.findElement(lastName).sendKeys(ln);
        driver.findElement(email).sendKeys(mail);
        driver.findElement(age).sendKeys(ag);
        driver.findElement(salary).sendKeys(sal);
        driver.findElement(department).sendKeys(dept);

        driver.findElement(submitBtn).click();
    }

    public boolean isRecordPresent(String name) {
        return driver.getPageSource().contains(name);
    }

    public void searchRecord(String name) {
        driver.findElement(searchBox).sendKeys(name);
    }

    public void deleteRecord() {
        driver.findElement(By.id("delete-record-4")).click();
    }

    public boolean isRecordDeleted(String name) {
        return !driver.getPageSource().contains(name);
    }
}