package assertions;


import components.ComponentDashboard;
import org.openqa.selenium.WebDriver;


public class AssertionsDashboard  {

    private  BaseAssertions assertionsBase;
    private  ComponentDashboard componentDashboard;

    public AssertionsDashboard (WebDriver driver){
        this.assertionsBase = new BaseAssertions();
        this.componentDashboard = new ComponentDashboard(driver);
    }
    public void validateDashboardIsDisplayed(){
        assertionsBase.assertionDisplayed(componentDashboard.dashboardDisplayed(),"El dashboard no se visualizó correctamente");
    }

}
