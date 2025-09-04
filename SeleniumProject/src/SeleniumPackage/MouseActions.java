package SeleniumPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActions {
	
	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("file:///C:/Users/Mindit/Documents/grotechminds%20html%20code.html");
		WebElement E1 =driver.findElement(By.id("1"));
		Actions actions = new Actions(driver);
		actions.click(E1).perform();
		actions.sendKeys("Ankit").perform();
		actions.doubleClick(E1).perform();
		actions.contextClick(E1).perform();
		WebElement E3 = driver.findElement(By.id("2"));
	//	WebElement E2 =driver.findElement(By.xpath("//a[@href=\"https://grotechminds.com/\"]"));
	//	actions.moveToElement(E2);
		actions.clickAndHold(E1).release(E3).perform();
		
		
	}

}
