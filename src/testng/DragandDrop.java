package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class DragandDrop {
	
WebDriver driver;
	
	@BeforeClass
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://www.globalsqa.com/demo-site/draganddrop/");
		driver.manage().window().maximize();
	
	}
	
	@Test
	public void test() throws Exception
	{
		Thread.sleep(2000);
		//driver.findElement(By.xpath("//*[@id=\"Accepted Elements\"]")).click();
		WebElement source=driver.findElement(By.xpath("//*[@id=\"credit2\"]"));
		WebElement dest=driver.findElement(By.xpath("//*[@id=\"droppable\"]"));
		Actions act=new Actions(driver);
		//act.dragAndDrop(source, dest).perform();
			
	}

}
