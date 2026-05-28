package rahulshettyacademy.Tests;

import java.io.IOException;
import java.util.List;
import rahulshettyacademy.TestComponents.Retry;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import org.testng.Assert;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.ProductCatalouge;

public class ErrorValidationsTest extends BaseTest{

	@Test(groups= {"ErrorHandlings"}, retryAnalyzer=Retry.class)
	public void LoginErrorValidation() throws IOException, InterruptedException
	{
		//String productName = "ZARA COAT 3";
		//ProductCatalouge productCatalouge = 
		landingPage.loginApplication("arad@gmail.com", "Ara vind@107");
		Assert.assertEquals("Incorrect email  password.", landingPage.getErrorMessage());

	}
	@Test
	public void ProductErrorValidation() throws IOException, InterruptedException
	{
		String productName = "ZARA COAT 3";
		ProductCatalouge productCatalouge = landingPage.loginApplication("aravind@gmail.com", "Aravind@107");
		List<WebElement> products = productCatalouge.getProductList();
		System.out.println(products+"**  **");
		productCatalouge.addProductTOCart(productName);
		CartPage cartpage = productCatalouge.goToCartPage();
		Boolean match = cartpage.verifyProductDisplay("ZARA COAT 33");	
		Assert.assertFalse(match);
		
	
	}

}
