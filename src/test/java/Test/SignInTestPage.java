package Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import Pages.SignInPage;

public class SignInTestPage
{

    WebDriver driver;
    SignInPage signInPage;

    @BeforeMethod
    public void setup() 
    {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://practicesoftwaretesting.com/");

        signInPage = new SignInPage(driver);
    }

    @Test
    public void verifySignInMenuClick()
    {

        // Verify Sign In menu is clickable
        Assert.assertTrue(
            signInPage.isSignInMenuClickable(),
            "Sign In menu is NOT clickable");

        // Click Sign In menu
        signInPage.clickSignInMenu();

        // Optional validation (URL or page load check)
        Assert.assertTrue(
            driver.getCurrentUrl().contains("login"),"Sign In page did not open");
    }
    
    //Password Masking
    
    @Test
    public void verifyPasswordMaskingAfterClickingSignIn() {

        signInPage.clickSignInMenu();
        signInPage.enterPassword("Test@007");

        Assert.assertTrue(
            signInPage.isPasswordMasked(),
            "Password is not masked"
        );
    }
    
    @Test
    public void clickForgotPasswordLinkTest() {

        SignInPage signInPage = new SignInPage(driver);

        signInPage.clickSignInMenu();
        signInPage.clickForgotPassword();

        // Optional validation
        Assert.assertTrue(
            driver.getCurrentUrl().toLowerCase().contains("forgot"),
            "Forgot Password page not opened");
    }
    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}