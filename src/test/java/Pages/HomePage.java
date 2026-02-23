package Pages;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class HomePage
{

    WebDriver driver;
    WebDriverWait wait;

    // Locators
    By logo = By.xpath("//*[@id='Layer_1']");
       
    // Sort dropdown locator
    By sortDropdown = By.cssSelector("select.form-select");
    
    By serchBox = By.id("search-query");
    By priceRange = By.xpath("//*[@id='filters']/div[1]/ngx-slider/span[6]");
    By hammerCheckbox = By.xpath("//*[@id='filters']/fieldset[1]/div[1]/ul/fieldset/div[1]/label");
    By productTitles = By.cssSelector(".card h5");
    By ecoFriendlyCheckbox =
    	    By.xpath("//label[contains(normalize-space(),'Show only eco-friendly products')]");
    By productCards = By.cssSelector(".card");
    By ecoBadge = By.cssSelector(".badge.bg-success");
   			
    public HomePage(WebDriver driver) 
    {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    
    

    // BASIC CHECKS

    public String getPageTitle() 
    {
        return driver.getTitle();
    }

    public boolean isLogoDisplayed()
    {
        return driver.findElement(logo).isDisplayed();
    }

    // Click sort drop down ONLY
    public void clickSortDropdown()
    {
        wait.until(ExpectedConditions.elementToBeClickable(sortDropdown)).click();
    }
    //Serch
    
    public boolean isSearchBoxClickable()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(serchBox));
        return driver.findElement(serchBox).isDisplayed()
                && driver.findElement(serchBox).isEnabled();
    }

    public boolean isPriceRangeClickable() 
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(priceRange));
        return driver.findElement(priceRange).isDisplayed()
                && driver.findElement(priceRange).isEnabled();
    }

    // ---------- HAMMER CATEGORY ----------

    public void clickHammerCheckbox()
    {
        wait.until(ExpectedConditions.elementToBeClickable(hammerCheckbox)).click();
    }

    public List<WebElement> getDisplayedProductTitles() 
    {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productTitles));
        return driver.findElements(productTitles);
    }

    public void clickEcoFriendlyCheckbox() 
    {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement checkbox = wait.until(
            ExpectedConditions.elementToBeClickable(ecoFriendlyCheckbox));

        checkbox.click();
    }
}