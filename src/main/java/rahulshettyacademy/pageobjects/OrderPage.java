package rahulshettyacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.utilities.AbstractComponent;

public class OrderPage extends AbstractComponent {
	WebDriver driver;
	
	@FindBy(css="tr td:nth-child(3)")
	List<WebElement> orderedProductNames;

	public OrderPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public boolean verifyOrderHasProduct(String productName) {
		// In real applications, orders can appear in any row.
	    return orderedProductNames.stream()
	        .anyMatch(product -> product.getText().equalsIgnoreCase(productName));
	}

}
