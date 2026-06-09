package utils;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import factory.DriverFactory;

public class ScreenshotUtil {

	public static String Captures(String testName) {
		
		if(DriverFactory.getDriver()==null) {
			return "";
		}
		
		File src = ((TakesScreenshot)DriverFactory.getDriver()).getScreenshotAs(OutputType.FILE);
		
		String path = "screenshots/"+testName+"_"+System.currentTimeMillis()+ ".png";
		
		try {
			
			FileUtils.copyFile(src, new File(path));
			
		}catch(IOException e) {
			
			e.printStackTrace();
		}
		
		return path;
	}
}
