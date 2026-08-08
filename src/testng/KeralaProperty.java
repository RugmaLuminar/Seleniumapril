package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class KeralaProperty {
	
	
	ChromeDriver driver;
	
	@BeforeClass
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
	}

	@Parameters({"user","pass"})
	@Test
	public void test(String user,String pass)
	{
		driver.findElement(By.name("ulogin")).sendKeys(user);
		driver.findElement(By.name("upass")).sendKeys(pass);
		driver.findElement(By.id("sub_logbtn")).click();
	}
}
