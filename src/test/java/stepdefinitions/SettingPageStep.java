package stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.SettingPage;

import static io.qameta.allure.Allure.step;

public class SettingPageStep {
    SettingPage settingPage = new SettingPage();

    @Then("The settings page is displayed")
    public  void settingPageDisplayed(){
        step("Setting Page is displayed");
        Assert.assertTrue(settingPage.state().waitForDisplayed(),"Setting Page is Not displayed");
    }

    @When("I change temperature Unit {string}")
    public void changUnit(String unitValue){
        step("Select TemUnit F");
        settingPage.selectTemperatureUnit(unitValue);
    }
}
