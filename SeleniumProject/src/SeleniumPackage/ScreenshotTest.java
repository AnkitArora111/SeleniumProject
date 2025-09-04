package SeleniumPackage;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotTest {

	private static final String TakesScreenshot = null;

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/Mindit/Documents/grotechminds%20html%20code.html");
		WebElement CheckBox =driver.findElement(By.xpath("//input[@id =123]"));
		
		if(CheckBox.isSelected())
		{
			System.out.println("Enable the Checkbox");
		}
		else
		{
			CheckBox.click();
		}
		TakesScreenshot ts = driver;
		File source=ts.getScreenshotAs(OutputType.FILE);
		File destination = new File("C:\\Users\\Mindit\\eclipse-workspace\\SeleniumProject\\SeleniumScreenshots\\testCase11.png");
		
		FileHandler.copy(source, destination);
	}

}
