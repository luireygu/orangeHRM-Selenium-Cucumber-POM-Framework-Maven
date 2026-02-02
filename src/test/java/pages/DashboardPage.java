package pages;

import org.openqa.selenium.WebDriver;
import components.ComponentDashboard;

public class DashboardPage extends BasePage{

    private ComponentDashboard componentDashboard;
    public DashboardPage(WebDriver driver){
        super(driver);
        this.componentDashboard = new ComponentDashboard(driver);

    }
    public void clickPIM(){
        componentDashboard.clickOpcPIM();
    }

}
