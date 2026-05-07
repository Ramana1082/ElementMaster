package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.WebTablePage;

public class WebTableTest extends TestBase {

    @Test
    public void testWebTable() {

        WebTablePage table = new WebTablePage(driver);

        table.open();
        table.addRecord("Sri", "Ramana", "test@mail.com", "25", "50000", "QA");

        Assert.assertTrue(table.isRecordPresent("Sri"));
    }
}