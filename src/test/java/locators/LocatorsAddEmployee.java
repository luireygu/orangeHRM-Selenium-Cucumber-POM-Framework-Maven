package locators;

import org.openqa.selenium.By;

public class LocatorsAddEmployee {
    public static final By firstName = By.name("firstName");
    public static final By middleName = By.name("middleName");
    public static final By lastName = By.name("lastName");
    public static final By employeeId = By.xpath("//label[contains(., 'Employee Id')]/ancestor::div[1]/following-sibling::div//input");
    public static final By btnSave = By.xpath("//button[text()=' Save ']");
    public static final By testResult = By.xpath("//h6[contains(@class, 'oxd-text--h6') and contains(@class, '--strong')]");

}
