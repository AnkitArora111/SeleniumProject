package SeleniumPackage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestions {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
        WebElement e1=  driver.findElement(By.name("q"));
        e1.sendKeys("India");
        Thread.sleep(4000);
        List<WebElement> s1=driver.findElements(By.xpath("//div[@class='OBMEnb']/ul/li"));
        int count =s1.size();
        System.out.println(count);
        s1.get(count-10).click();
        
        

	}

}
