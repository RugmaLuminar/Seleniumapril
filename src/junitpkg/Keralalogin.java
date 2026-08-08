package junitpkg;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Keralalogin {
	
	ChromeDriver driver;
	
	@BeforeEach
	public void setUp()
	{
		 driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
	}
	
	@Test
	public void login() throws InterruptedException
	{
		Thread.sleep(2000);
		driver.findElement(By.id("ulogin")).sendKeys("rugma@gmail.com");
		
		driver.findElement(By.name("upass")).sendKeys("123456");
		driver.findElement(By.id("sub_logbtn")).click();
	}
	
	
	
	
	

}
