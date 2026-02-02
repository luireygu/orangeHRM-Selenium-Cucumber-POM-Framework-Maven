package flows;

import org.openqa.selenium.WebDriver;
import pages.AddEmployeePage;
import pages.DashboardPage;
import testdata.UserAddEmployed;

public class AddEmployeeFlow {
    private DashboardPage dashboardPage;
    private AddEmployeePage addEmployeePage;

    public AddEmployeeFlow(WebDriver driver){
        this.dashboardPage = new DashboardPage(driver);
        this.addEmployeePage = new AddEmployeePage(driver);
    }
    public void clickPIM(){
        dashboardPage.clickPIM();
    }
    public void formAddEmployee(){
        addEmployeePage.addEmployee(UserAddEmployed.firstName,UserAddEmployed.middleName,UserAddEmployed.lastName,UserAddEmployed.employeeId);
    }


}
