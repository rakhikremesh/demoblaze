package test;

import org.openqa.selenium.Alert;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.demobase;

public class demotest extends demobase {
	
	
     @Test(priority=1)
     public void titletest()
	   {
		
		  String actualtitle=dp.titleverification();
		  Assert.assertEquals(actualtitle,"STORE");
		}
     @Test(priority=2)
	 public void logintest() throws Exception 
	 {
		
		dp.loginclick();
		Thread.sleep(2000);
		dp.setvalues("rakhimol","Rakhi@3069");
		dp.loginbtnclick();
		
	 }
	@Test(priority=3)
	public void loginvaliadtiontest() throws Exception 
	{
		Thread.sleep(2000);
        String expurl="https://www.demoblaze.com/";
        String actualurl=dp.geturl();
		if(expurl.equals(actualurl))
		{
			System.out.println("PASS");
		}
		else
		{
			System.out.println("FAIL");
		}
	}
     
     @Test(priority=4)
     public void contentVerificationTest()
     {
     	String source=dp.contentVerification();
     	Assert.assertTrue(source.contains("PRODUCT STORE"));
     }
     @Test(priority=5)
	    public void linkCountTest()
	    {
	    	int count=dp.linkcount();
	        System.out.println("LinkCount ="+count);
	  	
	    }
     @Test(priority=6)
     public void laptopclicktest() throws Exception
     {
    	 Thread.sleep(2000);
    	 dp.monitorclick();
    	 
     }
     @Test(priority=7)
     public void applemonitorclicktest() throws Exception
     {
    	 Thread.sleep(2000);
    	 dp.applemonitorclick();
    	 
     }
     @Test(priority=8)
     public void addtocartclicktest() throws Exception
     {
    	 Thread.sleep(2000);
    	 dp.addtocartclick();
    	 Thread.sleep(2000);
    	 Alert a=driver.switchTo().alert();
  	     //String alerttext=a.getText();
  	     a.accept();
     }
     @Test(priority=9)
     public void cartmenuclicktest() throws Exception
     {
    	 Thread.sleep(2000);
    	 dp.cartmenuclick();
    	 
     }
     @Test(priority=10)
     public void placeordertest() throws Exception
     {
    	 Thread.sleep(2000);
    	 dp.palceorderclick();
    	 
     }
     @Test(priority=11)
     public void nametest() throws Exception
     {
    	 Thread.sleep(2000);
    	 dp.setvaluesname("Rakhi");
     }
     @Test(priority=12)
     public void countrytest()
     {
    	 dp.setvaluescountry("India");
     }
     @Test(priority=13)
     public void citytest()
     {
       dp.setvaluescity("Kottayam");
     }
     @Test(priority=14)
     public void cardtest()
     {
       dp.setvaluescard("3141592653589793");
     }
     @Test(priority=15)
     public void monthtest()
     {
       dp.setvaluesmonth("11");
     }
     @Test(priority=16)
     public void yeartest()
     {
       dp.setvaluesyear("2026");
     }
     @Test(priority=17)
     public void purchasebtntest()
     {
       dp.purchasebtnclick();
     }
     @Test(priority=18)
     public void screenshottest() throws Exception
     {
       Thread.sleep(2000);
       dp.screenshot();
     }
     @Test(priority=19)
     public void okbtntest()
     {
       dp.okbtnclick();
     }
     @Test(priority=20)
     public void aboutustest() throws Exception
     {
       Thread.sleep(2000); 
       dp.aboutuslick();
     }
     @Test(priority=21)
     public void closebtntest() throws Exception
     {
       Thread.sleep(2000); 
       dp.closebtnclick();
     }
     @Test(priority=21)
     public void logouttest()
     {
        
       dp.logoutclick();
     }
}
