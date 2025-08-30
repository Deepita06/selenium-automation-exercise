package automationExercise.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductsPage extends BasePage {

	@FindBy(css = "input#search_product")
	private WebElement searchInput;

	@FindBy(xpath = "//button[@class='btn btn-default btn-lg']")
	private WebElement searchButton;

	@FindBy(css = "a[href='/view_cart']")
	private WebElement viewCartLink;

	public ProductsPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	public ProductsPage search(String productName) {
		type(searchInput, productName);
		scrollAndClick(searchButton);
		return this;
	}

	public ProductsPage addFirstProductToCart() {
		WebElement firstCard = waitForVisibility(By.cssSelector(".features_items .product-image-wrapper"));
		new Actions(driver).moveToElement(firstCard).perform();
		WebElement addBtn = firstCard.findElement(By.xpath(".//a[@class='btn btn-default add-to-cart']"));
		scrollAndClick(addBtn);
		WebElement continueBtn = waitForVisibility(By.cssSelector(".modal-content .btn.btn-success.close-modal"));
		scrollAndClick(continueBtn);
		return this;
	}

	public CartPage goToCart() {
		scrollAndClick(viewCartLink);
		return new CartPage(driver);
	}
}
