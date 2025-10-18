package YatraAutomation.tests;

import YatraAutomation.base.BaseTest;
import YatraAutomation.pages.FlightSearchResultsPage;
import YatraAutomation.pages.HomePage;
import YatraAutomation.utils.ExtentReportManager;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FlightSearchTest extends BaseTest {
    
    private HomePage homePage;
    private FlightSearchResultsPage flightSearchResultsPage;

    @BeforeMethod
    public void setUpTest() {
        homePage = new HomePage();
        flightSearchResultsPage = new FlightSearchResultsPage();
        homePage.navigateToHomePage();
    }

    // @Test(description = "Verify flight search functionality")
    // public void testFlightSearch() {
    //     ExtentReportManager.logInfo("Starting test: Verify flight search functionality");
        
    //     // Click on flights tab
    //     homePage.clickFlightsTab();
    //     ExtentReportManager.logPass("Flights tab clicked");
        
    //     // Enter search criteria
    //     homePage.enterFromCity("Delhi");
    //     ExtentReportManager.logPass("From city entered: Delhi");
        
    //     homePage.enterToCity("Mumbai");
    //     ExtentReportManager.logPass("To city entered: Mumbai");
        
    //     homePage.selectDepartureDate("2024-12-25");
    //     ExtentReportManager.logPass("Departure date selected");
        
    //     homePage.selectReturnDate("2024-12-30");
    //     ExtentReportManager.logPass("Return date selected");
        
    //     // Click search button
    //     homePage.clickSearchFlights();
    //     ExtentReportManager.logPass("Search flights button clicked");
        
    //     // Verify search results page
    //     flightSearchResultsPage.waitForResultsToLoad();
    //     String pageTitle = flightSearchResultsPage.getPageTitle();
    //     Assert.assertTrue(pageTitle.contains("Flight") || pageTitle.contains("Search"), 
    //                      "Page title should contain flight search related text");
    //     ExtentReportManager.logPass("Flight search results page loaded: " + pageTitle);
    // }

    // @Test(description = "Verify flight search results display")
    // public void testFlightSearchResults() {
    //     ExtentReportManager.logInfo("Starting test: Verify flight search results display");
        
    //     // Perform flight search
    //     homePage.clickFlightsTab();
    //     homePage.enterFromCity("Delhi");
    //     homePage.enterToCity("Mumbai");
    //     homePage.selectDepartureDate("2024-12-25");
    //     homePage.selectReturnDate("2024-12-30");
    //     homePage.clickSearchFlights();
        
    //     // Wait for results and verify
    //     flightSearchResultsPage.waitForResultsToLoad();
        
    //     // Check if results are displayed
    //     boolean resultsDisplayed = flightSearchResultsPage.isFlightResultsDisplayed();
    //     if (resultsDisplayed) {
    //         int resultCount = flightSearchResultsPage.getNumberOfFlightResults();
    //         ExtentReportManager.logPass("Flight results displayed. Count: " + resultCount);
            
    //         // Verify flight details are available
    //         if (resultCount > 0) {
    //             String price = flightSearchResultsPage.getFlightPrice(0);
    //             String duration = flightSearchResultsPage.getFlightDuration(0);
    //             String airline = flightSearchResultsPage.getFlightAirline(0);
                
    //             ExtentReportManager.logInfo("First flight details - Price: " + price + 
    //                                       ", Duration: " + duration + ", Airline: " + airline);
    //         }
    //     } else {
    //         // Check if no results message is displayed
    //         boolean noResults = flightSearchResultsPage.isNoResultsMessageDisplayed();
    //         if (noResults) {
    //             ExtentReportManager.logInfo("No flight results found for the search criteria");
    //         } else {
    //             ExtentReportManager.logWarning("Flight search results status unclear");
    //         }
    //     }
    // }

    // @Test(description = "Verify flight search with different cities")
    // public void testFlightSearchDifferentCities() {
    //     ExtentReportManager.logInfo("Starting test: Verify flight search with different cities");
        
    //     // Test with different city combinations
    //     String[][] cityPairs = {
    //         {"Bangalore", "Chennai"},
    //         {"Kolkata", "Hyderabad"},
    //         {"Pune", "Ahmedabad"}
    //     };
        
    //     for (String[] cities : cityPairs) {
    //         ExtentReportManager.logInfo("Testing flight search: " + cities[0] + " to " + cities[1]);
            
    //         homePage.clickFlightsTab();
    //         homePage.enterFromCity(cities[0]);
    //         homePage.enterToCity(cities[1]);
    //         homePage.selectDepartureDate("2024-12-25");
    //         homePage.selectReturnDate("2024-12-30");
    //         homePage.clickSearchFlights();
            
    //         flightSearchResultsPage.waitForResultsToLoad();
    //         ExtentReportManager.logPass("Flight search completed for " + cities[0] + " to " + cities[1]);
            
    //         // Navigate back to home page for next iteration
    //         homePage.navigateToHomePage();
    //     }
    // }

    // @Test(description = "Verify flight search filters and sorting")
    // public void testFlightSearchFilters() {
    //     ExtentReportManager.logInfo("Starting test: Verify flight search filters and sorting");
        
    //     // Perform basic flight search
    //     homePage.clickFlightsTab();
    //     homePage.enterFromCity("Delhi");
    //     homePage.enterToCity("Mumbai");
    //     homePage.selectDepartureDate("2024-12-25");
    //     homePage.selectReturnDate("2024-12-30");
    //     homePage.clickSearchFlights();
        
    //     flightSearchResultsPage.waitForResultsToLoad();
        
    //     // Test filter functionality
    //     if (flightSearchResultsPage.isFlightResultsDisplayed()) {
    //         flightSearchResultsPage.clickFilterButton();
    //         ExtentReportManager.logPass("Filter button clicked successfully");
            
    //         // Test sorting functionality
    //         flightSearchResultsPage.selectSortOption("Price");
    //         ExtentReportManager.logPass("Sort option selected successfully");
    //     } else {
    //         ExtentReportManager.logInfo("No results available to test filters");
    //     }
    // }
}
