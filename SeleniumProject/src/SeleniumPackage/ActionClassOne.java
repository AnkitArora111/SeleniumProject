package SeleniumPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionClassOne {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Hoveover of Element 
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		WebElement E1=driver.findElement(By.xpath("//span[text()=\"Fashion\"]"));
	
		Actions actions = new Actions(driver);
		actions.moveToElement(E1).perform();

	}

}
