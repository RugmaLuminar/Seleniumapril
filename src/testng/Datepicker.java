package testng;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datepicker {
	WebDriver driver;
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Datepicker.html");
		
	}
	
	@Test
	public void test()
	{
		
		
		driver.findElement(By.xpath("//*[@id=\"datepicker1\"]")).click();
		while(true)
		{
		String monthtext=driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div")).getText();
		String exptext="September 2026";
		if(monthtext.equals(exptext))
		{
			System.out.println(monthtext);
			break;
		}
		else
		{
			driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[2]")).click();
		}
		}
		
		
	List<WebElement> datelist=	driver.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr/td/a"));
		
	for(WebElement datelement:datelist)
	{
		String date=datelement.getText();
		if(date.equals("20"))
		{
			datelement.click();
			break;
		}
	}
	
	
	}

}
