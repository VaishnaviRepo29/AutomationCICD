package rahulshettyacademy.tests;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageObjects.CartPage;
import rahulshettyacademy.pageObjects.CheckOutPage;
import rahulshettyacademy.pageObjects.ConfirmationPage;
import rahulshettyacademy.pageObjects.LandingPage;
import rahulshettyacademy.pageObjects.OrderPage;
import rahulshettyacademy.pageObjects.ProductCatalogue;

public class SubmitOrderTest extends BaseTest{
	

    @Test(dataProvider = "getData",groups = {"Purchase"})
    public void submitOrder(HashMap<String,String> input) throws IOException
    {
		
		
		String countryName = "India";
	
		//System.setProperty("webdriver.chrome.driver", "C:\\Users\\Vaishnavi\\Downloads\\chrome-win64 (2).exe");	
		ProductCatalogue productCatalogue =landingPage.loginApplication(input.get("email"),input.get("password"));
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(input.get("product"));
		CartPage cartPage = productCatalogue.goToCartPage();
		Boolean match = cartPage.verifyProductsDisplayed(input.get("product"));
		
		Assert.assertTrue(match);
		CheckOutPage checkOutPage = cartPage.goTocheckOut();
		checkOutPage.selectCountry(countryName);
		ConfirmationPage confirmationPage = checkOutPage.submitOrder();
		String message = confirmationPage.getconfirmationMessage();
		Assert.assertTrue(message.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		
		
	}
    
    @Test(dependsOnMethods = {"submitOrder"})
    public void OrderHistoryTest(String productName)
    {
    	
    	ProductCatalogue productCatalogue =landingPage.loginApplication("testuser29@yopmail.com", "TestUser123");
    	OrderPage orderPage =productCatalogue.goToOrdersPage();
    	Boolean match = orderPage.verifyOrdersDisplayed(productName);
    	Assert.assertTrue(match);
    	
    }
    
    @DataProvider
    public Object[][] getData() throws IOException
    {
    	
    	/* 
    	 HashMap<String, String> map = new HashMap<String,String>();
    	
    	map.put("email","testuser29@yopmail.com");
    	map.put("password", "TestUser123");
    	map.put("product", "Adidas Original");
    	
    	HashMap<String, String> map1 = new HashMap<String,String>();
    	map1.put("email","testuser29@yopmail.com");
    	map1.put("password", "TestUser123");
    	map1.put("product", "ZARA COAT 3");
    	 */
    	
    	List<HashMap<String,String>> data = getJsonDataToMap("C:\\Users\\Vaishnavi\\Automation Eclipse Selinium with Java\\SeleniumFrameworkExample\\src\\test\\java\\rahulshettyacademy\\Data\\PurchaseOrder.json");
    	return new Object[] [] {{data.get(0)},{data.get(1)}};
    	
    }
    
  
    

}
