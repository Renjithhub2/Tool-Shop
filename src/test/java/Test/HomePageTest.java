package Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import Pages.HomePage;

public class HomePageTest {

    WebDriver driver;
    HomePage homePage;

    @BeforeMethod
    public void setup()
    {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://practicesoftwaretesting.com/");
        homePage = new HomePage(driver);
    }

    @Test
    public void verifyHomePageTitle()
    {
        Assert.assertFalse(
                homePage.getPageTitle().isEmpty(),"Page title is empty");
    }

    @Test
    public void verifyLogoDisplayed() 
    {
        Assert.assertTrue(
                homePage.isLogoDisplayed(),"Logo is not displayed");
    }

    @Test
    public void verifySortDropdownClick()
    {
        homePage.clickSortDropdown();
    }
    @Test
    public void verifySearchBoxClickable() 
    {
        Assert.assertTrue(homePage.isSearchBoxClickable(),"Search box is not clickable");
    }

    @Test
    public void verifyPriceRangeClickable()
    {
        Assert.assertTrue(homePage.isPriceRangeClickable(),"Price range is not clickable");
    }

    @Test
    public void verifyHammerCategoryFilter() 
    {
        homePage.clickHammerCheckbox();

        homePage.getDisplayedProductTitles().forEach(product ->
                Assert.assertTrue(
                        product.getText().toLowerCase().contains("hammer"),
                        "Non-hammer product displayed"));
    }

    @Test
    public void clickEcoFriendlyCheckboxTest() 
    {
        homePage.clickEcoFriendlyCheckbox();
    }
    @AfterMethod
    public void tearDown() 
    {
        driver.quit();
    }
}