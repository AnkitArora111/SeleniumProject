package SeleniumPackage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ProgramTest {

    public static void main(String[] args) throws InterruptedException {
        
        WebDriver driver = new ChromeDriver();
    //    driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        
        driver.get("https://www.amazon.in/");
        driver.manage().window().maximize();
        
        // Step 1: Type in search box
        WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
        searchBox.sendKeys("Shoe");
        
        // Step 2: Wait briefly for suggestions to load
        Thread.sleep(2000); // Better: WebDriverWait
        
        // Step 3: Get all suggestions
        List<WebElement> suggestions = driver.findElements(
            By.xpath("//div[@class='left-pane-results-container']//div[@role='button']")
        );
        // Step 4: Print all suggestions & click one

        for (WebElement suggestion : suggestions) {
            System.out.println(suggestion.getText());
            if (suggestion.getText().equalsIgnoreCase("shoe rack")) {
                suggestion.click();
                break;
            }
       
        Thread.sleep(2000);
        driver.quit();
    }
}
}