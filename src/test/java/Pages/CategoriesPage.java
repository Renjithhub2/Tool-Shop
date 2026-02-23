package Pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CategoriesPage {

    WebDriver driver;
    WebDriverWait wait;

    // Top navigation
    By categoriesMenu = By.linkText("Categories");
    By handToolsOption = By.linkText("Hand Tools");
    By powerToolsOption = By.linkText("Power Tools");

    // Category filter (left panel)
    By powerToolsCheckbox = By.xpath("//label[contains(text(),'Power Tools')]/input");

    // Constructor
    public CategoriesPage(WebDriver driver)
    {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Click Categories menu
    public void clickCategoriesMenu() 
    {
        wait.until(ExpectedConditions.elementToBeClickable(categoriesMenu)).click();
    }

    // Verify Categories menu clickable
    public boolean isCategoriesMenuClickable()
    {
        return wait.until(ExpectedConditions.elementToBeClickable(categoriesMenu))
                   .isDisplayed();
    }

    // Click Categories → Hand Tools
    public void clickHandTools() 
    {
        clickCategoriesMenu();
        wait.until(ExpectedConditions.elementToBeClickable(handToolsOption)).click();
    }

    // Verify Hand Tools page opened
    public boolean isHandToolsPageOpened() 
    {
        return wait.until(ExpectedConditions.urlContains("hand-tools"));
    }

    // Click Categories → Power Tools
    public void clickPowerTools() 
    {
        clickCategoriesMenu();
        wait.until(ExpectedConditions.elementToBeClickable(powerToolsOption)).click();
    }

    // Click Power Tools checkbox (By Category filter)
    public void clickPowerToolsCheckbox() 
    {
        wait.until(ExpectedConditions.elementToBeClickable(powerToolsCheckbox)).click();
    }

    // Verify Power Tools page opened
    public boolean isPowerToolsPageOpened() 
    {
        return wait.until(ExpectedConditions.urlContains("power-tools"));
    }
}
