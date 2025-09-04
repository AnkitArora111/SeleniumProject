package SeleniumPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class DayOne {

	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("file:///C:/Users/Mindit/Documents/grotechminds%20html%20code.html");
		WebElement E1 =driver.findElement(By.id("1"));
		E1.sendKeys("Ankit");
		
		Actions Auto = new Actions(driver);
		
		
		Auto.doubleClick(E1).perform();
		Auto.contextClick(E1).perform();
		Auto.keyDown(Keys.CONTROL).sendKeys("X").keyUp(Keys.CONTROL).perform();
		
		WebElement E2 =driver.findElement(By.id("2"));
		E2.click();
		Auto.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).perform();
		
	//	driver.quit();

		
	}

		
	}


