package YatraAutomation.pages;

import YatraAutomation.base.BasePage;
import YatraAutomation.utils.ExtentReportManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import java.util.List;

public class FlightSearchResultsPage extends BasePage {
    
    // Page Factory Elements using @FindBy annotations
    @FindBy(xpath = "//div[contains(@class,'flight-result')]")
    private List<WebElement> flightResults;
    
    @FindBy(xpath = "//div[contains(@class,'price')]")
    private List<WebElement> flightPrices;
    
    @FindBy(xpath = "//div[contains(@class,'duration')]")
    private List<WebElement> flightDurations;
    
    @FindBy(xpath = "//div[contains(@class,'airline')]")
    private List<WebElement> flightAirlines;
    
    @FindBy(xpath = "//button[contains(text(),'Book Now')]")
    private List<WebElement> bookNowButtons;
    
    @FindBy(xpath = "//button[contains(text(),'Filter')]")
    private WebElement filterButton;
    
    @FindBy(xpath = "//select[contains(@class,'sort')]")
    private WebElement sortDropdown;
    
    @FindBy(xpath = "//div[contains(@class,'no-results')]")
    private WebElement noResultsMessage;
    
    @FindBy(xpath = "//div[contains(@class,'loading')]")
    private WebElement loadingSpinner;

    public FlightSearchResultsPage() {
        super();
    }

    public boolean isFlightResultsDisplayed() {
        if (!flightResults.isEmpty()) {
            waitForElementToBeVisible(flightResults.get(0));
            boolean isDisplayed = isElementDisplayed(flightResults.get(0));
            ExtentReportManager.logInfo("Flight results displayed: " + isDisplayed);
            return isDisplayed;
        }
        return false;
    }

    public int getNumberOfFlightResults() {
        int count = flightResults.size();
        ExtentReportManager.logInfo("Number of flight results: " + count);
        return count;
    }

    public String getFlightPrice(int index) {
        if (index < flightPrices.size()) {
            String price = getText(flightPrices.get(index));
            ExtentReportManager.logInfo("Flight price at index " + index + ": " + price);
            return price;
        }
        return null;
    }

    public String getFlightDuration(int index) {
        if (index < flightDurations.size()) {
            String duration = getText(flightDurations.get(index));
            ExtentReportManager.logInfo("Flight duration at index " + index + ": " + duration);
            return duration;
        }
        return null;
    }

    public String getFlightAirline(int index) {
        if (index < flightAirlines.size()) {
            String airline = getText(flightAirlines.get(index));
            ExtentReportManager.logInfo("Flight airline at index " + index + ": " + airline);
            return airline;
        }
        return null;
    }

    public void clickBookNowButton(int index) {
        if (index < bookNowButtons.size()) {
            click(bookNowButtons.get(index));
            ExtentReportManager.logInfo("Clicked Book Now button for flight at index: " + index);
        }
    }

    public void clickFilterButton() {
        click(filterButton);
        ExtentReportManager.logInfo("Clicked on Filter button");
    }

    public void selectSortOption(String sortOption) {
        // Add sort selection logic here
        ExtentReportManager.logInfo("Selected sort option: " + sortOption);
    }

    public boolean isNoResultsMessageDisplayed() {
        boolean isDisplayed = isElementDisplayed(noResultsMessage);
        ExtentReportManager.logInfo("No results message displayed: " + isDisplayed);
        return isDisplayed;
    }

    public void waitForResultsToLoad() {
        if (!flightResults.isEmpty()) {
            waitForElementToBeVisible(flightResults.get(0));
        }
        ExtentReportManager.logInfo("Waited for flight results to load");
    }

    public String getPageTitle() {
        String title = super.getPageTitle();
        ExtentReportManager.logInfo("Flight search results page title: " + title);
        return title;
    }
}
