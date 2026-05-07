package pages;

import org.openqa.selenium.By;

public class WebTablePage extends BasePage {

    public WebTablePage(org.openqa.selenium.WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://demoqa.com/webtables");
    }

    public void addRecord(String first, String last, String email, String age, String salary, String dept) {

        click(By.id("addNewRecordButton"));

        type(By.id("firstName"), first);
        type(By.id("lastName"), last);
        type(By.id("userEmail"), email);
        type(By.id("age"), age);
        type(By.id("salary"), salary);
        type(By.id("department"), dept);

        click(By.id("submit"));
    }

    public boolean isRecordPresent(String name) {
        return driver.getPageSource().contains(name);
    }
}