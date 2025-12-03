package page;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class demopage {
	WebDriver driver;
	
	@FindBy(id="login2")
	WebElement login;
	
	@FindBy(id="loginusername")
	WebElement username;
	
	@FindBy(id="loginpassword")
	WebElement password;
	
	@FindBy(xpath="//*[@id=\"logInModal\"]/div/div/div[3]/button[2]")
	WebElement loginbtn;
	
	@FindBy(tagName="a")
	List<WebElement> linklist;
	
	@FindBy(xpath="/html/body/div[5]/div/div[1]/div/a[4]")
	WebElement monitor;
	
	@FindBy(xpath="/html/body/div[5]/div/div[2]/div/div[1]/div/div/h4/a")
	WebElement applemonitor;
	
	@FindBy(xpath="/html/body/div[5]/div/div[2]/div[2]/div/a")
	WebElement cartbtn;
	
	@FindBy(id="cartur")
	WebElement cartmenu;
	
	@FindBy(xpath="/html/body/div[6]/div/div[2]/button")
	WebElement placeorder;
	
	@FindBy(id="name")
	WebElement name;
	
	@FindBy(id="country")
	WebElement country;
	
	@FindBy(id="city")
	WebElement city;
	
	@FindBy(id="card")
	WebElement card;
	
	@FindBy(id="month")
	WebElement month;
	
	@FindBy(id="year")
	WebElement year;
	
	@FindBy(xpath="/html/body/div[3]/div/div/div[3]/button[2]")
	WebElement puchasebtn;
	
	@FindBy(xpath="/html/body/div[10]")
	WebElement screen;
	
	@FindBy(xpath="/html/body/div[10]/div[7]/div/button")
	WebElement okbtn;
	
	@FindBy(xpath="//*[@id=\"navbarExample\"]/ul/li[3]/a")
	WebElement aboutus;
	
	@FindBy(xpath="/html/body/div[4]/div/div/div[3]/button")
	WebElement closebtn;
	
	@FindBy(id="logout2")
	WebElement logout;
	public demopage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public String titleverification()
	   {
	   	return driver.getTitle();
	   }
	public void loginclick()
	{
		login.click();
	}
	public void setvalues(String uname,String pwd)
	{
		username.sendKeys(uname);
		password.sendKeys(pwd);
	}
	public void loginbtnclick()
	{
		loginbtn.click();
	}
	public String geturl()
	   {
		  return driver.getCurrentUrl(); 
	   }
	   
	public String contentVerification()
    {
    	return driver.getPageSource();
    }
	
	 public int linkcount()
	 {
	    
	   return linklist.size();
	 }
	 public void monitorclick()
	 {
		monitor.click();
		
	 }
	 public void applemonitorclick() 
	 {
		 applemonitor.click();
	 }
	 public void addtocartclick()
	 {
		cartbtn.click(); 
	 }
	 public void cartmenuclick()
	 {
		 cartmenu.click();
	 }
	 public void palceorderclick()
	 {
		 placeorder.click();
	 }
	 public void setvaluesname(String nm)
	 {
		 name.sendKeys(nm);
	 }
	 public void setvaluescountry(String cntry)
	 {
		 country.sendKeys(cntry);
	 }
	 public void setvaluescity(String cty)
	 {
		 city.sendKeys(cty);
	 }
	 public void setvaluescard(String ccard)
	 {
	    card.sendKeys(ccard);
	 }
	 public void setvaluesmonth(String mth)
	 {
	    month.sendKeys(mth);
	 }
	 public void setvaluesyear(String yr)
	 {
	    year.sendKeys(yr);
	 }
	 public void purchasebtnclick()
	 {
		 puchasebtn.click();
	 }
	 public void screenshot() throws IOException
	 {
		 File s=screen.getScreenshotAs(OutputType.FILE);
	     FileHandler.copy(s, new File("./screenshot/purchasescreenshot.png"));
	 }
	 public void okbtnclick()
	 {
		 okbtn.click();
	 }
	 public void aboutuslick()
	 {
		 aboutus.click();
			
	 }
	 public void closebtnclick()
	 {
		 closebtn.click();
	 } 
	 public void logoutclick()
	 {
        logout.click();
	 } 
}
