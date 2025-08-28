package stepdefinitions;

import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.WeatherForecastPage;

import static io.qameta.allure.Allure.step;

public class WeatherPageStep {
    WeatherForecastPage weatherForecastPage = new WeatherForecastPage();

    @Then("Then City weather page is displayed")
    public void weatherPageDisplayed(){
        step("Verify weather page is displayed");
        Assert.assertTrue(weatherForecastPage.state().waitForDisplayed(), "Weather Page is not displayed");
    }

    @Then("The city name {string} is visible weather page")
    public void verifiedPage(String city){
        step("Verify Searching result is displayed new page");
        Assert.assertTrue(weatherForecastPage.headerText().contains(city),"Search Result and weather page result is not same");
    }
}
