package hooks;

import aquality.selenium.browser.AqualityServices;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.EnvDataReader;

import static aquality.selenium.browser.AqualityServices.getBrowser;
import static io.qameta.allure.Allure.step;

public class Hooks {
    @Before
    public void setup() {
        step("Maximize Browser");
        getBrowser().maximize();
        step("Get Link from getHost");
        getBrowser().goTo(EnvDataReader.getEnvData().getHost());
    }

    @After
    public void teardown() {
        if (AqualityServices.isBrowserStarted()) {
            step("Browser close");
            getBrowser().quit();
        }
    }
}
