package components;

import org.openqa.selenium.WebDriver;
import pages.BasePage;
import locators.LocatorsLogin;

public class ComponentLogin extends BasePage {

    public ComponentLogin(WebDriver driver){
        super(driver);
    }
    public void sendUsername(String name){
        sendkeys(LocatorsLogin.username,name);
    }
    public void sendPassword(String pass){
        sendkeys(LocatorsLogin.password,pass);
    }
    public void clickbtnLogin(){
        click(LocatorsLogin.btnLogin);
    }

}
