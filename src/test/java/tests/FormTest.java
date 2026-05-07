package tests;

import org.testng.annotations.Test;
import pages.FormPage;

public class FormTest extends TestBase {

    @Test
    public void testForm() {

        FormPage formPage = new FormPage(driver);

        formPage.openPracticeForm();
        formPage.fillForm("Sri", "Ramana", "test@mail.com", "9876543210");
        formPage.submit();
    }
}