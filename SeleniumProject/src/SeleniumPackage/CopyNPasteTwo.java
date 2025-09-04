package SeleniumPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class CopyNPasteTwo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.get("file:///C:/Users/Mindit/Documents/grotechminds%20html%20code.html");
		WebElement E1 =driver.findElement(By.xpath("//input[@name = \"fname\"]"));
		E1.sendKeys("Ankit123");
		
		Actions a2 = new Actions(driver);
		a2.doubleClick(E1).perform();
		E1.sendKeys(Keys.CONTROL+"C");
		WebElement E2 = driver.findElement(By.xpath("//input[@name = \"password\"]"));
		E2.sendKeys(Keys.CONTROL+"V");
	}

}
