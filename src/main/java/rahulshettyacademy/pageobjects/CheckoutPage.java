package rahulshettyacademy.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.utilities.AbstractComponent;

public class CheckoutPage extends AbstractComponent {
	WebDriver driver;
	@FindBy(css = "input[placeholder='Select Country']")
	WebElement selectCountry;

	@FindBy(css = ".btnn.action__submit.ng-star-inserted")
	WebElement placeOrder;

	By country = By.xpath("(//button[@type='button'])[2]");
	By countries = By.cssSelector(".ta-results");

	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void selectCountry(String countryName) {
		Actions a = new Actions(driver);
		a.sendKeys(selectCountry, countryName).build().perform();
		waitForElementToAppear(countries);
		driver.findElement(country).click();
	}
	
	public ConfirmationPage placeOrder() {
		placeOrder.click();
		return new ConfirmationPage(driver);
	}
	
}
