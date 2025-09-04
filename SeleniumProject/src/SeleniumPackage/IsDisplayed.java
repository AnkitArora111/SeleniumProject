package SeleniumPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsDisplayed {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		WebElement searchfield=driver.findElement(By.id("twotabsearchtextbox"));
		searchfield.sendKeys("Shoe"+Keys.ENTER);
		WebElement searchButton= driver.findElement(By.id("nav-search-submit-button"));
		
		if(searchButton.isEnabled()&& searchButton.isDisplayed())
		{
			searchButton.click();
		}
	}

}
