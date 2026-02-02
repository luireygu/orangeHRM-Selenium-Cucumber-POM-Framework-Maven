package stepdefinitions;

import flows.LoginFlow;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import utils.DriverController;
import assertions.AssertionsDashboard;

public class LoginSteps {

    private AssertionsDashboard assertions;
    private LoginFlow loginFlow;


    @Given("el usuario está en la página de login")
    public void elUsuarioEstaEnlaPaginaDeLogin() {
        WebDriver driver = DriverController.getDriver();
        loginFlow = new LoginFlow(driver);
        assertions = new AssertionsDashboard(driver);
    }

    @When("ingresa credenciales válidas")
    public void ingresaCredencialesValidas() {
        loginFlow.loginAsAdmin();
    }

    @Then("debe visualizar el dashboard")
    public void debeVisualizarElDashboard() {

        assertions.validateDashboardIsDisplayed();
    }
}
