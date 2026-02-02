package components;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.BasePage;
import locators.LocatorsAddEmployee;

import java.util.regex.Pattern;

public class ComponentAddEmployee extends BasePage {


    public ComponentAddEmployee(WebDriver driver){
        super(driver);

    }
    public void sendtextFirstName(String firstname){
        sendkeys(LocatorsAddEmployee.firstName,firstname);
    }
    public void sendMiddleName(String middlename){
        sendkeys(LocatorsAddEmployee.middleName,middlename);
    }
    public void sendLastName(String lastname){
        sendkeys(LocatorsAddEmployee.lastName,lastname);
    }
    public void sendEmployeeId(String employeeid){
        sendkeys(LocatorsAddEmployee.employeeId,employeeid);
    }
    public void waitLoaderDisappear(By locator) {
        //wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("oxd-form-loader")));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("oxd-form-loader")));

    }

    public void clickSave(){
        waitLoaderDisappear(LocatorsAddEmployee.btnSave);
        click(LocatorsAddEmployee.btnSave);
    }
    public String getTextNameEmployee(){
        wait.until(ExpectedConditions.textMatches(LocatorsAddEmployee.testResult, Pattern.compile(".+")));
        return waitElementClick(LocatorsAddEmployee.testResult).getText();

    }

}
