package utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class UIActions {
     public WebDriver driver;
     public WebDriverWait wait;

    public UIActions(WebDriver driver)
    {
        this.driver=driver;
        wait=new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public void SetInput(WebElement elm, String value) {
        try {
            wait.until(ExpectedConditions.visibilityOf(elm));
            elm.clear();
            elm.sendKeys(value);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
        public void ClickElement(WebElement elm)
        {
            try {
                wait.until(ExpectedConditions.elementToBeClickable(elm));
                elm.click();

            }
            catch (Exception e)
            {
                e.printStackTrace();
            }

    }
    public void ElementExits(WebElement elm)
    {
        try {
            wait.until(ExpectedConditions.visibilityOf(elm));
            elm.isDisplayed();

        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

    }

}
