package utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtils {

	public static String takeScreenshot(WebDriver driver, String testName) {
		
		 // Generate timestamp
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        
        String path = System.getProperty("user.dir")
                + "/src/test/resources/screenshots/"
                + testName + "_" + timestamp + ".png";

        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File dest = new File(path);
            FileHandler.copy(src, dest);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return path;
    }
}


