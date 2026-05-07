package tests;

import org.testng.annotations.Test;
import pages.WidgetPage;

public class WidgetTest extends TestBase {

    @Test
    public void testWidgets() {

        WidgetPage widget = new WidgetPage(driver);

        widget.open();
        widget.selectDate();
        widget.moveSlider();
        widget.openAccordion();
    }
}