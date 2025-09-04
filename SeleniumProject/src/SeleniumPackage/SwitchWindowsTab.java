package SeleniumPackage;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchWindowsTab {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.naukri.com/registration/createAccount");
		driver.manage().window().maximize();
		WebElement E1 =driver.findElement(By.xpath("//span[text()=\"Google\"]"));
		E1.click();
		Set<String> ids=driver.getWindowHandles();
		System.out.println(ids);
		

		Iterator<String> id1=ids.iterator();
		String parentid =id1.next();
		String childid =id1.next();
		Thread.sleep(3000);
		driver.switchTo().window(childid);
		driver.close();
	}

}
