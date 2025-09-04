package SeleniumPackage;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ClassTest {
	
//	3) In the search text field type mouse and select second option from it->from the list of
	//all products open first 5 products(click on 5 products)->move the control to each child tabs and close them
//	4) Take  a screenshot of parent tab before closing the browser.
//	5) Save the image name with grotechminds.png and upload it here
//	Note:

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com");
		WebElement D1=driver.findElement(By.xpath("//input[@class=\"Pke_EE\"]"));
		D1.sendKeys("Mouse");
		TakesScreenshot ts1 = driver;
		File source=ts1.getScreenshotAs(OutputType.FILE);
		File destination = new File("C:\\Users\\Mindit\\eclipse-workspace\\SeleniumProject\\SeleniumScreenshots\\grotechminds.png");
		
		FileHandler.copy(source, destination);
	

	}

}
