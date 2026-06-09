package factory;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
public class DriverFactory {

	public static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();
	
	
	
	public WebDriver initDriver() {
		
		WebDriverManager.chromedriver().setup();
		tlDriver.set(new ChromeDriver());
		
		getDriver().manage().window().maximize();
		getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		return getDriver();
	}
	
	public static synchronized WebDriver getDriver() {
		return tlDriver.get();
	}

	
}
