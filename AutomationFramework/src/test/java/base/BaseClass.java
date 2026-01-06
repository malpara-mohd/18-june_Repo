package base;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	protected static WebDriver driver;
    protected Logger logger = (Logger) LogManager.getLogger(this.getClass());
    
    String browser="chrome";
         @BeforeClass
         public void setUp() {
        
        if (browser.equalsIgnoreCase("chrome")) {

            System.setProperty("webdriver.chrome.driver",
                    "D:\\BroweserEXE\\chromedriver-win64\\chromedriver.exe");

            ChromeOptions options = new ChromeOptions();
            options.addArguments("--remote-allow-origins=*");

            driver = new ChromeDriver(options);
            logger.info("Chrome browser launched");

        } else if (browser.equalsIgnoreCase("firefox")) {
        	 System.setProperty("webdriver.gecko.driver",
                     "C:\\Users\\MD 10\\Downloads\\geckodriver-v0.31.0-win64\\geckodriver.exe");

             driver = new FirefoxDriver();
             logger.info("Firefox browser launched");
         }

         driver.manage().window().maximize();
         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
         driver.get("https://www.amazon.in");
     }

     @AfterClass
     public void tearDown() {
         if (driver != null) {
             driver.quit();
             logger.info("Browser closed successfully");
         }
     }
 
        }



