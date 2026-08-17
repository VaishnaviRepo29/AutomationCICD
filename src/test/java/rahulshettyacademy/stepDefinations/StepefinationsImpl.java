package rahulshettyacademy.stepDefinations;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import rahulsheetyacademy.pageObjects.LandingPage;
import rahulsheetyacademy.pageObjects.ProductCatologue;
import rahulshettyacacdemy.TestComponenets.BaseTest;
import rahulshettyacademy.pageObjects.CartPage;
import rahulshettyacademy.pageObjects.CheckOutPage;
import rahulshettyacademy.pageObjects.ConfirmationPage;


public class StepefinationsImpl extends BaseTest {
	
	public LandingPage landingPage;
	public ProductCatologue productCatalogue;
	public ConfirmationPage confirmationPage;
	
	@Given("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page() throws IOException
	{
		landingPage = launchApplication();
		
	}
	
	@Given("^Logged in with username (.+) and password (.+)$")
	public void logged_in_username_and_password(String username, String password)
	{
		productCatalogue =landingPage.loginApplication(username,password);
		
	}
	
	@When("^I add the product (.+) to Cart$")
	public void I_add_product_to_Cart(String productName)
	{
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
	}
	
   @When("^CheckOut (.+) and submit the order$")
   public void CheckOut_and_submit_the_order(String productName) 
   {
	   CartPage cartPage = productCatalogue.goToCartPage();
		Boolean match = cartPage.verifyProductsDisplayed(productName);
		
		Assert.assertTrue(match);
		CheckOutPage checkOutPage = cartPage.goTocheckOut();
		checkOutPage.selectCountry("india");
		confirmationPage = checkOutPage.submitOrder();
   }
   
   @Then("{string} message is displayed on confirmation page")
   public void message_is_displayed_on_confirmation_page(String string)
   {
	   String message = confirmationPage.getconfirmationMessage();
	   Assert.assertTrue(message.equalsIgnoreCase(string));
   }
}
