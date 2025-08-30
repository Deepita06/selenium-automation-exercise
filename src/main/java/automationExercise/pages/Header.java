//package automationExercise.pages;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.PageFactory;
//
//public class Header {
//    private final WebDriver driver;
//
//    @FindBy(css = "a[href='/logout']")
//    private WebElement logoutLink;
//
//    @FindBy(css = "a[href='/delete_account']")
//    private WebElement deleteAccountLink;
//
//    @FindBy(css = "a[href='/view_cart']")
//    private WebElement cartLink;
//
//    public Header(WebDriver driver) {
//        this.driver = driver;
//        PageFactory.initElements(driver, this);
//    }
//
//    public void logout() { logoutLink.click(); }
//    public void deleteAccount() { deleteAccountLink.click(); }
//    public void openCart() { cartLink.click(); }
//}
