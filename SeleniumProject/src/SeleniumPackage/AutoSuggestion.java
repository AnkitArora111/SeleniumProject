package SeleniumPackage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestion {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		WebElement S1 =driver.findElement(By.xpath("//textarea[@class=\"gLFyf\"]"));
		S1.sendKeys("Goa");
		Thread.sleep(3000);
		List<WebElement> Auto =driver.findElements(By.xpath("//ul[@class =\"G43f7e\"]/li"));
		int count = Auto.size();
		System.out.println(count);
		Auto.get(count-1).click();
		
		

	}

}
