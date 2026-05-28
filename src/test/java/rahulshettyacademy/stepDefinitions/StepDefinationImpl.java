package rahulshettyacademy.stepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckoutPage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.ProductCatalouge;

public class StepDefinationImpl extends BaseTest {
	public LandingPage landingpage;
	public ProductCatalouge productCatalouge;
	public ConfirmationPage confirmationPage;
	@Given ("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_page() throws IOException
	{
		landingPage = launchApplication();
		
	}
	
	@Given ("^Logged in with username (.+) and password (.+)$")
	public void logged_in_with_username_and_password(String username,String password)
	{
		productCatalouge = landingPage.loginApplication(username, password);
	}
	@When ("^I add product (.+) to Cart$")
	public void I_add_product_to_cart(String productName) throws InterruptedException
	{
		List<WebElement> products = productCatalouge.getProductList();
		productCatalouge.addProductTOCart(productName);
	}
	@When ("^Checkout (.+) and submit the order$")
	public void checkout_submit_the_order(String productName)
	{
		CartPage cartpage = productCatalouge.goToCartPage();
		Boolean match = cartpage.verifyProductDisplay(productName);		
		Assert.assertTrue(match);
		CheckoutPage checkoutPage = cartpage.goToCheckout();
		checkoutPage.slectCountry("india");
		confirmationPage = checkoutPage.submitOrder();
	}
	
	@Then("{string} message is displayed on ConfirmationPage")
	public void message_is_displayed_on_ConfirmationPage(String string)
	{
		String confirmMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase(string));
		driver.close();

	}
	@Then("{string} message is displayed")
	public void message_is_displayed(String string)
	{
		Assert.assertEquals(string, landingPage.getErrorMessage());
		driver.close();

	}

}
