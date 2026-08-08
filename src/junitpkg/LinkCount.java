package junitpkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkCount {
	
	ChromeDriver driver;
	
	@BeforeEach
	public void setUp()
	{
		 driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
	}

	
	@Test
	public void link()
	{
		List<WebElement> linkslist=driver.findElements(By.tagName("a"));
		System.out.println("Total no of links="+linkslist.size());
		
		for(WebElement ele:linkslist)
		{
			String link=ele.getAttribute("href");
			
			verify(link);
			
		}	
		
		
	}


	private void verify(String link) {
		
		try
		{
			URI ob=new URI(link);
			HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
			int code=con.getResponseCode();
			if(code==200)
			{
				System.out.println(link+"---------------------successful");
			}
			else if(code==404)
			{
				System.out.println(link+"------------broken link");
			}
			else
			{
				System.out.println(link+"---"+code);
			}
		}
		catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		
	}
}
