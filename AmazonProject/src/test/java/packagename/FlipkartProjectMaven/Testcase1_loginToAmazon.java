package packagename.FlipkartProjectMaven;

import org.testng.annotations.Test;

public class Testcase1_loginToAmazon extends BaseClass
{
	
	@Test
	public void withValidCredentials()
	{
		HomePage homepage = new HomePage(driver);
		homepage.hoverOverAccountAndList(driver);
		homepage.ClickOnSignIn();		
	}

}
