package rahulshettyacademy.tests;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckoutPage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.OrderPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;
import rahulshettyacademy.testcomponents.BaseTest;

public class SubmitOrder extends BaseTest {
	String productName = "ZARA COAT 3";

	@Test
	public void SubmitOrderTest() {

		LandingPage landingPage = new LandingPage(driver);
		ProductCatalogue productCatalogue = landingPage.loginApplication(config.getProperty("username"),
				config.getProperty("password"));
		WebElement reqProduct = productCatalogue.getProductByName(productName);
		productCatalogue.addProductToCart(reqProduct);
		CartPage cartPage = productCatalogue.goToCartPage();

		Assert.assertTrue(cartPage.verifyCartHasProduct(productName));
		CheckoutPage checkoutPage = cartPage.goTOCheckout();
		checkoutPage.selectCountry("india");
		ConfirmationPage confirmationPage = checkoutPage.placeOrder();
		Assert.assertTrue(confirmationPage.getConfirmationMessage().equalsIgnoreCase("THANKYOU FOR THE ORDER."));

	}


	@Test(dependsOnMethods = { "SubmitOrderTest" })
	public void verifyOrderTest() {
		LandingPage landingPage = new LandingPage(driver);
		ProductCatalogue productCatalogue = landingPage.loginApplication(config.getProperty("username"),
				config.getProperty("password"));
		OrderPage orderPage = productCatalogue.goToOrderPage();
		Assert.assertTrue(orderPage.verifyOrderHasProduct(productName));

	}

}
