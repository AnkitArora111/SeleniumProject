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

public class SatTest {
public static void main(String[] args) throws IOException {
	
	ChromeDriver driver = new ChromeDriver();
	driver.get("https://www.youtube.com/");
	WebElement E1=driver.findElement(By.name("search_query"));
	driver.manage().window().maximize();
	E1.sendKeys("Narendra Modi");
	E1.sendKeys(Keys.ENTER);
	WebElement e2 = driver.findElement(By.xpath("//span[text()='Subscribe']"));
	e2.click();
	TakesScreenshot ts = driver;
	File source =ts.getScreenshotAs(OutputType.FILE);
	File desctination= new File("C:\\Users\\Mindit\\eclipse-workspace\\SeleniumProject\\SeleniumScreenshots");
	FileHandler.copy(source, desctination);
}}
