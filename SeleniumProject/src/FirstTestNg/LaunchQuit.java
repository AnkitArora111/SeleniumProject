package FirstTestNg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;



public class LaunchQuit 

{
	WebDriver driver;
	@Parameters("browser")
	@BeforeMethod
	public void lunch(String nameofbrowser)
	{
	if(nameofbrowser.equals("chrome"))
	{
		driver = new ChromeDriver();
	}
	if(nameofbrowser.equals("Edge"))
	{
		driver = new EdgeDriver();
	}
	if(nameofbrowser.equals("Firefox"))
	{
		driver = new FirefoxDriver();
	}
	
	driver = new ChromeDriver();
	driver.get("https://www.amazon.in");
	driver.manage().window().maximize();
	}
	
	@AfterMethod
	public void Quit()
	{
		
	}
}

