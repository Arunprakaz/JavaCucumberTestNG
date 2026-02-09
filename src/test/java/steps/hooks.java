package steps;

import Utils.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class hooks {

    @Before
    public void setUp() {
        WebDriver driver = new ChromeDriver();
        DriverFactory.setDriver(driver);
    }

    @After
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
