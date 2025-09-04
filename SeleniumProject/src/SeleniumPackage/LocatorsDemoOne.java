package SeleniumPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsDemoOne {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		ChromeDriver driver = new ChromeDriver();

//		driver.get("https://www.flipkart.com/");
//		WebElement E1 =driver.findElement(By.name("q"));
//		E1.sendKeys("Shoe");
//		E1.sendKeys(Keys.ENTER);
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.navigate().refresh();

        WebElement dropdown = driver.findElement(By.id("searchDropdownBox"));
        dropdown.sendKeys(Keys.ARROW_DOWN);
        dropdown.sendKeys(Keys.ARROW_DOWN);
        dropdown.sendKeys(Keys.ARROW_UP);

        dropdown.click();

		//Select s1 = new Select(dropdown);
//		s1.selectByIndex(2);
	//	s1.selectByValue("search-alias=nowstore");
	
		
	}

}
