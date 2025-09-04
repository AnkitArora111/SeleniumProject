package SeleniumPackage;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;

public class ActionRightClick {

//	private static final String Output = null;

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		WebElement E2 =driver.findElement(By.xpath("//textarea[@class = \"gLFyf\"]"));
		
		Actions a1 = new Actions(driver);
		a1.contextClick(E2).perform();
		
		TakesScreenshot te = (TakesScreenshot)driver;
		File source = te.getScreenshotAs(OutputType.FILE);
		File distination = new File("C:\\Users\\Mindit\\eclipse-workspace\\SeleniumProject\\SeleniumScreenshots//testRightClick.png");
		FileHandler.copy(source, distination);
		

	}

}
