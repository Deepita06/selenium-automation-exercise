package automationExercise.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class RegistrationInfoPage extends BasePage {

	@FindBy(id = "id_gender2")
	private WebElement titleMrs;

	@FindBy(id = "password")
	private WebElement password;

	@FindBy(id = "days")
	private WebElement days;

	@FindBy(id = "months")
	private WebElement months;

	@FindBy(id = "years")
	private WebElement years;

	@FindBy(id = "first_name")
	private WebElement firstName;

	@FindBy(id = "last_name")
	private WebElement lastName;

	@FindBy(id = "address1")
	private WebElement address;

	@FindBy(id = "country")
	private WebElement country;

	@FindBy(id = "state")
	private WebElement state;

	@FindBy(id = "city")
	private WebElement city;

	@FindBy(id = "zipcode")
	private WebElement zipcode;

	@FindBy(id = "mobile_number")
	private WebElement mobile;

	@FindBy(css = "button[data-qa='create-account']")
	private WebElement createAccountBtn;

	public RegistrationInfoPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	public AccountCreatedPage fillForm(String pwd) {
		click(titleMrs);
		type(password, pwd);
		new Select(days).selectByVisibleText("10");
		new Select(months).selectByVisibleText("June");
		new Select(years).selectByVisibleText("1990");
		type(firstName, "Deepita");
		type(lastName, "Sharma");
		type(address, "Street 1, DXB");
		new Select(country).selectByVisibleText("India");
		type(state, "Delhi");
		type(city, "Delhi");
		type(zipcode, "00000");
		type(mobile, "9999999999");
		click(createAccountBtn);
		return new AccountCreatedPage(driver);
	}
}
