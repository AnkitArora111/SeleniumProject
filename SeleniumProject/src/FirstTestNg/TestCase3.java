package FirstTestNg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;


public class TestCase3 extends LaunchQuit
{

	@Test
	public void Searching_to_Amazon()
	{

		WebElement un=driver.findElement(By.id("twotabsearchtextbox"));
		un.sendKeys("Shoe");
		un.sendKeys(Keys.ENTER);
		
	}

}

		
	
	
	
