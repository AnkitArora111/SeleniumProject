package amazonProject;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseClass {

    protected WebDriver driver;   // use protected so child classes can use it

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        System.out.println("Browser launched and navigated to Amazon");
    }

    @AfterMethod
    public void quitBrowser() {
        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed successfully");
        } else {
            System.out.println("Driver was null, nothing to quit");
        }
    }
}
