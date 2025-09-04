package SeleniumPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsSelenium {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver d = new ChromeDriver();
		d.get("https://www.amazon.in");
		d.manage().window().maximize();
		
	//	d.findElement(By.id("twotabsearchtextbox"));//id
		WebElement type =d.findElement(By.xpath("//input[@id=\"twotabsearchtextbox\"]"));//xpath
	//	WebElement type =d.findElement(By.className("nav-input nav-progressive-attribute"));//class
		type.sendKeys("shoe" +Keys.ENTER);
	}

}
