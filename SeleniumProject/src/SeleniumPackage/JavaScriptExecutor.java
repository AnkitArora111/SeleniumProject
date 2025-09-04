package SeleniumPackage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExecutor {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		WebElement username =driver.findElement(By.xpath("//h5[.='Amazon Web Services']"));
		Point p1 = username.getLocation();
		int x =p1.getX();
		int y = p1.getY();
		
		System.out.println("this is x -->"+x);
		System.out.println("this is y -->"+y);
		
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,1000)");
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(0,-1000)");

		//js.executeScript("window.scrollBy(0," +y+")");
//		js.executeScript("window.scrollBy(0," + y + ")");

		
		
	}

	}


