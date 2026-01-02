package rahulshettyacademy.ExtentReports;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.github.bonigarcia.wdm.WebDriverManager;



public class ExtentReportDemo {
	
	ExtentReports ext;
	@BeforeTest
	public void reportconfig() {
		String path= System.getProperty("user.dir")+ "\\Reports\\index.html";
		ExtentSparkReporter reporter= new ExtentSparkReporter(path);
		reporter.config().setDocumentTitle("Test Results");
		reporter.config().setReportName("Web Automation report results");
		
		ext= new ExtentReports();
		ext.attachReporter(reporter);
		ext.setSystemInfo("Tester", "Greeshma");
	}
	
	@Test 
	public void intialDemo() {
		ext.createTest("Intilize Demo");
		WebDriverManager.chromedriver().setup();
		WebDriver driver= new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/");
		System.out.println(driver.getTitle());
		ext.flush();
		
	}
	
}
