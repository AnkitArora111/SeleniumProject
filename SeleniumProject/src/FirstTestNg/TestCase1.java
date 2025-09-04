package FirstTestNg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class TestCase1 extends LaunchQuit
{
	
	
	@Test
	public void login_to_Amazon()
	{
		
		WebElement Account_list=driver.findElement(By.id("nav-line-2 "));
		Account_list.click();
		WebElement Singin =driver.findElement(By.className("nav-action-inner"));
		Singin.click();
		WebElement un=driver.findElement(By.id("ap_email"));
		un.sendKeys("aroraanki.aa@gmail.com");
		WebElement un_Continue=driver.findElement(By.id("continue"));
		un_Continue.click();
		WebElement un_Password=driver.findElement(By.id("ap_password"));
		un_Password.sendKeys("Test@123");
		WebElement Submit = driver.findElement(By.id("signInSubmit"));
		Submit.click();
		
	}

}
