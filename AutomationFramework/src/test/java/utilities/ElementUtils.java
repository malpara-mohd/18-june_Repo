package utilities;

import org.openqa.selenium.WebElement;

public class ElementUtils {
	 public static void click(WebElement element) {
	        element.click();
	    }

	    public static void sendKeys(WebElement element, String value) {
	        element.clear();
	        element.sendKeys(value);
	    }

	    public static String getText(WebElement element) {
	        return element.getText();
	    }

	    public static boolean isDisplayed(WebElement element) {
	        return element.isDisplayed();
	    }
}
