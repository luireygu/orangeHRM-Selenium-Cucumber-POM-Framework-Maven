package flows;

import org.openqa.selenium.WebDriver;
import pages.PIMPage;

public class PIMFlow {
    private PIMPage pimPage;
    public PIMFlow(WebDriver driver){
        this.pimPage = new PIMPage(driver);
    }
    public void clickAdd(){
        pimPage.clickAddEmployed();
    }
    public void searchByName(){
        pimPage.searchByNameFound();
        pimPage.clicksearch();
    }
    public void searchNoFoundByName(){
        pimPage.searchByNameNotFound();
        pimPage.clicksearch();
    }

}
