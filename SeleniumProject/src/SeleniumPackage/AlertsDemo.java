package SeleniumPackage;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertsDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		//1) Normal alert with OK button

//		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click(); // opens alert box
//		Thread.sleep(2000);
//		//Alert myalert=driver.switchTo().alert();
//		driver.switchTo().alert().accept();
//	//	System.out.println(myalert.getText());

	//	myalert.accept();

		//2) Confirmation Alert - Okay and Cancel button
//		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();// opens alert
//		Thread.sleep(2000);
//
//        Alert myalert = driver.switchTo().alert();
//		System.out.println(myalert.getText());
//	//	myalert.accept();
//		myalert.dismiss();
		
		//3) Prompt alert- Input box
		
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click(); //opens alert
		Thread.sleep(3000);
		
		Alert myalert = driver.switchTo().alert();
		
		System.out.println("text msg of Alert:"+myalert.getText());
		
		myalert.sendKeys("Welcome");
		myalert.accept();

		String res = driver.findElement(By.xpath("//p[@id='result']")).getText();
	//	String res=driver.findElement(By.xpath("//p[@id='result']")).getText();
		
		if(res.contains("Welcome"))
		{
			System.out.println("test case passed");
			
		}
		else
		{
			System.out.println("Test case failed");
		}
		
	}
		
}
