package SeleniumPackage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathAxisDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://money.rediff.com/gainers/bse/daily/groupa");
		String text= driver.findElement(By.xpath("//a[contains(text(),\"Chennai Petro\")]/self::a")).getText();
		System.out.println(text);
		String text1= driver.findElement(By.xpath("//a[contains(text(),\"Chennai Petro\")]//parent::td")).getText();
		System.out.println(text1);
		String text2= driver.findElement(By.xpath("//a[contains(text(),\"Chennai Petro\")]//ancestor::tr")).getText();
		System.out.println("ancestor "+text2);
		
		List<WebElement> childs=driver.findElements(By.xpath("//a[contains(text(),\"Chennai Petro\")]//ancestor::tr//child::td"));		
		System.out.println("No of child "+childs.size());
	}

}
