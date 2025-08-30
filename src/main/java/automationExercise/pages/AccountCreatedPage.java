package automationExercise.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountCreatedPage extends BasePage {

	@FindBy(css = "h2[data-qa='account-created']")
	private WebElement accountCreatedHeader;

	@FindBy(css = "a[data-qa='continue-button']")
	private WebElement continueBtn;

	public AccountCreatedPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	public boolean isAccountCreated() {
		return accountCreatedHeader.isDisplayed();
	}

	public HomePage navigateHome() {
		click(continueBtn);
        return new HomePage(driver);
    }
}
