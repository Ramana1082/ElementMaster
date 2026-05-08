package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FramePage {

    WebDriver driver;

    public FramePage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get("https://demoqa.com/frames");
    }

    public String getFrameText() {

        driver.switchTo().frame("frame1");

        String text = driver.findElement(
                By.id("sampleHeading")
        ).getText();

        driver.switchTo().defaultContent();

        return text;
    }

    public void openNestedFrames() {
        driver.get("https://demoqa.com/nestedframes");
    }

    public String getNestedFrameText() {

        driver.switchTo().frame(
                driver.findElement(By.id("frame1"))
        );

        String parentText = driver.findElement(
                By.tagName("body")
        ).getText();

        driver.switchTo().frame(0);

        String childText = driver.findElement(
                By.tagName("p")
        ).getText();

        driver.switchTo().defaultContent();

        return parentText + " " + childText;
    }

    public boolean isMainPageAccessible() {

        return driver.findElement(
                By.xpath("//h1[text()='Nested Frames']")
        ).isDisplayed();
    }
}