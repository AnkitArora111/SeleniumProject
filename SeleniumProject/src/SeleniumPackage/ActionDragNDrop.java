package SeleniumPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionDragNDrop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ChromeDriver driver = new ChromeDriver();
		driver.get("https://grotechminds.com/drag-and-drop/");
		WebElement E1=driver.findElement(By.xpath("//div[@id=\"container-1\"]"));
		WebElement E2=driver.findElement(By.xpath("//div[@id=\"div2\"]"));
		Actions a1 = new Actions(driver);
		a1.dragAndDrop(E1, E2).perform();	
	}

}
