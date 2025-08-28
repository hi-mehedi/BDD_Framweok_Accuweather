package stepdefinitions;

import aquality.selenium.browser.AqualityServices;
import io.cucumber.java.en.When;

import static io.qameta.allure.Allure.step;

public class BrowserSteps {
    @When("I navigate back")
    public void navigate(){
        step("Navigate Back");
        AqualityServices.getBrowser().getDriver().navigate().back();
    }
}
