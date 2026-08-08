package testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.KPBaseClass;
import pagepkg.KPLoginPage;

public class KPLoginTest extends KPBaseClass {
	
	
	
	@Test
	public void login()
	{
		
		lp.setValues("rugma@gmail.com", "123456");
		lp.loginClick();
	}
	

	
	@Test
	public void titleVerification()
	{
		String title=lp.titleVerify();
      Assert.assertEquals(title, "Keralaproperty");
		
	}
	
	
	
	
	

}
