package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.ConfigReader;
import utils.DriverController;

public class Hooks {
    @Before
    public void setup(){
        DriverController.initDriver();
        DriverController.getDriver().get(ConfigReader.getProperty("baseUrl"));

    }
    @After
    public void tearDown(){
        DriverController.quitDriver();
    }
}
