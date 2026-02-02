package flows;

import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import testdata.Users;

public class LoginFlow {

    private LoginPage loginPage;

    public LoginFlow(WebDriver driver){

        this.loginPage = new LoginPage(driver);
    }
    public void loginAsAdmin(){

        loginPage.login(Users.ADMIN_USER, Users.ADMIN_PASSWORD);
    }

}
