package SeleniumPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyBoardActions {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("file:///C:/Users/Mindit/Documents/grotechminds%20html%20code.html");
		WebElement E1=driver.findElement(By.id("3"));
		Actions actions = new Actions(driver);
		actions.sendKeys(E1, "Ankit").perform();
		actions.doubleClick(E1).perform();
		Thread.sleep(3000);
		actions.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();
		WebElement E2=driver.findElement(By.name("fname"));
		E2.click();
        actions.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();

//		actions.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();		

	}
}
