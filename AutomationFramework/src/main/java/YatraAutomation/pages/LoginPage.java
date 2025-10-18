package YatraAutomation.pages;

import YatraAutomation.base.BasePage;
import YatraAutomation.utils.ExtentReportManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
    
    // Page Factory Elements using @FindBy annotations
    @FindBy(id = "login-input")
    private WebElement emailInput;
    
    @FindBy(id = "login-continue-btn")
    private WebElement continueButton;
    
    @FindBy(id = "login-password")
    private WebElement passwordInput;
    
    @FindBy(id = "login-submit-btn")
    private WebElement loginButton;
    
    @FindBy(xpath = "//a[contains(text(),'Forgot Password?')]")
    private WebElement forgotPasswordLink;
    
    @FindBy(xpath = "//a[contains(text(),'Sign Up')]")
    private WebElement signUpLink;
    
    @FindBy(xpath = "//div[contains(@class,'error')]")
    private WebElement errorMessage;
    
    @FindBy(xpath = "//div[contains(@class,'login-modal')]")
    private WebElement loginModal;

    public LoginPage() {
        super();
    }

    public void enterEmail(String email) {
        sendKeys(emailInput, email);
        ExtentReportManager.logInfo("Entered email: " + email);
    }

    public void clickContinueButton() {
        click(continueButton);
        ExtentReportManager.logInfo("Clicked on Continue button");
    }

    public void enterPassword(String password) {
        sendKeys(passwordInput, password);
        ExtentReportManager.logInfo("Entered password");
    }

    public void clickLoginButton() {
        click(loginButton);
        ExtentReportManager.logInfo("Clicked on Login button");
    }

    public void clickForgotPasswordLink() {
        click(forgotPasswordLink);
        ExtentReportManager.logInfo("Clicked on Forgot Password link");
    }

    public void clickSignUpLink() {
        click(signUpLink);
        ExtentReportManager.logInfo("Clicked on Sign Up link");
    }

    public String getErrorMessage() {
        String errorMsg = getText(errorMessage);
        ExtentReportManager.logInfo("Error message: " + errorMsg);
        return errorMsg;
    }

    public boolean isLoginModalDisplayed() {
        boolean isDisplayed = isElementDisplayed(loginModal);
        ExtentReportManager.logInfo("Login modal displayed: " + isDisplayed);
        return isDisplayed;
    }

    public boolean isEmailInputDisplayed() {
        return isElementDisplayed(emailInput);
    }

    public boolean isPasswordInputDisplayed() {
        return isElementDisplayed(passwordInput);
    }

    public void performLogin(String email, String password) {
        enterEmail(email);
        clickContinueButton();
        waitForElementToBeVisible(passwordInput);
        enterPassword(password);
        clickLoginButton();
        ExtentReportManager.logInfo("Performed login with email: " + email);
    }
}
