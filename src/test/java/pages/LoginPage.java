package pages;

import org.openqa.selenium.WebDriver;
import components.ComponentLogin;

public class LoginPage extends BasePage{
    private final ComponentLogin componentLogin;

    public LoginPage(WebDriver driver){
        super(driver);
        this.componentLogin = new ComponentLogin(driver);
    }
    public void login (String user,String pass){
        componentLogin.sendUsername(user);
        componentLogin.sendPassword(pass);
        componentLogin.clickbtnLogin();
    }

}
