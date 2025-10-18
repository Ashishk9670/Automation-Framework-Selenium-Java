# Yatra Automation Framework

A comprehensive Selenium automation framework for testing Yatra.com website using Java, TestNG, Page Object Model (POM) design pattern, Log4j for logging, and Extent Reports for test reporting.

## Framework Features

- **Page Object Model (POM)**: Clean separation of test logic and page elements
- **Log4j Integration**: Comprehensive logging throughout the framework
- **Extent Reports**: Beautiful HTML test reports with screenshots
- **WebDriver Management**: Thread-safe WebDriver management with WebDriverManager
- **Configuration Management**: Centralized configuration using properties files
- **Test Data Management**: JSON-based test data management
- **Screenshot Capture**: Automatic screenshot capture on test failures
- **Multi-browser Support**: Chrome, Firefox, and Edge browser support
- **Parallel Execution**: TestNG parallel execution support

## Project Structure

```
AutomationFramework/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── YatraAutomation/
│   │   │       ├── base/
│   │   │       │   ├── BaseTest.java
│   │   │       │   └── BasePage.java
│   │   │       ├── pages/
│   │   │       │   ├── HomePage.java
│   │   │       │   ├── LoginPage.java
│   │   │       │   └── FlightSearchResultsPage.java
│   │   │       └── utils/
│   │   │           ├── WebDriverManager.java
│   │   │           ├── ConfigManager.java
│   │   │           ├── ExtentReportManager.java
│   │   │           ├── TestDataManager.java
│   │   │           └── ScreenshotManager.java
│   │   └── resources/
│   │       ├── config.properties
│   │       └── log4j2.xml
│   └── test/
│       ├── java/
│       │   └── YatraAutomation/
│       │       └── tests/
│       │           ├── HomePageTest.java
│       │           ├── LoginTest.java
│       │           └── FlightSearchTest.java
│       └── resources/
│           └── testdata/
│               └── flightSearchData.json
├── test-output/
│   ├── ExtentReports/
│   ├── screenshots/
│   └── logs/
├── pom.xml
├── testng.xml
└── README.md
```

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher
- Chrome, Firefox, or Edge browser installed

## Setup Instructions

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd AutomationFramework
   ```

2. **Install dependencies**
   ```bash
   mvn clean install
   ```

3. **Configure browser settings**
   Edit `src/main/resources/config.properties` to set your preferred browser:
   ```properties
   browser=chrome
   baseUrl=https://www.yatra.com
   ```

## Running Tests

### Run all tests
```bash
mvn test
```

### Run specific test class
```bash
mvn test -Dtest=HomePageTest
```

### Run tests with specific browser
```bash
mvn test -Dbrowser=firefox
```

### Run tests in parallel
```bash
mvn test -Dparallel=methods -DthreadCount=3
```

## Test Reports

After running tests, you can find:

- **Extent Reports**: `test-output/ExtentReports/ExtentReport_<timestamp>.html`
- **Logs**: `test-output/logs/automation.log`
- **Screenshots**: `test-output/screenshots/` (on test failures)

## Configuration

### Browser Configuration
Edit `src/main/resources/config.properties`:
```properties
# Browser Configuration
browser=chrome
baseUrl=https://www.yatra.com

# Timeout Configuration
implicitWait=10
explicitWait=10
pageLoadTimeout=30
```

### Logging Configuration
Edit `src/main/resources/log4j2.xml` to customize logging levels and output formats.

## Adding New Tests

1. **Create a new Page Object** (if needed):
   ```java
   public class NewPage extends BasePage {
       // Page elements and methods
   }
   ```

2. **Create a new Test Class**:
   ```java
   public class NewTest extends BaseTest {
       @Test
       public void testMethod() {
           // Test implementation
       }
   }
   ```

3. **Add test data** (if needed):
   Update `src/test/resources/testdata/flightSearchData.json`

## Framework Components

### Base Classes
- **BaseTest**: Base class for all test classes with setup/teardown methods
- **BasePage**: Base class for all page objects with common WebDriver operations

### Utility Classes
- **WebDriverManager**: Manages WebDriver instances with thread safety
- **ConfigManager**: Manages configuration properties
- **ExtentReportManager**: Manages Extent Reports creation and logging
- **TestDataManager**: Manages test data from JSON files
- **ScreenshotManager**: Captures screenshots on test failures

### Page Objects
- **HomePage**: Yatra home page elements and methods
- **LoginPage**: Login page elements and methods
- **FlightSearchResultsPage**: Flight search results page elements and methods

## Best Practices

1. **Page Object Model**: Keep page elements and methods in separate page classes
2. **Logging**: Use appropriate log levels (INFO, DEBUG, WARN, ERROR)
3. **Test Data**: Use external test data files instead of hardcoding values
4. **Screenshots**: Screenshots are automatically captured on test failures
5. **Parallel Execution**: Use TestNG parallel execution for faster test runs
6. **Configuration**: Use properties files for environment-specific configurations

## Troubleshooting

### Common Issues

1. **WebDriver not found**: Ensure the browser is installed and WebDriverManager can download the driver
2. **Element not found**: Check if the page has loaded completely and locators are correct
3. **Test failures**: Check logs in `test-output/logs/` and screenshots in `test-output/screenshots/`

### Debug Mode
Run tests with debug logging:
```bash
mvn test -Dlog4j.configurationFile=src/main/resources/log4j2.xml
```

## Contributing

1. Follow the existing code structure and naming conventions
2. Add appropriate logging and comments
3. Update test data files when adding new test scenarios
4. Ensure all tests pass before submitting changes

## License

This project is licensed under the MIT License.
