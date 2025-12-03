package base;

import java.lang.reflect.Method;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import page.demopage;


public class demobase {
	public static ExtentSparkReporter reporter;
	public static ExtentReports extent;
	public static ExtentTest test;
	public static WebDriver driver; 
	
	public demopage dp;
	
	@BeforeTest
	public void setup()
	{
		reporter=new ExtentSparkReporter("./Reports/Report1.html");
		reporter.config().setDocumentTitle("Automationreport");//set the title of report
		reporter.config().setReportName("Functional Test");//set report name
		reporter.config().setTheme(Theme.DARK);//set theme
		extent=new ExtentReports();
		extent.attachReporter(reporter);//attach reporter to extent
		extent.setSystemInfo("Hostname", "localhost");
		extent.setSystemInfo("Os", "Windows10");
		extent.setSystemInfo("Tester Name", "Rakhi");
		extent.setSystemInfo("Browser Name", "Chrome");
		
		driver=new ChromeDriver();
		driver.get("https://www.demoblaze.com/");
		driver.manage().window().maximize();
		
	}
	
	@BeforeMethod
	public void methd(Method method)
	{
		dp=new demopage(driver);
		test=extent.createTest(method.getName());
	}
	@AfterMethod
	public void aftermthd(ITestResult result)
	{
		if(result.getStatus()==ITestResult.FAILURE)
             {
			    test.log(Status.FAIL, "Test case failed is "+result.getName());
			    test.log(Status.FAIL, "Test case failed is "+result.getThrowable()); 
             }else if(result.getStatus()==ITestResult.SKIP)
       	  {
       		  test.log(Status.SKIP, "Test case skipped is "+result.getName());
       	  }else if(result.getStatus()==ITestResult.SUCCESS)
       	  {
       		  test.log(Status.PASS, "Test case passed is "+result.getName());
       	  }
	}
    @AfterTest
    public void teardown() 
    {
    	extent.flush();
    }
}
