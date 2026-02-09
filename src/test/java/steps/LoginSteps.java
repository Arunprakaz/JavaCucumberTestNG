package steps;

import Utils.DriverFactory;
import io.cucumber.java.en.*;
import java.time.Duration;

public class LoginSteps {


    public LoginSteps() {

    }



    @Given("Navigate to OrangeHRM webpage")
    public void navigate_to_orange_hrm_webpage() {


        DriverFactory.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        DriverFactory.getDriver().manage().window().maximize();


        }

    @When("Enter the {string} username and password")
    public void enter_the_username_and_password(String string) {
        DriverFactory.getDriver().get(string);
    }

    @Then("Click Login button")
    public void click_login_button() {
        System.out.println("execute line 3");
    }
}