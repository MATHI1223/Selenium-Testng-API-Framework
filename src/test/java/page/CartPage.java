package page;

import org.openqa.selenium.By;

import factory.DriverFactory;

public class CartPage {

	By productName = By.className("inventory_item_name");
	
	public String getProductName() {
		
		return DriverFactory.getDriver().findElement(productName).getText();
	}
}
