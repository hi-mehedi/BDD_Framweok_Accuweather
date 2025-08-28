package pages;

import aquality.selenium.elements.interfaces.ITextBox;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class WeatherForecastPage extends Form {
    private final ITextBox header = getElementFactory().getTextBox(By.className("header-loc"), "Get Header Text");

    public WeatherForecastPage(){
            super(By.className("subnav-items"), "Weather Forecast Page");
    }

    public String headerText(){
        return header.getText();
    }
}
