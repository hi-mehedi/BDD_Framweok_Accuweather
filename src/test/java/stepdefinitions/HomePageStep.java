package stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.HomePage;
import pages.WeatherForecastPage;

import static io.qameta.allure.Allure.step;

public class HomePageStep {
    HomePage homePage = new HomePage();
    WeatherForecastPage weatherForecastPage = new WeatherForecastPage();

    @When("I search city {string}")
    public void inputCity(String cityName){
        step("Type city :" + cityName );
        homePage.inputTextSearchBox(cityName);

        if(cityName.equalsIgnoreCase("London")) {
            step("Waiting For Result Item");
            homePage.isResultDisplayed();
        }
    }

    @Then("Result items is displayed")
    public void displayedResultItem(){
        step("Result Items Displayed");
        Assert.assertTrue( homePage.isResultDisplayed(), "Result Item not displayed");
    }

    @When("I Click first result")
    public void clickFirstRes(){
        step("Click First result Item");
        homePage.clickFirstResult();
        weatherForecastPage.state().waitForDisplayed();
    }

    @Then("Main page is Displayed")
    public void mainPageDisplayed(){
        step("Main Page displayed");
        Assert.assertTrue(homePage.state().waitForDisplayed(), "Main Page is displayed");
    }

    @When("I Click first city in recent result")
    public void firstRecentRes(){
        step("Click first recent result");
        homePage.clickFirstRecentRes();
    }

    @When("I want click search result")
    public void clickSearchBox(){
        step("Click search Box");
        homePage.clickSearchBox();
    }

    @Then("Current location label is displayed")
    public void currentLocationDisplayed(){
        step("Current Location Displayed");
        Assert.assertTrue(homePage.isCurrentLocationDisplayed(), "Current Locator Not displayed");
    }

    @Then("The temperature should be indicated in Metric {string}")
    public void verifyTemUnitIsCelsius(String unitTem){
        step("Verify TemUnit is :" +unitTem);
        Assert.assertTrue(homePage.getTempDisplayed().contains(unitTem), "Temperature unit is not displayed as" +unitTem);
    }

    @When("I click Menu Button")
    public void clickMenu(){
        step("Click Menu Button");
        homePage.clickMenuBtn();
    }

    @When("I Click Setting Link")
    public void ClickSettingLink(){
        step("Click Settings");
        homePage.clickSetting();
    }
}
