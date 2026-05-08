package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FramePage;

public class FrameTest extends TestBase {

    @Test
    public void testSingleFrame() {

        FramePage framePage = new FramePage(driver);

        framePage.open();

        String text = framePage.getFrameText();

        Assert.assertTrue(
                text.contains("This is a sample page")
        );
    }

    @Test
    public void testNestedFrame() {

        FramePage framePage = new FramePage(driver);

        framePage.openNestedFrames();

        String text = framePage.getNestedFrameText();

        Assert.assertTrue(
                text.contains("Parent frame")
        );

        Assert.assertTrue(
                text.contains("Child Iframe")
        );
    }

    @Test
    public void testMainPageAccess() {

        FramePage framePage = new FramePage(driver);

        framePage.openNestedFrames();

        Assert.assertTrue(
                framePage.isMainPageAccessible()
        );
    }
}