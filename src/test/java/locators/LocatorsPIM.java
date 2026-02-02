package locators;

import org.openqa.selenium.By;

public class LocatorsPIM {
    public static final By addEmployed = By.xpath("//button[text()=' Add ']");
    public static final By searchEmployeeName = By.xpath("(//input[@placeholder='Type for hints...'])[1]");
    public static final By btnSearch = By.xpath("//button[text()=' Search ']");
    public static final By resultSearch = By.xpath("//div[@class='orangehrm-horizontal-padding orangehrm-vertical-padding']//span");
}
