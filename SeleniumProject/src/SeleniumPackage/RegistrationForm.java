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
import org.openqa.selenium.support.ui.Select;

public class RegistrationForm {

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://grotechminds.com/registeration-form/");
		WebElement f1=driver.findElement(By.id("firstName"));
		f1.sendKeys("Ankit");
		WebElement L1 =driver.findElement(By.name("lastName"));
		L1.sendKeys("Arora");
		WebElement E1=driver.findElement(By.xpath("//input[@id = \"email\"]"));
		E1.sendKeys("aroraanki.aa@gmail.com");
		WebElement P1=driver.findElement(By.id("phone"));
		P1.sendKeys("9876987654");
		WebElement genderOption = driver.findElement(By.xpath("//span[@class =\"select2-search select2-search--dropdown\"]")); // or 'Female'
        genderOption.click();
        Thread.sleep(1000);
		Select s1 = new Select (genderOption);
		s1.selectByIndex(1);
		genderOption.sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		
		TakesScreenshot  ts1 = driver;
		File source =ts1.getScreenshotAs(OutputType.FILE);
		File destination = new File("C:\\Users\\Mindit\\eclipse-workspace\\SeleniumProject\\SeleniumScreenshots\\Testcase2.png");
		FileHandler.copy(source, destination);


		
	}

}
