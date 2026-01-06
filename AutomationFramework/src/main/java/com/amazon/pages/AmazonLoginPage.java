package com.amazon.pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AmazonLoginPage {
	WebDriver driver;

  // Locators
	// 🔹 Sign in link (top right)
    @FindBy(xpath = "//span[text()='Hello, sign in']")
    private WebElement signInLink;

    // 🔹 Email / Mobile input
    @FindBy(xpath = "//input[@id='ap_email_login']")
    private WebElement emailTextBox;

    // 🔹 Continue button
    @FindBy(xpath = "//input[@type='submit']")
    private WebElement continueButton;

    // 🔹 Password input	
    @FindBy(xpath = "//input[@type='password']")
    private WebElement passwordTextBox;

    // 🔹 Sign in submit button
    @FindBy(xpath = "//input[@id='signInSubmit']")
    private WebElement signInButton;
    
    @FindBy(xpath = "//div[contains(@class,'a-alert-content')]")
    private WebElement loginErrorBox;

    @FindBy(xpath = "//i[@class='a-icon a-icon-logo']")
    private WebElement amazoneIcon;
    
 // Constructor
    public AmazonLoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Actions
    public void clickSignIn() {
        signInLink.click();
    }

    public void enterEmail(String email) {
        emailTextBox.sendKeys(email);
    }

    public void clickContinue() {
        continueButton.click();
    }

    public void enterPassword(String password) {
        passwordTextBox.sendKeys(password);
    }

    public void clickLogin() {
        signInButton.click();
    }
    
    public String getLoginErrorText() {
        return loginErrorBox.getText();
    }
     public void clickOnAmazoneIcon() {
    	 amazoneIcon.click();
     }
      public void loginFlow (String email, String password) {
    	  clickSignIn();
    	  enterEmail(email);
    	  clickContinue();
    	  enterPassword(password);
    	  clickLogin();
      }
}

