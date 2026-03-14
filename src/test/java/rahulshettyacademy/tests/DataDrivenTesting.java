package rahulshettyacademy.tests;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckoutPage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;
import rahulshettyacademy.testcomponents.BaseTest;

public class DataDrivenTesting extends BaseTest{

	@Test(dataProvider = "getData", groups = "DDT")
	public void SubmitOrderDDTTest(String email, String password, String productName) {

		LandingPage landingPage = new LandingPage(driver);
		ProductCatalogue productCatalogue = landingPage.loginApplication(email, password);
		WebElement reqProduct = productCatalogue.getProductByName(productName);
		productCatalogue.addProductToCart(reqProduct);
		CartPage cartPage = productCatalogue.goToCartPage();

		Assert.assertTrue(cartPage.verifyCartHasProduct(productName));
		CheckoutPage checkoutPage = cartPage.goTOCheckout();
		checkoutPage.selectCountry("india");
		ConfirmationPage confirmationPage = checkoutPage.placeOrder();
		Assert.assertTrue(confirmationPage.getConfirmationMessage().equalsIgnoreCase("THANKYOU FOR THE ORDER."));

	}

	@Test(dataProvider = "getDataHashMap", groups = "DDTHashMap")
	public void SubmitOrderDDTTest2(HashMap<String, String> input) {

		LandingPage landingPage = new LandingPage(driver);
		ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));
		WebElement reqProduct = productCatalogue.getProductByName(input.get("productName"));
		productCatalogue.addProductToCart(reqProduct);
		CartPage cartPage = productCatalogue.goToCartPage();

		Assert.assertTrue(cartPage.verifyCartHasProduct(input.get("productName")));
		CheckoutPage checkoutPage = cartPage.goTOCheckout();
		checkoutPage.selectCountry("india");
		ConfirmationPage confirmationPage = checkoutPage.placeOrder();
		Assert.assertTrue(confirmationPage.getConfirmationMessage().equalsIgnoreCase("THANKYOU FOR THE ORDER."));

	}
	@Test(dataProvider = "getDataJson", groups = "DDTJson")
	public void SubmitOrderDDTTest3(HashMap<String, String> input) {

		LandingPage landingPage = new LandingPage(driver);
		ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));
		WebElement reqProduct = productCatalogue.getProductByName(input.get("productName"));
		productCatalogue.addProductToCart(reqProduct);
		CartPage cartPage = productCatalogue.goToCartPage();

		Assert.assertTrue(cartPage.verifyCartHasProduct(input.get("productName")));
		CheckoutPage checkoutPage = cartPage.goTOCheckout();
		checkoutPage.selectCountry("india");
		ConfirmationPage confirmationPage = checkoutPage.placeOrder();
		Assert.assertTrue(confirmationPage.getConfirmationMessage().equalsIgnoreCase("THANKYOU FOR THE ORDER."));

	}

	@DataProvider
	public Object[][] getData() {
		return new Object[][] { { "userunknown@gmail.com", "UserUnknown369", "ZARA COAT 3" },
				{ "mchiranjeevi@gmail.com", "MChiranjeevi123", "ADIDAS ORIGINAL" } };
	}

	@DataProvider
	public Object[][] getDataHashMap() {
		HashMap<String, String> map1 = new HashMap<String, String>();
		map1.put("email", "userunknown@gmail.com");
		map1.put("password", "UserUnknown369");
		map1.put("productName", "ADIDAS ORIGINAL");

		HashMap<String, String> map2 = new HashMap<String, String>();
		map2.put("email", "mchiranjeevi@gmail.com");
		map2.put("password", "MChiranjeevi123");
		map2.put("productName", "ZARA COAT 3");

		return new Object[][] { { map1 }, { map2 } };
		
	}
	@DataProvider
	public Object[][] getDataJson() throws IOException
	{
	    List<HashMap<String,String>> data =
	    		getJsonDataToMap(System.getProperty("user.dir")+"//src//main//java//rahulshettyacademy//resources//TestData.json");

	    return new Object[][] {{data.get(0)}, {data.get(1)}};
	}
	
	public  List<HashMap<String,String>> getJsonDataToMap(String filePath) throws IOException
	{
	    // read json file to string
	    String jsonContent = new String(Files.readAllBytes(Paths.get(filePath)));

	    ObjectMapper mapper = new ObjectMapper();

	    List<HashMap<String,String>> data =
	            mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>(){});

	    return data;
	}


}
