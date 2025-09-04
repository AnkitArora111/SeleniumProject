package SeleniumPackage;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowSwitch {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		WebElement E2=driver.findElement(By.name("q"));
		E2.sendKeys("Shoe");
		E2.sendKeys(Keys.ENTER);
		WebElement list=driver.findElement(By.xpath("//a[@class=\"rPDeLR\"][1]"));
		list.click();
		
		Set<String> ids = driver.getWindowHandles();
		System.out.println(ids);
		
		Iterator<String> id =ids.iterator();
		String printid = id.next();
		String childid =id.next();
		Thread.sleep(3000);

		driver.switchTo().window(childid);
		
		driver.close();
	}

}
