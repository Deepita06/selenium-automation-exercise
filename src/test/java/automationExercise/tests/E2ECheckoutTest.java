package automationExercise.tests;

import automationExercise.base.BaseTest;
import automationExercise.pages.HomePage;
import automationExercise.pages.PaymentPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.UUID;

public class E2ECheckoutTest extends BaseTest {
	@Test(retryAnalyzer = automationExercise.listeners.RetryAnalyzer.class, 
			description = "Verify that a newly registered user can log in, select a product, and complete the payment")
	public void testE2ECheckout() throws InterruptedException {
	    String email = "deepita+" + UUID.randomUUID().toString().substring(0, 8) + "@example.com";
	    String pwd = "Password@123";

	    HomePage home = new HomePage(driver);

	    // Chain all page actions
	    PaymentPage payment = home
	        .loginLink()
	        .startSignup("Deepita", email)
	        .fillForm(pwd)
	        .navigateHome()
	        .goToProducts()
	        .search("green top")
	        .addFirstProductToCart()
	        .goToCart()
	        .checkout()
	        .addCommentAndPlaceOrder("Do not ring bell, leave at the door")
	        .pay("Deepita Sharma", "4242424242424242", "123", "08", "2035");

	    Assert.assertTrue(payment.isSuccess(), "Order failed");
	}

}
