package TestScripts;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ProductTest {

	public WebDriver driver;
	public static ExtentReports extent;
	public static ExtentTest test;
	
	@BeforeSuite
	public void initReport() {
		
		ExtentSparkReporter reporter=new ExtentSparkReporter("test-output/tricentReports1.html");
		extent=new ExtentReports();
		extent.attachReporter(reporter);
	}
	
	@BeforeClass
	public void setup() {
		
		driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.get("https://demowebshop.tricentis.com/");
		
		
		
	}
	
	@Test(dataProvider = "loginData")
	public void ProductLoginTest(String user, String pwd, String exp) {
		
		extent.createTest("Login Test");
		
		driver.findElement(By.xpath("//a[.='Log in']")).click();
		
		WebElement txt_email=driver.findElement(By.xpath("//input[@id='Email']"));
		
		txt_email.clear();
		txt_email.sendKeys(user);
		
		WebElement txt_pass=driver.findElement(By.xpath("//input[@id='Password']"));
		txt_pass.clear();
		txt_pass.sendKeys(pwd);
		
		driver.findElement(By.cssSelector("input.login-button")).click();
		
		String exp_title=driver.getTitle();
		String act_title="Tricentis Demo Web Shop";
		if (exp.equals("valid")) {
			if (exp_title.contains(act_title)) {
				Assert.assertTrue(true);
			}
			
			else {
				
				Assert.assertTrue(false);
			}
			
		} else if (exp.equals("Invalid")){
			Assert.assertTrue(false)
;
		}
		
		test.pass("Login2  SucessFul");
		
		
		
		
		
	}
	@DataProvider(name="loginData")
	public String[][]getData() throws IOException
	{
		
		String path=".\\datafiles\\loginData.xlsx";
		
		XLUtility xlutil=new XLUtility(path);
		
		int TotalRow=xlutil.getRowcount("sheet1");
		int TotalCol=xlutil.getCellcount("sheet1", 1);
		String loginData[][]=new String[TotalRow][TotalCol];
		
		for (int i = 1; i <= TotalRow; i++) {
			
			for (int j = 0; j < TotalCol; j++) {
				
				loginData[i-1][j]=xlutil.getCellData("sheet1", i, j);
				
			}
		}
		
	
		return loginData;
	}	
	@AfterClass
	public void teardown() {
		
		driver.quit();
		
	}
	
	@AfterSuite
	public void flushReports() {
		
		extent.flush();
		
	}
	
	
	
	
	
}
