package SeleniumPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class AmazonTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.amazon.in/");
		//By using ID locator
		WebElement Web1=driver.findElement(By.id("twotabsearchtextbox"));
		Web1.sendKeys("Watch");
		WebElement Search=driver.findElement(By.id("nav-search-submit-button"));
		Search.click();
		
//		//By using Name Locator
//
//		WebElement Web1=driver.findElement(By.name("url"));
//		Web1.sendKeys("Watch");
//		WebElement Search=driver.findElement(By.name("nav-search-submit-button"));
//		Search.click();		
		
//		
		

	}

}
