package automationExercise.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PaymentPage extends BasePage {

    @FindBy(name = "name_on_card")
    private WebElement nameOnCard;

    @FindBy(name = "card_number")
    private WebElement cardNumber;

    @FindBy(name = "cvc")
    private WebElement cvc;

    @FindBy(name = "expiry_month")
    private WebElement expMonth;

    @FindBy(name = "expiry_year")
    private WebElement expYear;

    @FindBy(id = "submit")
    private WebElement payAndConfirm;

    @FindBy(xpath = "//h2[@class='title text-center']")
    private WebElement successMsg;

    public PaymentPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public PaymentPage pay(String name, String number, String cv, String month, String year) {
        type(nameOnCard, name);
        type(cardNumber, number);
        type(cvc, cv);
        type(expMonth, month);
        type(expYear, year);
        scrollAndClick(payAndConfirm);
        return this;
    }

    public boolean isSuccess() {
        try {
            return successMsg.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
