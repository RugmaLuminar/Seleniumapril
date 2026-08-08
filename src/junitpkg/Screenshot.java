package junitpkg;

import java.io.File;
import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshot {
	
	
	
ChromeDriver driver;
	
	@BeforeEach
	public void setUp()
	{
		 driver=new ChromeDriver();
		driver.get("file:///E:/Rugma/selenium%20notes/alert.html");
	}
	@Test
	public void test() throws Exception
	{
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src, new File("E://error.png"));
		
		WebElement button=driver.findElement(By.xpath("/html/body/input[1]"));	
		File scr=button.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(scr, new File("./Screenshot//buttonscrnsht.png"));
		
	}

}
