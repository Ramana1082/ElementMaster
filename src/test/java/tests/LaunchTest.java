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
        alertPage.simpleAlert();
        alertPage.confirmAlertAccept();
        alertPage.promptAlert("Hello");

        // FORM
        FormPage formPage = new FormPage(driver);
        formPage.openPracticeForm();
        formPage.fillForm("Sri", "Ramana", "test@mail.com", "9876543210");

        // WIDGET
        WidgetPage widgetPage = new WidgetPage(driver);
        widgetPage.open();
        widgetPage.selectDate();
        widgetPage.moveSlider();

        // FRAME
        FramePage framePage = new FramePage(driver);
        framePage.open();
        framePage.getFrameText();

        // WEBTABLE
        WebTablePage tablePage = new WebTablePage(driver);
        tablePage.open();
        tablePage.addRecord("Sri", "Ramana", "test@mail.com", "25", "50000", "QA");
    }
}