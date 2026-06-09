package page;

import org.openqa.selenium.By;

import factory.DriverFactory;

public class ProductPage {
	
	By cart = By.className("shopping_cart_link");

	
	public void addProduct(String productName) {
		
		String formattedProduct = productName.toLowerCase().replace(" ","-");
		
		String dynamicXpath = "//button[@id='add-to-cart-"+ formattedProduct + "']";
		
		DriverFactory.getDriver().findElement(By.xpath(dynamicXpath)).click();
		
		
	}
	
	public void openCart() {
		
		DriverFactory.getDriver().findElement(cart).click();
	}

}
