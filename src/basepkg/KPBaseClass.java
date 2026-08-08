package basepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import pagepkg.KPLoginPage;

public class KPBaseClass {
	
	
	public static WebDriver driver;
	public KPLoginPage lp;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
	}
	
	@BeforeMethod
	public void mthd()
	{
		 lp=new KPLoginPage(driver);
	}
	
	
	
	

}
