package pages;

import org.openqa.selenium.WebDriver;
import components.ComponentPIM;
import testdata.UserAddEmployed;

public class PIMPage extends BasePage{
    private ComponentPIM componentPIM;

    public PIMPage(WebDriver driver){
        super(driver);
        this.componentPIM = new ComponentPIM(driver);
    }
    public void clickAddEmployed(){
        componentPIM.clickAddEmployed();
    }

    public void searchByNameFound(){
        componentPIM.sendNameEmployeeSearch(UserAddEmployed.fullName);
    }
    public void searchByNameNotFound(){
        componentPIM.sendNameEmployeeSearch(UserAddEmployed.nameNoFound);
    }
    public void clicksearch(){
        componentPIM.clickSearch();
    }


}
