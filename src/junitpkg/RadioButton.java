package junitpkg;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButton {
	
ChromeDriver driver;
	
	@BeforeEach
	public void setUp()
	{
		 driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	
	@Test
	public void radioButton()
	{
		WebElement radio=driver.findElement(By.xpath("//*[@value='m']"));
		boolean r=radio.isSelected();
		if(r)
		{
			System.out.println("male radio button is selected");
		}
		else {
			System.out.println("not selected");
			
		}
	}
	
	
	
	
	@Test
	public void logo()
	{
		WebElement logo=driver.findElement(By.xpath("//*[@title='Rediffmail']"));
		boolean l=logo.isDisplayed();
		if(l)
		{
			System.out.println("logo is displayed");
		}
		else {
			System.out.println("not displayed");
			
		}
	}

	@Test
	public void buttonEnable()
	{
		boolean b=driver.findElement(By.xpath("//*[@id='Register']")).isEnabled();
		if(b)
		{
			System.out.println("button is enabled");
		}
		else {
			System.out.println("button is not enabled");
			
		}
	}
	
	
	
}
