package automationExercise.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage extends BasePage {

	@FindBy(css = "textarea[name='message']")
	private WebElement comment;

	@FindBy(css = "a[href='/payment']")
	private WebElement placeOrderBtn;

	public CheckoutPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	public PaymentPage addCommentAndPlaceOrder(String note) {
		type(comment, note);
		scrollAndClick(placeOrderBtn);
		return new PaymentPage(driver);
	}
}
