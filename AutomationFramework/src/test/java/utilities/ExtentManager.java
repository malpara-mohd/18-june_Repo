package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {
	
	private static ExtentReports extent;
	
	 public static ExtentReports getExtentReports() {
	        if (extent == null) {
	            // Report file path
	            String path = System.getProperty("user.dir") + "/test-output/ExtentReport.html";

	            // Spark Reporter
	            ExtentSparkReporter spark = new ExtentSparkReporter(path);
	            spark.config().setDocumentTitle("Automation Test Report");
	            spark.config().setReportName("Amazon Test Suite");
	            spark.config().setTheme(Theme.DARK);  // Dark theme

	            // ExtentReports setup
	            extent = new ExtentReports();
	            extent.attachReporter(spark);
	            extent.setSystemInfo("Tester", "Malpara Mohammed");
	            extent.setSystemInfo("Browser", utilities.ConfigReader.getProperty("browser"));
	        }
	        return extent;
 }
}