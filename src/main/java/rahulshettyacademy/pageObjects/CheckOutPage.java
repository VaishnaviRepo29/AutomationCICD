package rahulshettyacademy.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import rahulshettyacademy.AbstractComponents.AbstractComponents;

public class CheckOutPage extends AbstractComponents {
	
	WebDriver driver;
	
	@FindBy(css= "input[placeholder='Select Country']")
	WebElement country;
    
    @FindBy(css= ".btnn.action__submit.ng-star-inserted")
    WebElement submit;
    
    @FindBy(xpath= "(//button[contains(@class,'ta-item')])[2]")
    WebElement selectCountry;
    
    By results = By.cssSelector(".ta-results");
    By checkOutSubmit = By.cssSelector(".action__submit");
	
	public CheckOutPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	
	}
	
	public void selectCountry(String countryName)
	{
		//waitForElementToAppear(checkOutSubmit);
		Actions a = new Actions(driver);
		a.sendKeys(country, countryName).build().perform();
		waitForElementToAppear(By.cssSelector(".ta-results"));
		selectCountry.click();
		
	}
	
	public  ConfirmationPage submitOrder()
	{
		Actions a = new Actions(driver);
		waitForElementToAppear(By.cssSelector(".btnn.action__submit.ng-star-inserted"));
		a.moveToElement(submit).click().build().perform();
		//submit.click();
		ConfirmationPage confirmPage =new ConfirmationPage(driver);
		return confirmPage;
	    
	}
	
	
	
	
	

}
