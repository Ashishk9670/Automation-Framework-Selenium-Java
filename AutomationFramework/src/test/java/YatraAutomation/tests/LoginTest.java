package YatraAutomation.tests;

import YatraAutomation.base.BaseTest;
import YatraAutomation.pages.HomePage;
import YatraAutomation.pages.LoginPage;
import YatraAutomation.utils.ExtentReportManager;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    
    private HomePage homePage;
    private LoginPage loginPage;

    @BeforeMethod
    public void setUpTest() {
        homePage = new HomePage();
        loginPage = new LoginPage();
        homePage.navigateToHomePage();
    }

    // @Test(description = "Verify login modal opens successfully")
    // public void testLoginModalOpens() {
    //     ExtentReportManager.logInfo("Starting test: Verify login modal opens successfully");
        
    //     // Click on login button
    //     homePage.clickLoginButton();
        
    //     // Verify login modal is displayed
    //     Assert.assertTrue(loginPage.isLoginModalDisplayed(), "Login modal should be displayed");
    //     ExtentReportManager.logPass("Login modal opened successfully");
        
    //     // Verify email input is displayed
    //     Assert.assertTrue(loginPage.isEmailInputDisplayed(), "Email input should be displayed");
    //     ExtentReportManager.logPass("Email input field is displayed");
    // }

    // @Test(description = "Verify login with invalid email")
    // public void testLoginWithInvalidEmail() {
    //     ExtentReportManager.logInfo("Starting test: Verify login with invalid email");
        
    //     // Open login modal
    //     homePage.clickLoginButton();
        
    //     // Enter invalid email
    //     loginPage.enterEmail("invalid-email");
    //     loginPage.clickContinueButton();
        
    //     // Verify error message or behavior
    //     // Note: This test might need adjustment based on actual Yatra behavior
    //     ExtentReportManager.logPass("Invalid email test completed");
    // }

    // @Test(description = "Verify login form elements")
    // public void testLoginFormElements() {
    //     ExtentReportManager.logInfo("Starting test: Verify login form elements");
        
    //     // Open login modal
    //     homePage.clickLoginButton();
        
    //     // Verify email input
    //     Assert.assertTrue(loginPage.isEmailInputDisplayed(), "Email input should be displayed");
    //     ExtentReportManager.logPass("Email input field verified");
        
    //     // Test email input functionality
    //     loginPage.enterEmail("test@example.com");
    //     loginPage.clickContinueButton();
        
        // Wait for password field to appear and verify
    //     Assert.assertTrue(loginPage.isPasswordInputDisplayed(), "Password input should be displayed");
    //     ExtentReportManager.logPass("Password input field verified");
    // }

    // @Test(description = "Verify forgot password link")
    // public void testForgotPasswordLink() {
    //     ExtentReportManager.logInfo("Starting test: Verify forgot password link");
        
    //     // Open login modal
    //     homePage.clickLoginButton();
        
    //     // Click forgot password link
    //     loginPage.clickForgotPasswordLink();
    //     ExtentReportManager.logPass("Forgot password link clicked successfully");
    // }

    // @Test(description = "Verify sign up link from login page")
    // public void testSignUpLinkFromLogin() {
    //     ExtentReportManager.logInfo("Starting test: Verify sign up link from login page");
        
    //     // Open login modal
    //     homePage.clickLoginButton();
        
    //     // Click sign up link
    //     loginPage.clickSignUpLink();
    //     ExtentReportManager.logPass("Sign up link clicked successfully");
    // }
}
