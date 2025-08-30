package automationExercise.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

	// Login
	@FindBy(css = "input[data-qa='login-email']")
	private WebElement loginEmail;

	@FindBy(css = "input[data-qa='login-password']")
	private WebElement loginPassword;

	@FindBy(css = "button[data-qa='login-button']")
	private WebElement loginButton;

	// Signup
	@FindBy(css = "input[data-qa='signup-name']")
	private WebElement signupName;

	@FindBy(css = "input[data-qa='signup-email']")
	private WebElement signupEmail;

	@FindBy(css = "button[data-qa='signup-button']")
	private WebElement signupButton;

	// Constructor
	public LoginPage(WebDriver driver) {
		super(driver);
	}

	public HomePage login(String email, String password) {
		type(loginEmail, email);
		type(loginPassword, password);
		click(loginButton);
		return new HomePage(driver);
	}

	public RegistrationInfoPage startSignup(String name, String email) {
		type(signupName, name);
		type(signupEmail, email);
		click(signupButton);
		return new RegistrationInfoPage(driver);
	}
}
