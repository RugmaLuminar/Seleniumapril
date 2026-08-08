package pkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class FirstScript {

	public static void main(String[] args) {
		
		
		//chromedriver();
		//edgedriver
		//firefoxdriver
		
	//to open chrome browser
		
		ChromeDriver driver=new ChromeDriver();
		
 //to load application
		 
		driver.get("https://www.google.com");
		
		
		driver.quit(); //to cancel entire browser
		//driver.close();//to close a tab
		
		
		
		
		

	}

}
