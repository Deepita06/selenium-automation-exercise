package automationExercise.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage extends BasePage {

	@FindBy(css = "a.check_out")
	private WebElement proceedToCheckout;

	public CartPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	public int getCartRows() {
		return driver.findElements(By.cssSelector("#cart_info_table tbody tr")).size();
	}

	public CheckoutPage checkout() {
		scrollAndClick(proceedToCheckout);
		return new CheckoutPage(driver);
	}
}
