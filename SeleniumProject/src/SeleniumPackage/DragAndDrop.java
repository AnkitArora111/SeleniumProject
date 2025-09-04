package SeleniumPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {
	
	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://grotechminds.com/drag-and-drop/");
		WebElement E1=driver.findElement(By.xpath("//img[@id=\"drag2\"]"));
		WebElement E2 =driver.findElement(By.id("div2"));
		Actions actions = new Actions(driver);
		actions.dragAndDrop(E1, E2).perform();
	}

}
