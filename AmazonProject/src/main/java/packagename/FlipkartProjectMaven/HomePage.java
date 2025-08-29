package packagename.FlipkartProjectMaven;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage
{
	
	WebDriver driver;
	public HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[@class=\"nav-line-2 \"]")
	WebElement AccountAndList;
	
	public void hoverOverAccountAndList(WebDriver driver)
	{
		Actions A1 = new Actions(driver);
		A1.moveToElement(AccountAndList).perform();
	}
	@FindBy(xpath ="//span[@class=\"nav-action-inner\"]")
	WebElement SignIn;
	
	public void ClickOnSignIn()
	{
		SignIn.click();
	}


}
