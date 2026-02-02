package assertions;




import org.junit.jupiter.api.Assertions;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class BaseAssertions  {
    public void assertionDisplayed(Boolean value, String message){
        assertTrue(value, message);
    }
    public void assertionText(String currentValue ,String expectedValue){
        Assertions.assertEquals(currentValue,expectedValue,"Los datos nos son iguales");
    }
    public void assertionContains(String currentValue ,String expectedValue){
        Assertions.assertTrue(currentValue.contains(expectedValue));
    }
}
