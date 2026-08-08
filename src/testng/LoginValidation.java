package testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginValidation {
	
	WebDriver driver;
	
	@BeforeClass
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void loginTest()
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		driver.findElement(By.id("ulogin")).sendKeys("rugma8@gmail.com");
		driver.findElement(By.xpath("//*[@id=\"upass\"]")).sendKeys("123456");
		driver.findElement(By.xpath("//*[@id=\"sub_logbtn\"]")).click();
		String expurl="https://keralaproperty.in/member/myhome/";
		wait.until(ExpectedConditions.urlToBe(expurl));
		
	}
	
	
	
	
	
	
	

}
