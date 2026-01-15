package com.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.BeforeMethod;

import com.pages.LandingPage;
import com.utilities.ReadConfig;

public class BaseClass {
	public static WebDriver driver;
	public LandingPage lp;
	@BeforeMethod
    public void setUp() throws Exception 
    {
		
			String brname=ReadConfig.readconfig("browser").trim();
		
			if(brname.equalsIgnoreCase("chrome")) {
				 driver= new ChromeDriver ();
			}else if (brname.equalsIgnoreCase("firefox")) 
			{
			      driver= new FirefoxDriver	();
			}else if (brname.equalsIgnoreCase("ie"))
			{
				driver= new InternetExplorerDriver ();
			}else if (brname.equalsIgnoreCase("safari"))
			{
				driver= new SafariDriver ();
			}
			else
			{
				System.out.println("invalid browser !!!!!!!");
			}
			   String URL=ReadConfig.readconfig("url") ;
			   driver.get(URL);
			
			    lp= new LandingPage (driver);
    }
	@BeforeMethod
	void teardown ()
	{
		driver.quit () ;
	}
}
