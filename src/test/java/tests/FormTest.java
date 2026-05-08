package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FormPage;

public class FormTest extends TestBase {

    @Test
    public void testFormSubmission() {

        FormPage formPage =
                new FormPage(driver);

        formPage.open();

        formPage.fillForm(
                "Sri",
                "Ramana",
                "sri@gmail.com",
                "9876543210"
        );

        Assert.assertTrue(
                formPage.isSubmissionSuccess()
        );
    }

    @Test
    public void testRadioButton() {

        FormPage formPage =
                new FormPage(driver);

        formPage.open();

        formPage.selectMaleRadio();

        Assert.assertTrue(
                formPage.isMaleSelected()
        );
    }

    @Test
    public void testCheckboxes() {

        FormPage formPage =
                new FormPage(driver);

        formPage.open();

        formPage.selectHobby();

        Assert.assertTrue(
                formPage.isHobbySelected()
        );
    }

    @Test
    public void testEmptyMandatoryFields() {

        FormPage formPage =
                new FormPage(driver);

        formPage.open();

        formPage.submitEmptyForm();

        Assert.assertTrue(
                formPage.isValidationVisible()
        );
    }
}