package rahulshettyacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.utilities.AbstractComponent;

public class CartPage extends AbstractComponent{
	
	WebDriver driver;
	
	@FindBy(css=".cart h3")
	List<WebElement> cartProductTitles;
	
	@FindBy(css=".totalRow button")
	WebElement checkoutButton;

	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public boolean verifyCartHasProduct(String productName) {
		return cartProductTitles.stream().anyMatch(cartProductTitle -> cartProductTitle.getText().equalsIgnoreCase(productName));
	}
	
	public CheckoutPage goTOCheckout() {
		// Zoom out to make checkout button visible before clicking
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("document.body.style.zoom='80%'");

	    waitForElementToBeClickable(checkoutButton);
		checkoutButton.click();
		return new CheckoutPage(driver);
	}

}
