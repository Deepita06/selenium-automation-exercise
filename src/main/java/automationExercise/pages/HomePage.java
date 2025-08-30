package automationExercise.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

	@FindBy(css = "a[href='/login']")
	private WebElement loginLink;

	@FindBy(css = "a[href='/products']")
	private WebElement productsLink;

	public HomePage(WebDriver driver) {
		super(driver);
	}

	public LoginPage loginLink() {
		click(loginLink);
		return new LoginPage(driver);
	}

	public ProductsPage goToProducts() {
		click(productsLink);
		return new ProductsPage(driver);
	}
}
