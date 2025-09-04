package SeleniumPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class AmazonXpath {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EdgeDriver driver = new EdgeDriver();
		driver.get("https://www.amazon.in/");
		WebElement AM=driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		AM.sendKeys("Shoe");
		WebElement Search=driver.findElement(By.xpath("//input[@id='nav-search-submit-button']"));
		Search.click();

	}

}
