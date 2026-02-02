package components;

import org.openqa.selenium.WebDriver;
import pages.BasePage;
import locators.LocatorsDashboard;

public class ComponentDashboard extends BasePage {
    public ComponentDashboard(WebDriver driver){
        super(driver);
    }

    public Boolean dashboardDisplayed(){
        return waitElementClick(LocatorsDashboard.tittleDashboard).isDisplayed();
    }
    public void clickOpcPIM(){
        click(LocatorsDashboard.opcPIM);
    }

}
