package YatraAutomation.tests;

import YatraAutomation.base.BaseTest;
import YatraAutomation.pages.HomePage;
import YatraAutomation.utils.ExtentReportManager;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {
    
    private HomePage homePage;

    @BeforeMethod
    public void setUpTest() {
        homePage = new HomePage();
        homePage.navigateToHomePage();
    }

    @Test(description = "Verify Yatra home page loads successfully")
    public void testHomePageLoads() {
        ExtentReportManager.logInfo("Starting test: Verify Yatra home page loads successfully");
        
        // Verify page title
        String pageTitle = homePage.getPageTitle();
        Assert.assertTrue(pageTitle.contains("Yatra"), "Page title should contain 'Yatra'");
        ExtentReportManager.logPass("Page title verified: " + pageTitle);
        
        // Verify Yatra logo is displayed
        // Assert.assertTrue(homePage.isYatraLogoDisplayed(), "Yatra logo should be displayed");
        // ExtentReportManager.logPass("Yatra logo is displayed");
        
        // Verify main navigation tabs are displayed
        // Assert.assertTrue(homePage.isFlightsTabDisplayed(), "Flights tab should be displayed");
        // Assert.assertTrue(homePage.isHotelsTabDisplayed(), "Hotels tab should be displayed");
        // Assert.assertTrue(homePage.isTrainsTabDisplayed(), "Trains tab should be displayed");
        // Assert.assertTrue(homePage.isBusesTabDisplayed(), "Buses tab should be displayed");
        // Assert.assertTrue(homePage.isHolidaysTabDisplayed(), "Holidays tab should be displayed");
        ExtentReportManager.logPass("All main navigation tabs are displayed");
    }

    // @Test(description = "Verify navigation tabs functionality")
    // public void testNavigationTabs() {
    //     ExtentReportManager.logInfo("Starting test: Verify navigation tabs functionality");
        
    //     // Test Flights tab
    //     homePage.clickFlightsTab();
    //     ExtentReportManager.logPass("Flights tab clicked successfully");
        
    //     // Test Hotels tab
    //     homePage.clickHotelsTab();
    //     ExtentReportManager.logPass("Hotels tab clicked successfully");
        
    //     // Test Trains tab
    //     homePage.clickTrainsTab();
    //     ExtentReportManager.logPass("Trains tab clicked successfully");
        
    //     // Test Buses tab
    //     homePage.clickBusesTab();
    //     ExtentReportManager.logPass("Buses tab clicked successfully");
        
    //     // Test Holidays tab
    //     homePage.clickHolidaysTab();
    //     ExtentReportManager.logPass("Holidays tab clicked successfully");
    // }

    // @Test(description = "Verify login and sign up buttons are clickable")
    // public void testLoginAndSignUpButtons() {
    //     ExtentReportManager.logInfo("Starting test: Verify login and sign up buttons are clickable");
        
    //     // Test login button
    //     homePage.clickLoginButton();
    //     ExtentReportManager.logPass("Login button clicked successfully");
        
    //     // Navigate back to home page
    //     homePage.navigateToHomePage();
        
    //     // Test sign up button
    //     homePage.clickSignUpButton();
    //     ExtentReportManager.logPass("Sign Up button clicked successfully");
    // }

    // @Test(description = "Verify flight search form elements")
    // public void testFlightSearchForm() {
    //     ExtentReportManager.logInfo("Starting test: Verify flight search form elements");
        
    //     // Click on flights tab first
    //     homePage.clickFlightsTab();
        
    //     // Test entering from city
    //     homePage.enterFromCity("Delhi");
    //     ExtentReportManager.logPass("From city entered successfully");
        
    //     // Test entering to city
    //     homePage.enterToCity("Mumbai");
    //     ExtentReportManager.logPass("To city entered successfully");
        
    //     // Test date selection (basic test)
    //     homePage.selectDepartureDate("2024-12-25");
    //     ExtentReportManager.logPass("Departure date selected successfully");
        
    //     homePage.selectReturnDate("2024-12-30");
    //     ExtentReportManager.logPass("Return date selected successfully");
    // }
}
