package base;

import org.testng.annotations.AfterMethod; 
import org.testng.annotations.BeforeMethod;

import factory.DriverFactory;
import utils.ConfigReader;

public class BaseTest {
	
	DriverFactory df;
	
	ConfigReader cr;
	
	@BeforeMethod
	
	public void setup() {
		
		df = new DriverFactory();
		cr= new ConfigReader();
		
		df.initDriver();
		
		DriverFactory.getDriver().get(cr.getProperty("url"));
		
	}
	
	@AfterMethod
	
	public void tearDown() {
		
		DriverFactory.getDriver().quit();
	}

}
