package steps;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.manager.SeleniumManager;

import java.time.Duration;

public class LoginSteps {
    public WebDriver driver;

    public LoginSteps() {

    }



    @Given("Navigate to OrangeHRM webpage")
    public void navigate_to_orange_hrm_webpage() {

        this.driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();
//        driver.get("https://www.google.com");

        }

    @When("Enter the {string} username and password")
    public void enter_the_username_and_password(String string) {
        driver.get(string);
    }

    @Then("Click Login button")
    public void click_login_button() {
        System.out.println("execute line 3");
        driver.close();

    }
}