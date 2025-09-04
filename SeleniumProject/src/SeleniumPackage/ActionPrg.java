package SeleniumPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionPrg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://grotechminds.com/registration/");
		WebElement T2 =driver.findElement(By.xpath("//input[@id=\"fname\"]"));
		T2.sendKeys("AnkitArora");
		
		Actions E2 = new Actions(driver);
		E2.doubleClick(T2).perform();

		

	}

}
