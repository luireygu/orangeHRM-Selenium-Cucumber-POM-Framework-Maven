package assertions;

import components.ComponentPIM;
import org.openqa.selenium.WebDriver;

public class AssertionsPIM {
    private  BaseAssertions assertionsBase;
    private ComponentPIM componentPIM;

    public AssertionsPIM (WebDriver driver){
        this.assertionsBase = new BaseAssertions();
        this.componentPIM = new ComponentPIM(driver);
    }

    public void validationResultsTableFound(){
        String expectedValue = "Records Found";
        String currentValue = componentPIM.getTextResultTable(expectedValue);
        assertionsBase.assertionContains(currentValue,expectedValue);
    }
    public void validationResultsTableNotFound(){
        String expectedValue = "No Records Found";
        String currentValue = componentPIM.getTextResultTable(expectedValue);
        System.out.println("expected  " + expectedValue);
        System.out.println("current  " + currentValue);
        assertionsBase.assertionText(currentValue,expectedValue);
    }
}
