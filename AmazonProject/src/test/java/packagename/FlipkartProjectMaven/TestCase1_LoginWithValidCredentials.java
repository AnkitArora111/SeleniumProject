package packagename.FlipkartProjectMaven;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import amazonProject.LoginPage;

public class TestCase1_LoginWithValidCredentials {
    
    protected WebDriver driver;   // use protected so child classes can use it

    @Test
    public void LoginWithValidCredentials() {
    	
    	 driver = new ChromeDriver();
         driver.manage().window().maximize();
         driver.get("https://www.amazon.in");
         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
         LoginPage login = new LoginPage(driver);
        
        login.hoverOverAccount(driver);  
        login.clickOnHomePageSignIn();     
        login.enterEmailID("aroraanki.aa@gmail.com");
        login.clickOnContinueButton(); 
        login.EnterPWD("Abcd@1234");
        login.ClickOnLoginSubmit();
   }
}
