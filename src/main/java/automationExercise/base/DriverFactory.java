package automationExercise.base;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class DriverFactory {
	private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	public static void initDriver(String browser) {
		if (driver.get() == null) {
			switch (browser.toLowerCase()) {
			case "firefox":
				WebDriverManager.firefoxdriver().setup();
				driver.set(new FirefoxDriver());
				break;
			case "edge":
				WebDriverManager.edgedriver().setup();
				driver.set(new EdgeDriver());
				break;
			default:
				WebDriverManager.chromedriver().setup();
				ChromeOptions options = new ChromeOptions();
				options.addArguments("--disable-notifications");
				options.addArguments("--disable-save-password-bubble");
				options.addArguments("--disable-infobars");
				options.setExperimentalOption("prefs",
						Map.of("credentials_enable_service", false, "profile.password_manager_enabled", false));

				options.addArguments("--incognito");
				driver.set(new ChromeDriver(options));
				break;
			}
			getDriver().manage().window().maximize();
			getDriver().manage().deleteAllCookies();
		}
	}

	public static WebDriver getDriver() {
		return driver.get();
	}

	public static void quitDriver() {
		if (getDriver() != null) {
			getDriver().quit();
			driver.remove();
		}
	}
}
