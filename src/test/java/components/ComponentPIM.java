package components;

import locators.LocatorsAddEmployee;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.BasePage;
import locators.LocatorsPIM;

import java.util.regex.Pattern;

public class ComponentPIM extends BasePage {

    public ComponentPIM(WebDriver driver){
        super(driver);
    }
    public void clickAddEmployed(){
        click(LocatorsPIM.addEmployed);
    }

    public void sendNameEmployeeSearch(String texto){
        sendkeys(LocatorsPIM.searchEmployeeName,texto);
    }
    public void clickSearch(){
        click(LocatorsPIM.btnSearch);
    }
    public String getTextResultTable(String expectedValue){
        wait.until(ExpectedConditions.textToBePresentInElement(waitElementClick(LocatorsPIM.resultSearch), expectedValue));
        //wait.until(ExpectedConditions.textMatches(LocatorsPIM.resultSearch, Pattern.compile(".+")));
        return waitElementClick(LocatorsPIM.resultSearch).getText();

    }

}
