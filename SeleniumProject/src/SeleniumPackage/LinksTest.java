package SeleniumPackage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class LinksTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		EdgeDriver driver = new EdgeDriver();
		driver.get("https://www.apollopharmacy.in/");
		//WebElement links =driver.findElement(By.tagName("a"));
        List<WebElement> links = driver.findElements(By.tagName("a"));

//        System.out.println("Total number of links on the page: " + links.size());
        System.out.println("Total number of links on the page: " + links.size());

        //int count = 0;
        for (int i = 0; i < links.size(); i++) {
            WebElement E3 = links.get(i);
            String url = E3.getDomAttribute("href");
            String linkText = E3.getText();

            System.out.println("Link Text: " + linkText);
            System.out.println("URL: " + url);
        }


}
}
