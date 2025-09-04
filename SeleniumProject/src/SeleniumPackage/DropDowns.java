package SeleniumPackage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDowns {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		WebElement E1 =driver.findElement(By.id("searchDropdownBox"));
		
		Select S1 = new Select(E1);
		//S1.selectByIndex(2);
	//	S1.selectByValue("search-alias=amazon-devices");
		//System.out.println(S1);
		S1.selectByVisibleText("Baby");
		List<WebElement> SelectedOptions=S1.getAllSelectedOptions();
		for(WebElement option :SelectedOptions) {
			System.out.println(option.getText());
		}
		driver.quit();
	}

}
