package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LaunchTest extends BaseTest {

    @Test
    public void verifyTitle() {

        String title = driver.getTitle();

        System.out.println(title);

        Assert.assertFalse(title.isEmpty());
    }
}