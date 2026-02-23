package Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import Pages.CategoriesPage;

public class CategoriesTestPage
{

    WebDriver driver;
    CategoriesPage categoriesPage;

    @BeforeMethod
    public void setup() 
    {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://practicesoftwaretesting.com/");

        categoriesPage = new CategoriesPage(driver);
    }

    @Test
    public void verifyCategoriesMenuClick() 
    {

        Assert.assertTrue(
                categoriesPage.isCategoriesMenuClickable(),
                "Categories menu is NOT clickable");

        categoriesPage.clickCategoriesMenu();
    }
    
    @Test
    public void verifyHandToolsPageTitle() 
    {

        
        CategoriesPage categoriesPage = new CategoriesPage(driver);
        categoriesPage.clickHandTools();

        // ✅ ASSERT USING URL, NOT h1
        Assert.assertTrue(
                categoriesPage.isHandToolsPageOpened(),
                "Hand Tools category page did not open" );

        //driver.quit();
    }
    
    @Test
    public void verifyPowerToolsCategoryFilter() 
    {
        categoriesPage.clickPowerTools();
        Assert.assertTrue(
            categoriesPage.isPowerToolsPageOpened(),
            "Power Tools page not opened" );

        categoriesPage.clickPowerToolsCheckbox();
    }
    @AfterMethod
    public void tearDown()
    {
        driver.quit();
    }
}