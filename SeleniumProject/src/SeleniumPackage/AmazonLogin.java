package SeleniumPackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AmazonLogin {
	
	public static void main(String[] args) {
        ChromeDriver driver=new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
        driver.get("https://www.amazon.in");

        driver.manage().window().maximize();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@class='nav-line-2 ']")));

        WebElement e1=        driver.findElement(By.xpath("//span[@class='nav-line-2 ']"));
        
        Actions a1=new Actions(driver);
        a1.moveToElement(e1).perform();
       
       WebElement e2= driver.findElement(By.xpath("(//span[text()='Sign in'])[1]"));
        e2.click();
        
        WebElement d1=driver.findElement(By.id("ap_email_login"));
        d1.sendKeys("Ankit@gmail.com");
}

}

