package SeleniumPackage;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class SeleniumPrograms {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
//		//Hoverover
//		ChromeDriver driver = new ChromeDriver();
//		driver.get("https://www.amazon.in/");
//		driver.manage().window().maximize();
//		WebElement E1 =driver.findElement(By.xpath("//span[text()=\"Prime\"]"));
//		
//		Actions action = new Actions(driver);
//		action.moveToElement(E1).perform();
//		

//		Drag and Drop
		ChromeDriver driver = new ChromeDriver();
		driver.get("file:///C:/Users/Mindit/Documents/grotechminds%20html%20code.html");
		driver.manage().window().maximize();
		WebElement E2 =driver.findElement(By.id("2"));
		E2.sendKeys("Drag and Drop");
		E2.sendKeys(Keys.CONTROL+"A");

		E2.sendKeys(Keys.CONTROL+"C");
		WebElement E3 =driver.findElement(By.xpath("//input[@id=\"3\"]"));
		E3.sendKeys(Keys.CONTROL+"V");
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File distination = new File("C:\\Users\\Mindit\\eclipse-workspace\\SeleniumProject\\SeleniumScreenshots\\Dragtest1.png");
		FileHandler.copy(source, distination);
		
	}

}
