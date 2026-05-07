package tests;

import org.testng.annotations.Test;
import pages.AlertPage;

public class AlertTest extends TestBase {

    @Test
    public void testAlerts() {

        AlertPage alertPage = new AlertPage(driver);

        alertPage.open();

        alertPage.simpleAlert();
        alertPage.timerAlert();
        alertPage.confirmAlertAccept();
        alertPage.confirmAlertDismiss();
        alertPage.promptAlert("Hello");
    }
}