package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.WidgetPage;

public class WidgetTest extends TestBase {

    @Test
    public void testDatePicker() {

        WidgetPage widgetPage = new WidgetPage(driver);

        widgetPage.openDatePicker();

        widgetPage.selectDate("05/08/2026");

        Assert.assertTrue(
                widgetPage.getDateValue().contains("05/08/2026")
        );
    }

    @Test
    public void testSlider() {

        WidgetPage widgetPage = new WidgetPage(driver);

        widgetPage.openSlider();

        widgetPage.moveSlider();

        int value = Integer.parseInt(
                widgetPage.getSliderValue()
        );

        Assert.assertTrue(value > 25);
    }

    @Test
    public void testAccordion() {

        WidgetPage widgetPage = new WidgetPage(driver);

        widgetPage.openAccordion();

        widgetPage.clickAccordion();

        Assert.assertTrue(
                widgetPage.isAccordionVisible()
        );
    }
}