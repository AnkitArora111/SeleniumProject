package SeleniumPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsFunctins {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ChromeDriver driver = new ChromeDriver();
		driver.get("file:///C:/Users/Mindit/Documents/grotechminds%20html%20code.html");
		WebElement E1 =driver.findElement(By.name("fname"));
		WebElement E3=driver.findElement(By.name("password"));
//		E1.sendKeys("Ankit");
//		//E1.sendKeys(Keys.CONTROL+a);
//		Actions E2 = new Actions(driver);
//		E2.doubleClick(E1).perform();
//		E2.sendKeys(Keys.CONTROL+C);
//		E3.sendKeys(Keys.CONTROL+V);
		 E1.sendKeys("Ankit");

	        Actions actions = new Actions(driver);

	        // Double click to select the text
	        actions.doubleClick(E1).perform();

	        // Copy the selected text
	        actions.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();

	        // Click on second field
	        E3.click();

	        // Paste the copied text
	        actions.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();
	
		
	}

}
