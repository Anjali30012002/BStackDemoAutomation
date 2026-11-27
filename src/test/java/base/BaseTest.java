
package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import utils.ConfigReader;
import utils.WebDriverFactory;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {

        // Load configuration
        ConfigReader.loadProperties();

        // Read browser name
        String browser = ConfigReader.getProperty("browser");

        // Initialize browser
        driver = WebDriverFactory.createDriver(browser);

        // Open application
        String url = ConfigReader.getProperty("url");
        driver.get(url);

        System.out.println("Application launched successfully!");
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed successfully!");
        }
    }
}
