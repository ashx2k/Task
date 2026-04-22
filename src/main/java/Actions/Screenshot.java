package Actions;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;

public class Screenshot {

    public static String capture(WebDriver driver, String fileName) {
        fileName = fileName.replaceAll("[^a-zA-Z0-9]", "_");

        String folder = System.getProperty("user.dir") + "/screenshots/";
        new File(folder).mkdirs();

        String path = folder + fileName + ".png";

        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File dest = new File(path);
            FileUtils.copyFile(src, dest);
        } catch (IOException e) {
            System.out.println("Screenshot failed: " + e.getMessage());
        }

        return path;
    }
}