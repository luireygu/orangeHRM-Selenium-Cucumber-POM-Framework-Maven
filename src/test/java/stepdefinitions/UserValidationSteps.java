package stepdefinitions;

import assertions.AssertionsPIM;
import flows.AddEmployeeFlow;
import flows.LoginFlow;
import flows.PIMFlow;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import utils.DriverController;

public class UserValidationSteps {

    private LoginFlow loginFlow;
    private AddEmployeeFlow addEmployeeFlow;
    private PIMFlow pimFlow;
    private AssertionsPIM assertions;

    @Given("el empleado existe")
    public void elEmpleadoExiste(){
        WebDriver driver = DriverController.getDriver();
        loginFlow = new LoginFlow(driver);
        loginFlow.loginAsAdmin();
        addEmployeeFlow = new AddEmployeeFlow(driver);
        addEmployeeFlow.clickPIM();
        pimFlow = new PIMFlow(driver);
        assertions = new AssertionsPIM(driver);
    //Login / PIM
    }
    @When("se busca por nombre o ID")
    public void seBuscarPowNombreoID(){
    // Search Employee Name
        pimFlow.searchByName();
    }
    @Then("debe aparecer en la tabla de resultados")
    public void debeAparecerEnLaTablaDeResultados(){
    // validate table
        assertions.validationResultsTableFound();
    }

    @Given("el empleado no existe")
    public void elEmpleadoNoExiste(){
        WebDriver driver = DriverController.getDriver();
        loginFlow = new LoginFlow(driver);
        loginFlow.loginAsAdmin();
        addEmployeeFlow = new AddEmployeeFlow(driver);
        addEmployeeFlow.clickPIM();
        pimFlow = new PIMFlow(driver);
        assertions = new AssertionsPIM(driver);
    }

    @When("se busca un empleado inexistente")
    public void seBuscaUnEmpleadoInexistente(){
        pimFlow.searchNoFoundByName();
    }
    @Then("debe mostrarse “No Records Found\"")
    public void debeMostrarseNoRecordsFound(){
        assertions.validationResultsTableNotFound();
    }


}
