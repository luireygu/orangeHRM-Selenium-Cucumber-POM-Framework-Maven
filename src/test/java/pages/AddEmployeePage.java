package pages;

import org.openqa.selenium.WebDriver;
import components.ComponentAddEmployee;

public class AddEmployeePage extends BasePage{
    private ComponentAddEmployee componentAddEmployee;

    public AddEmployeePage(WebDriver driver){
        super(driver);
        this.componentAddEmployee = new ComponentAddEmployee(driver);
    }
    public void addEmployee(String firstname, String middleName,String lastName,String employeeId){
        componentAddEmployee.sendtextFirstName(firstname);
        componentAddEmployee.sendMiddleName(middleName);
        componentAddEmployee.sendLastName(lastName);
        componentAddEmployee.sendEmployeeId(employeeId);
        componentAddEmployee.clickSave();
    }


}
