package rahulshettyacademy.tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.TestComponents.Retry;
import rahulshettyacademy.pageObjects.CartPage;
import rahulshettyacademy.pageObjects.ProductCatalogue;

public class ErrorValidations extends BaseTest{

    @Test(groups = {"ErrorHandling"}, retryAnalyzer= Retry.class)
    public void LoginErrorValidation() throws IOException
    {
	
		//System.setProperty("webdriver.chrome.driver", "C:\\Users\\Vaishnavi\\Downloads\\chrome-win64 (2).exe");	
		landingPage.LoginApplication("t9@yopmail.com", "TestUser123");
	    Assert.assertEquals("Incorrect email password.", landingPage.getErrorMessage());
		
		
	}
    
    @Test
    public void ProductErrorValidation() throws IOException
    {
		
		String productName = "Adidas Original";
		String countryName = "India";
	
		//System.setProperty("webdriver.chrome.driver", "C:\\Users\\Vaishnavi\\Downloads\\chrome-win64 (2).exe");	
		ProductCatalogue productCatalogue =landingPage.LoginApplication("testuser33@yopmail.com", "TestUser1234");
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		productCatalogue.goToCartPage();
		CartPage cartPage = new CartPage(driver);
		Boolean match = cartPage.verifyProductsDisplayed("Zara Coat 33");
		
		Assert.assertFalse(match);

}

}