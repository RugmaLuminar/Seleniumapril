package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Assertion {
	
	WebDriver driver;
	
	@BeforeClass
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/");
	}
	
	@Test
	public void titleVerification()
	{
		String actualtitle=driver.getTitle();
		String exptitle="KeralaProperty";
         Assert.assertEquals(actualtitle, exptitle);
		System.out.println("hello");
		
		
		
	}
	
	@Test
	public void buttonenable()
	{
		boolean buttonenable=driver.findElement(By.id("salesearch")).isEnabled();
		Assert.assertTrue(buttonenable,"button is disabled");
	}

}
