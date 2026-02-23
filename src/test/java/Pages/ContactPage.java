package Pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ContactPage 
{

    WebDriver driver;
    WebDriverWait wait;

    // Contact menu 
    By contactMenu1 = By.xpath("//a[text()='Contact']");

    // Contact form fields
    By firstName  = By.id("first_name");
    By lastName   = By.id("last_name");
    By email      = By.id("email");
    By subject    = By.id("subject");
    By message    = By.id("message");
    By attachment = By.id("attachment");
    By sendButton1 = By.xpath("//input[@class='btnSubmit']");	
    	
    By contactMenu = By.cssSelector("a[href='/contact']");
    By sendButton  = By.xpath("//input[@class='btnSubmit']");
    By errorMessage = By.cssSelector(".invalid-feedback");


    
    By fileUpload = By.xpath("//input[@type='file']");
    // Constructor
    public ContactPage(WebDriver driver)
    {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Open Contact page
    public void openContactPage()
    {
        wait.until(ExpectedConditions.elementToBeClickable(contactMenu1)).click();
    }

    // Enable checks
    public boolean isFirstNameEnabled()
    {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(firstName)).isEnabled();
    }

    public boolean isLastNameEnabled()
    {
        return driver.findElement(lastName).isEnabled();
    }

    public boolean isEmailEnabled() 
    {
        return driver.findElement(email).isEnabled();
    }

    public boolean isSubjectEnabled()
    {
        return driver.findElement(subject).isEnabled();
    }

    public boolean isMessageEnabled() 
    {
        return driver.findElement(message).isEnabled();
    }

    public boolean isAttachmentEnabled() 
    {
        return driver.findElement(attachment).isEnabled();
    }

    public boolean isSendButtonEnabled() 
    {
        return driver.findElement(sendButton1).isEnabled();
    }
    
    
    
    public void openContactPage1() 
    {
        driver.findElement(contactMenu1).click();
    }

    public void submitEmptyForm() 
    {
        wait.until(ExpectedConditions.elementToBeClickable(sendButton1)).click();
    }

    public boolean isValidationErrorDisplayed() 
    {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage))
                   .isDisplayed();
    }
           
    public void fillContactForm(
            String fName,
            String lName,
            String mail,
            String subj,
            String msg ) 
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName)).sendKeys(fName);
        driver.findElement(lastName).sendKeys(lName);
        driver.findElement(email).sendKeys(mail);
        driver.findElement(subject).sendKeys(subj);
        driver.findElement(message).sendKeys(msg);
    }

   

    public void clickSend() 
    {
        driver.findElement(sendButton).click();
    }
    
    // Click Contact menu
    public void clickContactMenu()
    {
        wait.until(ExpectedConditions.elementToBeClickable(contactMenu)).click();
    }

    // Upload file
    public void uploadAttachment(String filePath) 
    {
        wait.until(ExpectedConditions.presenceOfElementLocated(fileUpload));
        driver.findElement(fileUpload).sendKeys(filePath);
    }

    // Get uploaded file name
    public String getUploadedFileName() 
    {

        String fullPath = driver.findElement(fileUpload)
                                .getAttribute("value");

        // Extract file name from full path
        return fullPath.substring(fullPath.lastIndexOf("\\") + 1);
    }
}