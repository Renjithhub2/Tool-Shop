package Test;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import Pages.ContactPage;

public class ContactTestPage 
{

    WebDriver driver;
    ContactPage contactPage;

    @BeforeMethod
    public void setup() 
    {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://practicesoftwaretesting.com/");

        contactPage = new ContactPage(driver);
    }

    @Test
    public void verifyContactFieldsAreEnabled() 
    {

        contactPage.openContactPage();

        Assert.assertTrue(contactPage.isFirstNameEnabled(), "First Name NOT enabled");
        Assert.assertTrue(contactPage.isLastNameEnabled(), "Last Name NOT enabled");
        Assert.assertTrue(contactPage.isEmailEnabled(), "Email NOT enabled");
        Assert.assertTrue(contactPage.isSubjectEnabled(), "Subject NOT enabled");
        Assert.assertTrue(contactPage.isMessageEnabled(), "Message NOT enabled");
        Assert.assertTrue(contactPage.isAttachmentEnabled(), "Attachment NOT enabled");
        Assert.assertTrue(contactPage.isSendButtonEnabled(), "Send button NOT enabled");
    }
    
    @Test
    public void verifyEmptyContactFormSubmission() 
    {

        contactPage.openContactPage1();
        contactPage.submitEmptyForm();

        Assert.assertTrue(
            contactPage.isValidationErrorDisplayed(),
            "Validation error NOT displayed for empty submission");
    }
    
    @Test
    public void verifyContactFormWithValidData() 
    {

        contactPage.openContactPage();

        contactPage.fillContactForm(
                "RenjithKumar",
                "S",
                "renjiths@test.com",
                "Product enquiry",
                "Please provide more details about the product. "
                + "Please provide more details about the product." );

               contactPage.clickSend();
    }
    @Test
    public void attachFileAndGetFileNameTest()
    {

        contactPage.clickContactMenu();

        String filePath = "C:\\Users\\admin\\Desktop\\testfile.txt";

        contactPage.uploadAttachment(filePath);

        String actualFileName = contactPage.getUploadedFileName();

        System.out.println("Uploaded File Name: " + actualFileName);

        Assert.assertEquals(actualFileName, "testfile.txt");
    }
    @AfterMethod
    public void tearDown() 
    {
        driver.quit();
    }

}