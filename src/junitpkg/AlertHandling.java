package junitpkg;

import java.time.Duration;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AlertHandling {
	
	
ChromeDriver driver;
	
	@BeforeEach
	public void setUp()
	{
		 driver=new ChromeDriver();
		driver.get("file:///E:/Rugma/selenium%20notes/alert.html");
	}
	@Test
	public void test()
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		driver.findElement(By.xpath("//*[@value='Display alert box']")).click();
		Alert alert= wait.until(ExpectedConditions.alertIsPresent());
		//Alert a=driver.switchTo().alert();
		String alerttext=alert.getText();
		alert.accept();
		System.out.println("alert text="+alerttext);
		//a.dismiss(); //to cancel alert
		//a.sendKeys("abc"); -to enter values in alert
		driver.findElement(By.xpath("//*[@name='fname']")).sendKeys("abc");
		driver.findElement(By.xpath("//*[@name='lastname']")).sendKeys("av");
		
		
	}
	
	
	
	

}
