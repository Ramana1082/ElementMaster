package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.WebTablePage;

public class WebTableTest extends TestBase {

    @Test
    public void testAddSearchDeleteRecord() {

        WebTablePage tablePage = new WebTablePage(driver);

        tablePage.open();

        tablePage.addRecord(
                "Sri",
                "Ramana",
                "sri@test.com",
                "22",
                "50000",
                "QA"
        );

        Assert.assertTrue(
                tablePage.isRecordPresent("Sri")
        );

        tablePage.searchRecord("Sri");

        Assert.assertTrue(
                tablePage.isRecordPresent("Sri")
        );

        tablePage.deleteRecord();

        Assert.assertTrue(
                tablePage.isRecordDeleted("Sri")
        );
    }

    @Test
    public void testSearchBoxDisplayed() {

        WebTablePage tablePage = new WebTablePage(driver);

        tablePage.open();

        Assert.assertTrue(
                driver.findElement(
                        org.openqa.selenium.By.id("searchBox")
                ).isDisplayed()
        );
    }
}