package automationExercise.base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import automationExercise.utils.ConfigReader;

public class BaseTest {
    protected WebDriver driver;
    protected ConfigReader config;

    @Parameters({"browser"})
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional("chrome")String browser) {
        config = new ConfigReader();
        DriverFactory.initDriver(browser);  
        driver = DriverFactory.getDriver();
        driver.get(config.get("baseUrl"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
