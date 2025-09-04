package SeleniumPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionDoubleClick {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ChromeDriver driver = new ChromeDriver();
		driver.get("https://grotechminds.com/registration/");
		WebElement E1 =driver.findElement(By.xpath("//input[@id = \"fname\"]"));
		E1.sendKeys("Ankit");
		Actions a1 = new Actions(driver);
		a1.doubleClick(E1).perform();
	}

}
