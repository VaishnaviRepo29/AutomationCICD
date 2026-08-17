package rahulshettyacademy.pageObjects;


import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponents;

public class OrderPage extends AbstractComponents {
	
	
	WebDriver driver;
	
	@FindBy(css= "tr td:nth-child(3)")
	List <WebElement> productNames;
	
	
	public OrderPage(WebDriver driver)
	{
		//Constructor -> Executed first used for initialization code 
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public Boolean verifyOrdersDisplayed(String productName)
	{
		Boolean match =productNames.stream().anyMatch(product->product.getText().equalsIgnoreCase(productName));
	    return match;
   
	}
}
