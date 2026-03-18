package rahulshettyacademy.tests;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;
import rahulshettyacademy.testcomponents.BaseTest;
import rahulshettyacademy.testcomponents.RetryFailedTestCases;

public class ErrorValidations extends BaseTest{
	
	
	@Test(groups = "ErrorHandling",retryAnalyzer = RetryFailedTestCases.class)
	public void validateInvalidLoginTest() {
		LandingPage landingPage = new LandingPage(driver);
		landingPage.loginApplication(config.getProperty("username"),config.getProperty("incorrectPassword"));
		landingPage.getErrorMsg();
		Assert.assertEquals(landingPage.getErrorMsg(), "Incorrect email or password.");
	}
	@Test(retryAnalyzer = RetryFailedTestCases.class)
	public void productErrorValidationTest() {
		String productName = "ADIDAS ORIGINAL";
		LandingPage landingPage = new LandingPage(driver);
		ProductCatalogue productCatalogue = landingPage.loginApplication(config.getProperty("username2"),config.getProperty("password2"));
		WebElement reqProduct = productCatalogue.getProductByName(productName);
		productCatalogue.addProductToCart(reqProduct);
		CartPage cartPage = productCatalogue.goToCartPage();

		Assert.assertFalse(cartPage.verifyCartHasProduct("ZARA COAT 3"));
	}

}
