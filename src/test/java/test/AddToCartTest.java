package test;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import org.testng.Assert;

import base.BaseTest;
import listener.TestListener;
import page.CartPage;
import page.LoginPage;
import page.ProductPage;
import utils.Excelutil;

@Listeners(TestListener.class)
public class AddToCartTest extends BaseTest{

	@DataProvider(name="productData")
	
	public Object[][] getData(){
		
		return Excelutil.getTestData();
	}
	
	@Test(dataProvider = "productData")

	public void verifyAddToCart(String username, String password, String productName) {
		
		LoginPage lp = new LoginPage();
		
		ProductPage pp = new ProductPage();
		
		CartPage cp = new CartPage();
		
		lp.login(username,password);
		pp.addProduct(productName);
		pp.openCart();
		
		Assert.assertEquals(cp.getProductName(),productName);
	}

}
