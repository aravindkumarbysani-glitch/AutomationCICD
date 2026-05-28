package rahulshettyacademy.Tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import junit.framework.Assert;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckoutPage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.OrderPage;
import rahulshettyacademy.pageobjects.ProductCatalouge;

public class SubmitOrderTest extends BaseTest{
	String productName = "ZARA COAT 3";

	@Test(dataProvider = "getData", groups = {"Purchase"})
	public void submitOrder(HashMap<String,String> input) throws IOException, InterruptedException
	{
		ProductCatalouge productCatalouge = landingPage.loginApplication(input.get("email"), input.get("password"));
		List<WebElement> products = productCatalouge.getProductList();
		System.out.println(products+"**  **");
		productCatalouge.addProductTOCart(input.get("product"));
		CartPage cartpage = productCatalouge.goToCartPage();
		
		
		Boolean match = cartpage.verifyProductDisplay(input.get("product"));		
		Assert.assertTrue(match);
		CheckoutPage checkoutPage = cartpage.goToCheckout();
		checkoutPage.slectCountry("india");
		ConfirmationPage confirmationPage = checkoutPage.submitOrder();
		String confirmMessage = confirmationPage.getConfirmationMessage();
		System.out.println(confirmMessage);
		Assert.assertTrue(confirmMessage.equalsIgnoreCase( "Thankyou for the order."));
	

	}

	@Test(dependsOnMethods= {"submitOrder"})
	 public void OrderHistoryCheck()
	 {
		ProductCatalouge productCatalouge = landingPage.loginApplication("aravind@gmail.com", "Aravind@107");
		OrderPage ordersPage = productCatalouge.goToOrdersPage();
		Assert.assertTrue(ordersPage.verifyOrderDisplay(productName));
	 }
	
	
	@DataProvider
	public Object getData() throws IOException
	{
		List<HashMap<String, String>> data = getJsonDataToMap(System.getProperty("user.dir")+
				"\\src\\test\\java\\rahulshettyacademy\\data\\PurchaseOrder.json");	
		
		return new Object[][] {{data.get(0)},{data.get(1)}};
	}
	
//	@DataProvider
//	public Object[][] getData()
//	{
//		return new Object[][] {{"aravind@gmail.com","Aravind@107","ZARA COAT 3"},{"akumar@gmail.com","Aravind@107","ADIDAS ORIGINAL"}};
//	}
//	HashMap<String, String> map = new HashMap<String, String>();
//	map.put("email", "aravind@gmail.com");
//	map.put("password", "Aravind@107");
//	map.put("product", "ZARA COAT 3");
//	HashMap<String, String> map1 = new HashMap<String, String>();
//	map1.put("email", "akumar@gmail.com");
//	map1.put("password", "Aravind@107");
//	map1.put("product", "ADIDAS ORIGINAL");
//	
}
