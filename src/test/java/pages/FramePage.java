package pages;

import org.openqa.selenium.By;

public class FramePage extends BasePage {

    public FramePage(org.openqa.selenium.WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://demoqa.com/frames");
    }

    public String getFrameText() {
        driver.switchTo().frame("frame1");
        String text = getText(By.id("sampleHeading"));
        driver.switchTo().defaultContent();
        return text;
    }
}