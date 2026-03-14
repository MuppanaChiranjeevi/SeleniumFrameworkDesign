package rahulshettyacademy.tests;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;
import rahulshettyacademy.testcomponents.BaseTest;

public class ErrorValidations extends BaseTest{
	
	
	@Test(groups = "ErrorHandling")
	public void validateInvalidLoginTest() {
		LandingPage landingPage = new LandingPage(driver);
		landingPage.loginApplication(config.getProperty("username"),config.getProperty("incorrectPassword"));
		landingPage.getErrorMsg();
		Assert.assertEquals(landingPage.getErrorMsg(), "Incorrect email or password.");
	}
	@Test
	public void productErrorValidationTest() {
		String productName = "ADIDAS ORIGINAL";
		LandingPage landingPage = new LandingPage(driver);
		ProductCatalogue productCatalogue = landingPage.loginApplication(config.getProperty("username"),config.getProperty("password"));
		WebElement reqProduct = productCatalogue.getProductByName(productName);
		productCatalogue.addProductToCart(reqProduct);
		CartPage cartPage = productCatalogue.goToCartPage();

		Assert.assertFalse(cartPage.verifyCartHasProduct("ZARA COAT 3"));
	}

}
