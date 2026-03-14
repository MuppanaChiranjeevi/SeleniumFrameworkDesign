package rahulshettyacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import rahulshettyacademy.utilities.AbstractComponent;


public class ProductCatalogue extends AbstractComponent {
	WebDriver driver;
	// Locator for all product cards
	By productsBy = By.cssSelector(".mb-3");
	By addToCartButton = By.cssSelector(".card-body button:last-of-type");
	By toastContainer = By.id("toast-container");

	public ProductCatalogue(WebDriver driver) {
		super(driver);
		this.driver = driver;

	}
	

	public List<WebElement> getProductList() {
		waitForElementsToAppear(productsBy);
		return driver.findElements(productsBy);
	}


	public WebElement getProductByName(String productName) {
		return getProductList().stream()
				.filter(product -> product.findElement(By.cssSelector("b")).getText().equalsIgnoreCase(productName))
				.findFirst().orElse(null);
	}

	public void addProductToCart(WebElement reqProduct) {
		reqProduct.findElement(addToCartButton).click();
		waitForElementToAppear(toastContainer);
		waitForElementToDisappear(toastContainer);
		
	}
	
	
}
