package tests;

import org.testng.annotations.Test;
import pages.AlertPage;
import pages.FormPage;
import pages.WidgetPage;
import pages.FramePage;
import pages.WebTablePage;

public class LaunchTest extends TestBase {

    @Test
    public void runAllModules() {

        // ALERTS
        AlertPage alertPage = new AlertPage(driver);
        alertPage.open();
        alertPage.clickSimpleAlert();
        driver.switchTo().alert().accept();

        alertPage.clickConfirmAlert();
        driver.switchTo().alert().dismiss();

        alertPage.clickPromptAlert();
        driver.switchTo().alert().sendKeys("Hello");
        driver.switchTo().alert().accept();
        // FORM
        FormPage formPage = new FormPage(driver);

        formPage.open();

        formPage.fillForm(
                "Sri",
                "Ramana",
                "test@mail.com",
                "9876543210"
        );

        // WIDGET
        WidgetPage widgetPage = new WidgetPage(driver);

        widgetPage.openDatePicker();
        widgetPage.selectDate("05/08/2026");

        widgetPage.openSlider();
        widgetPage.moveSlider();

        widgetPage.openAccordion();
        widgetPage.clickAccordion();
        // FRAME
        FramePage framePage = new FramePage(driver);
        framePage.open();
        framePage.getFrameText();

        // WEBTABLE
        WebTablePage tablePage = new WebTablePage(driver);
        tablePage.open();

        tablePage.addRecord(
                "Sri",
                "Ramana",
                "test@mail.com",
                "25",
                "50000",
                "QA"
        );
    }
}