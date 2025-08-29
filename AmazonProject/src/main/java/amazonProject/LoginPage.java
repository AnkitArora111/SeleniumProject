package amazonProject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
    
    WebDriver driver;
    WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    // Hover over "Account & Lists"
    @FindBy(id = "nav-link-accountList")
    WebElement accountAndLinkHover;

    public void hoverOverAccount(WebDriver driver) {
        Actions actions = new Actions(driver);
        actions.moveToElement(accountAndLinkHover).perform();
    }

    // Click Sign In
    @FindBy(xpath = "//div[@id='nav-flyout-ya-signin']//span[text()='Sign in']")
    WebElement signInButton;

    public void clickOnHomePageSignIn() {
        wait.until(ExpectedConditions.elementToBeClickable(signInButton)).click();
    }

    // Enter Email
    @FindBy(id = "ap_email_login")
    	WebElement enterEmail;
    
    public void enterEmailID(String email) {
    	wait.until(ExpectedConditions.visibilityOf(enterEmail));
    		enterEmail.clear();
    		enterEmail.sendKeys(email);
    		}
    
//    // Click Continue
    @FindBy(id = "continue")
    WebElement continueButton;
    
    public void clickOnContinueButton() {
    wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    }
    
    @FindBy(id="ap_password")
    WebElement EnterPWD;
    
    public void EnterPWD(String PWD) {
    	EnterPWD.sendKeys(PWD);
    }
    @FindBy(id="signInSubmit")
    WebElement loginSubmitButton;
    
    public void ClickOnLoginSubmit() {
        wait.until(ExpectedConditions.elementToBeClickable(loginSubmitButton)).click();
    }
    
    @FindBy(xpath="//span[text()='Sign Out']")
    WebElement SignOut;
    
    public void ClickOnSignOut() {
    	SignOut.click();
    }
    
}
