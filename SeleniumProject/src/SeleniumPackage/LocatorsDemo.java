package SeleniumPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class LocatorsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		WebElement e1 = driver.findElement(By.id("searchDropdownBox"));
		
		Select S1 = new Select(e1);
		S1.selectByIndex(2);
		e1.sendKeys(Keys.ARROW_DOWN);
	}

}
