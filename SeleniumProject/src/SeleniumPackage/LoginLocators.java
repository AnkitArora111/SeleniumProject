package SeleniumPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class LoginLocators {

	//private static final WebElement Dropdown = null;

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("file:///C:/Users/Mindit/Documents/grotechminds%20html%20code.html");
		WebElement loginname =driver.findElement(By.id("1"));
		loginname.sendKeys("Ankit");
		WebElement JSAMPassword =driver.findElement(By.name("password"));
		JSAMPassword.sendKeys("Ankit@1234");
		
		WebElement Dropdown=driver.findElement(By.id("Relegion"));
//		
		Select s1 = new Select (Dropdown);
		s1.selectByIndex(3);
		Dropdown.sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		Dropdown.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(1000);

		Dropdown.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(1000);

		Dropdown.sendKeys(Keys.ARROW_UP);
		

		Dropdown.click();
		
		

	}

}
