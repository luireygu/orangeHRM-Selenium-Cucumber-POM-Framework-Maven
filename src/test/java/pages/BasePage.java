package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.DriverController;

import java.time.Duration;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver){
        this.driver =driver;
        this.wait = DriverController.getWait();
    }

    public WebElement waitElementClick(By locator){
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }
    public void sendkeys(By locator,String textSend){
        waitElementClick(locator).sendKeys(textSend);
    }
    public void click(By locator){
        waitElementClick(locator).click();
    }

}
