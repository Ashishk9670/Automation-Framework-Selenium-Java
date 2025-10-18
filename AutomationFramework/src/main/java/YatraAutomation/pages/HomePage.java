package YatraAutomation.pages;

import YatraAutomation.base.BasePage;
import YatraAutomation.utils.ConfigManager;
import YatraAutomation.utils.ExtentReportManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
    
    // Page Factory Elements using @FindBy annotations
    @FindBy(xpath = "//a[contains(text(),'Flights') or @title='Flights']")
    private WebElement flightsTab;
    
    @FindBy(xpath = "//a[contains(text(),'Hotels') or @title='Hotels']")
    private WebElement hotelsTab;
    
    @FindBy(xpath = "//a[contains(text(),'Trains') or @title='Trains']")
    private WebElement trainsTab;
    
    @FindBy(xpath = "//a[contains(text(),'Buses') or @title='Buses']")
    private WebElement busesTab;
    
    @FindBy(xpath = "//a[contains(text(),'Holidays') or @title='Holidays']")
    private WebElement holidaysTab;
    
    @FindBy(xpath = "//input[@id='BE_flight_origin_city' or contains(@placeholder,'From')]")
    private WebElement fromCityInput;
    
    @FindBy(xpath = "//input[@id='BE_flight_arrival_city' or contains(@placeholder,'To')]")
    private WebElement toCityInput;
    
    @FindBy(xpath = "//input[@id='BE_flight_origin_date' or contains(@placeholder,'Depart')]")
    private WebElement departureDate;
    
    @FindBy(xpath = "//input[@id='BE_flight_arrival_date' or contains(@placeholder,'Return')]")
    private WebElement returnDate;
    
    @FindBy(xpath = "//button[@id='BE_flight_flsearch_btn' or contains(text(),'Search')]")
    private WebElement searchFlightsButton;
    
    @FindBy(xpath = "//img[contains(@alt,'Yatra') or contains(@src,'yatra') or contains(@class,'logo')]")
    private WebElement yatraLogo;
    
    @FindBy(xpath = "//a[contains(text(),'Login') or contains(text(),'Sign In')]")
    private WebElement loginButton;
    
    @FindBy(xpath = "//a[contains(text(),'Sign Up') or contains(text(),'Register')]")
    private WebElement signUpButton;

    public HomePage() {
        super();
    }

    public void navigateToHomePage() {
        String baseUrl = ConfigManager.getProperty("baseUrl", "https://www.yatra.com");
        navigateTo(baseUrl);
        ExtentReportManager.logInfo("Navigated to Yatra Home Page");
    }

    public void clickFlightsTab() {
        click(flightsTab);
        ExtentReportManager.logInfo("Clicked on Flights tab");
    }

    public void clickHotelsTab() {
        click(hotelsTab);
        ExtentReportManager.logInfo("Clicked on Hotels tab");
    }

    public void clickTrainsTab() {
        click(trainsTab);
        ExtentReportManager.logInfo("Clicked on Trains tab");
    }

    public void clickBusesTab() {
        click(busesTab);
        ExtentReportManager.logInfo("Clicked on Buses tab");
    }

    public void clickHolidaysTab() {
        click(holidaysTab);
        ExtentReportManager.logInfo("Clicked on Holidays tab");
    }

    public void enterFromCity(String city) {
        sendKeys(fromCityInput, city);
        ExtentReportManager.logInfo("Entered from city: " + city);
    }

    public void enterToCity(String city) {
        sendKeys(toCityInput, city);
        ExtentReportManager.logInfo("Entered to city: " + city);
    }

    public void selectDepartureDate(String date) {
        click(departureDate);
        // Add date selection logic here
        ExtentReportManager.logInfo("Selected departure date: " + date);
    }

    public void selectReturnDate(String date) {
        click(returnDate);
        // Add date selection logic here
        ExtentReportManager.logInfo("Selected return date: " + date);
    }

    public void clickSearchFlights() {
        click(searchFlightsButton);
        ExtentReportManager.logInfo("Clicked on Search Flights button");
    }

    public boolean isYatraLogoDisplayed() {
        boolean isDisplayed = isElementDisplayed(yatraLogo);
        ExtentReportManager.logInfo("Yatra logo displayed: " + isDisplayed);
        return isDisplayed;
    }

    public void clickLoginButton() {
        click(loginButton);
        ExtentReportManager.logInfo("Clicked on Login button");
    }

    public void clickSignUpButton() {
        click(signUpButton);
        ExtentReportManager.logInfo("Clicked on Sign Up button");
    }

    public String getPageTitle() {
        String title = super.getPageTitle();
        ExtentReportManager.logInfo("Page title: " + title);
        return title;
    }

    public boolean isFlightsTabDisplayed() {
        return isElementDisplayed(flightsTab);
    }

    public boolean isHotelsTabDisplayed() {
        return isElementDisplayed(hotelsTab);
    }

    public boolean isTrainsTabDisplayed() {
        return isElementDisplayed(trainsTab);
    }

    public boolean isBusesTabDisplayed() {
        return isElementDisplayed(busesTab);
    }

    public boolean isHolidaysTabDisplayed() {
        return isElementDisplayed(holidaysTab);
    }
}
