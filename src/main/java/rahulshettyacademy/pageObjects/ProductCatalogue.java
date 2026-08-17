package rahulshettyacademy.pageObjects;


import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponents;

public class ProductCatalogue extends AbstractComponents {
	
	
	WebDriver driver;
	
	public ProductCatalogue(WebDriver driver)
	{
		//Constructor -> Executed first used for initialization code 
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	//Page Factory 
	
	@FindBy(css= ".mb-3")
	List<WebElement> products;
	
	@FindBy(css= ".ng-animating")
	WebElement spinner;
	
	By productsBy = By.cssSelector(".mb-3");
	By addToCart = By.cssSelector(".card-body button:last-of-type");
	By toastMessage = By.cssSelector(".ng-animating");
    
	public List<WebElement> getProductList()
	{
		waitForElementToAppear(productsBy);
		return products;
	}
	
	public WebElement getProductName(String productName) 
	{
		
		WebElement prod = getProductList().stream().filter(product->product.findElement(By.cssSelector("b")).getText().equalsIgnoreCase(productName)).findFirst().orElseGet(null);
		return prod;
	}
	
   public void addProductToCart(String productName)
   {
	   WebElement prod = getProductName(productName);
	   prod.findElement(addToCart).click();
	   waitForElementToAppear(toastMessage);
	   waitForElementToDisappear(spinner);
   }
   
   
}
