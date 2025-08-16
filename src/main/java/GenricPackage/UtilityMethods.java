package GenricPackage;

import java.io.File;
import java.util.logging.FileHandler;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class UtilityMethods  {
	
	public void getPageScreenshot(WebDriver driver) {
		
		
	TakesScreenshot tc=(TakesScreenshot) driver;
	
	File Temp =tc.getScreenshotAs(OutputType.FILE);
	
	File perm =new File("./Screenshots.png");
	
	try {
		FileUtils.copyDirectory(Temp, perm);
		
	} catch (Exception e) {

	
	}
}

}
