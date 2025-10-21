package tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pageObjects.CartPage;
import pageObjects.CheckoutPage;
import pageObjects.ConfirmationPage;
import pageObjects.OrderPage;
import pageObjects.ProductCatalogue;
import testComponents.BaseTest;

public class SubmitOrderTest extends BaseTest {
	
	String productName="ZARA COAT 3";
	@Test(dataProvider="getData", groups= {"purchase"})
	public void submitOrder(HashMap<String,String> input) throws IOException, InterruptedException {
		
		ProductCatalogue productCatalogue =landingPage.loginApplication(input.get("email"), input.get("password"));
		List<WebElement> products =productCatalogue.getProducts();
		productCatalogue.addProductToCart(input.get("productName"));
		Thread.sleep(3000);
		CartPage cartPage =productCatalogue.goToCartPage();
		boolean match =cartPage.verifyProductDisplay(input.get("productName"));
		Assert.assertTrue(match);
		CheckoutPage cp =cartPage.goToCheckout();
		cp.selectCountry("India");
		ConfirmationPage conp =cp.submitOrder();
		String confirmMessage = conp.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
		System.out.println(confirmMessage);
		
	}
	
	@Test(dependsOnMethods= {"submitOrder"})
	public void orderHistoryTest() 
	{
		ProductCatalogue productCatalogue =landingPage.loginApplication("dhananjay1.more@gmail.com", "India@2025");
		OrderPage orderPage =productCatalogue.goToOrderPage();
		Assert.assertTrue(orderPage.verifyOrderDisplay(productName));
	}
	
	@DataProvider
	public Object[][] getData() throws IOException 
	{
		List<HashMap<String, String>> data =getJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\data\\PurchaseOrder.json");
		return new Object[][] {{data.get(0)},{data.get(1)}};
	}
	
	/*@DataProvider
	public Object[][] getData() 
	{
		return new Object[][] { {"dhananjay1.more@gmail.com","India@2025","ZARA COAT 3"},{"dhananjay1.more@gmail.com","India@2025","ADIDAS ORIGINAL"} };
	}*/
	
	/*@DataProvider
	public Object[][] getData() 
	{
		HashMap<String, String> map= new HashMap<String, String>();
		map.put("email", "dhananjay1.more@gmail.com");
		map.put("password", "India@2025");
		map.put("productName", "ZARA COAT 3");
		
		HashMap<String, String> map1= new HashMap<String, String>();
		map1.put("email", "dhananjay1.more@gmail.com");
		map1.put("password", "India@2025");
		map1.put("productName", "ADIDAS ORIGINAL");
		
		return new Object[][] {{map},{map1}};
	}*/
	


}
