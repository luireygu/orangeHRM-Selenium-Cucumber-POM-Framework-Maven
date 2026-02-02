package assertions;

import components.ComponentAddEmployee;
import components.ComponentDashboard;
import org.openqa.selenium.WebDriver;

import static testdata.UserAddEmployed.fullName;

public class AssertionsAddEmployee {

    private  BaseAssertions assertionsBase;
    private ComponentAddEmployee componentAddEmployee;

    public AssertionsAddEmployee (WebDriver driver){
        this.assertionsBase = new BaseAssertions();
        this.componentAddEmployee = new ComponentAddEmployee(driver);
    }
    public void addedUsernameValidation (){

        String currentValue = componentAddEmployee.getTextNameEmployee();
        System.out.println("- Esperado: '" + fullName + "'");
        System.out.println("- Obtenido: '" + currentValue + "'");
        assertionsBase.assertionText(fullName,currentValue);
    }


}
