package page;

import org.openqa.selenium.By;

import factory.DriverFactory;

public class LoginPage {
	
	By username = By.id("user-name");
	By password = By.id("password");
	By loginBtn = By.id("login-button");
	
	public void login(String user, String pass) {
		
		DriverFactory.getDriver().findElement(username).sendKeys(user);;
		
		DriverFactory.getDriver().findElement(password).sendKeys(pass);
		
		DriverFactory.getDriver().findElement(loginBtn).click();
	}

}
