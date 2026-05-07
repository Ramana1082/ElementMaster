package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FramePage;

public class FrameTest extends TestBase {

    @Test
    public void testFrame() {

        FramePage framePage = new FramePage(driver);
        framePage.open();

        String text = framePage.getFrameText();

        Assert.assertTrue(text.contains("This is a sample page"));
    }
}