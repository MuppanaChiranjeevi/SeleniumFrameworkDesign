package rahulshettyacademy.stepdefinitions;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckoutPage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;
import rahulshettyacademy.testcomponents.BaseTest;

public class StepDefinitions extends BaseTest {

	LandingPage landingPage;
	ProductCatalogue productCatalogue;
	ConfirmationPage confirmationPage;

	@Given("Landed on Ecommerce login page")
	@Given("Open login page")
	public void landed_on_login_page() {
		landingPage = launchApplication();

	}

	@Given("^Logged in with username (.+) and password (.+)$")
	public void login(String username, String password) {
		productCatalogue = landingPage.loginApplication(username,password);
	}
	
	@When("add product {string} to cart")
	public void addProductToCart(String productName) {
		WebElement reqProduct = productCatalogue.getProductByName(productName);
		productCatalogue.addProductToCart(reqProduct);
	}
	
	@And("checkout product {string} and submit the order")
	public void checkout_submitOrder(String productName) {
		CartPage cartPage = productCatalogue.goToCartPage();

		Assert.assertTrue(cartPage.verifyCartHasProduct(productName));
		CheckoutPage checkoutPage = cartPage.goTOCheckout();
		checkoutPage.selectCountry("india");
		confirmationPage = checkoutPage.placeOrder();
		
	}
	
	@Then("{string} message is displayed on confirmation page")
	public void verify_confirmation_message(String expectedmsg) {
		Assert.assertEquals(confirmationPage.getConfirmationMessage().trim(), expectedmsg);
		driver.quit();

	}
	@When("Attempt login with invalid credentials {string} and {string}")
	public void login_invalid(String username, String password) {
		landingPage.loginApplication(username,password);
	}
	@Then("Verify error message {string} is displayed")
	public void verify_error_message(String expectedMessage) {
		Assert.assertEquals(landingPage.getErrorMsg(), "Incorrect email or password.");
		driver.quit();
	}

}
