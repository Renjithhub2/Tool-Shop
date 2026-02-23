package Pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SignInPage
{

    WebDriver driver;
    WebDriverWait wait;

    By signInMenu = By.xpath("//a[contains(text(),'Sign in')]");
    By passwordField = By.xpath("//input[@type='password']");
    By forgotPasswordLink = By.xpath("//a[contains(text(),'Forgot your Password')]");

    public SignInPage(WebDriver driver) 
    {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Check Sign In menu is clickable or not
    public boolean isSignInMenuClickable() 
    {
        wait.until(ExpectedConditions.elementToBeClickable(signInMenu));
        return driver.findElement(signInMenu).isDisplayed()
                && driver.findElement(signInMenu).isEnabled();
    }

 // Click Sign In menu
    public void clickSignInMenu()
    {
        wait.until(ExpectedConditions.elementToBeClickable(signInMenu)).click();
    }

    // Enter password
    public void enterPassword(String password) 
    {
        WebElement pwd =
            wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));
        pwd.sendKeys(password);
    }

    // Verify password masking
    public boolean isPasswordMasked() 
    {
        WebElement pwd = driver.findElement(passwordField);
        return pwd.getAttribute("type").equals("password");
    }
    
 
    // Click Forgot your Password link
    public void clickForgotPassword() 
    {
        wait.until(ExpectedConditions.elementToBeClickable(forgotPasswordLink)).click();
    }
}