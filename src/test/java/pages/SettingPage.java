package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.IComboBox;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class SettingPage extends Form {
    private final IComboBox selectDrop = AqualityServices.getElementFactory().getComboBox(By.id("unit"), "Select Menu");
    public SettingPage(){
        super(By.id("locale"), "Setting Page");
    }
    public void selectTemperatureUnit(String unitValue) {
        selectDrop.selectByValue(unitValue);
    }
}
