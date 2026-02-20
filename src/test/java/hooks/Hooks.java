package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import utility.DriverUtil;

public class Hooks {

    private WebDriver driver;

    @Before
    public void setUp(){
        driver = DriverUtil.getDriver();
    }
    @After
    public void quitDriver(){
        DriverUtil.quitDriver();
    }

}
