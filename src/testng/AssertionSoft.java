package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public  class AssertionSoft {

ChromeDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://www.ebay.com");
	}
	
	
	@Test
	public void test()
	{

		SoftAssert soft=new SoftAssert();
	
    	String buttontext=driver.findElement(By.xpath("//*[@id=\"gh-search-btn\"]")).getText();
    	String buttontextexp="Search1";
    	soft.assertEquals(buttontext, buttontextexp,"text mismatch");
    		
    	
		boolean button =driver.findElement(By.xpath("//*[@id=\"gh-search-btn\"]")).isEnabled();
		soft.assertTrue(button,"Button is not enabled");
		System.out.println("button is enabled");
      
		soft.assertAll();
	}

}
