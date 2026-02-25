package utilities;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;

import java.nio.file.Files;

public class screenShotUtility {

    public static void takeScreenshot(WebDriver driver, String name) {

        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            File dest = new File(
                    System.getProperty("user.dir") +
                            "/target/imge/" + name + ".png"
            );

            Files.copy(src.toPath(), dest.toPath());

            System.out.println("Screenshot saved: " + name);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
