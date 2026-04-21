package utils;

import java.io.File;
import org.openqa.selenium.*;
import org.apache.commons.io.FileUtils;

public class ScreenshotUtil {

    public static void captureScreenshot(WebDriver driver, String name) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);

            String path = System.getProperty("user.dir")
                    + "/reports/screenshots/"
                    + name + "_" + System.currentTimeMillis() + ".png";

            FileUtils.copyFile(src, new File(path));
            System.out.println("Screenshot saved at: " + path);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
