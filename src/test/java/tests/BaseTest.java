package tests; // Updated package

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BaseTest {
    // ThreadLocal is REQUIRED for parallel=methods
    protected static ThreadLocal<WebDriver> threadDriver = new ThreadLocal<>();
    public Logger log = LogManager.getLogger(BaseTest.class);

    @BeforeMethod
    public void setup() {
        log.info("Launching browser...");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        threadDriver.set(driver);
        getDriver().get("https://webdriveruniversity.com/Contact-Us/contactus.html");
    }

    // Use this method in your tests to get the driver
    public WebDriver getDriver() {
        return threadDriver.get();
    }

    @AfterMethod
    public void tearDown() {
        log.info("Closing browser...");
        if (getDriver() != null) {
            getDriver().quit();
        }
        threadDriver.remove(); // Clean up thread memory
    }
}