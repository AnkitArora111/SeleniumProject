package FirstTestNg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class AnnotationClass {

		@Test(dataProvider="searchdetails1")
		public void testcase1_SearchingOnAmaozn(String input) throws InterruptedException
		{
			EdgeDriver driver=new EdgeDriver();
			driver.get("https://www.amazon.in");
			driver.manage().window().maximize();
			//driver.navigate().refresh();
			WebElement e1=		driver.findElement(By.id("twotabsearchtextbox"));
			e1.sendKeys(input+Keys.ENTER);
			Thread.sleep(2000);
			driver.quit();


	}

}
