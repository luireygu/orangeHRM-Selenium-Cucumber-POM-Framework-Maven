package stepdefinitions;

import assertions.AssertionsAddEmployee;
import assertions.AssertionsDashboard;
import flows.AddEmployeeFlow;
import flows.LoginFlow;
import flows.PIMFlow;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import utils.DriverController;

public class RegistroUsuSteps {
    private LoginFlow loginFlow;
    private AddEmployeeFlow addEmployeeFlow;
    private PIMFlow pimFlow;
    private AssertionsAddEmployee assertions;

/*
    Given el usuario está autenticado
    When navega a PIM → Add Employee
    And registra un empleado con datos válidos
    Then el empleado debe crearse correctamente

 */
    @Given("el usuario está autenticado")
    public void elUsuarioEstaAutenticado(){
        WebDriver driver = DriverController.getDriver();
        loginFlow = new LoginFlow(driver);
        loginFlow.loginAsAdmin();
        addEmployeeFlow = new AddEmployeeFlow(driver);
        pimFlow = new PIMFlow(driver);
        assertions = new AssertionsAddEmployee(driver);


    }
    @When("navega a PIM → Add Employee")
    public void nagegaToaPIMAddEmployeed(){
        addEmployeeFlow.clickPIM();
        pimFlow.clickAdd();
    }
    @And("registra un empleado con datos válidos")
    public void registraUnEmpleadoConDatosValidos(){
        addEmployeeFlow.formAddEmployee();
    }
    @Then("el empleado debe crearse correctamente")
    public void elEmpleadoDebeCrearseCorrectamente(){
        assertions.addedUsernameValidation();
    }


}
