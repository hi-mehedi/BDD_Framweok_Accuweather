package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.ElementType;
import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.elements.interfaces.ITextBox;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class HomePage extends Form {
    private final ITextBox searchBox = getElementFactory().getTextBox(By.xpath("//input[@name='query']"), "Click Search Box");
    private final ILabel searchResultContainer = getElementFactory().getLabel(By.className("results-container"), "Results Container");
    private final ILabel currentLocationLabel = getElementFactory().getLabel(By.xpath("//span[contains(@class,'current-location-text')]"),
            "Current Location Label");
    private final IButton menuBtn = AqualityServices.getElementFactory().getButton(By.xpath("//*[@data-qa='navigationMenu']"), "Menu");

    public HomePage(){
        super(By.className("search-input"), "Home Page");
    }

    public void inputTextSearchBox(String cityName){
        searchBox.clearAndType(cityName);
    }

    public boolean isResultDisplayed(){
        return searchResultContainer.state().waitForDisplayed();
    }

    public void clickFirstResult() {
        try {
            ILabel firstResult = getResultElements().getFirst();
            firstResult.state().waitForClickable();
            firstResult.click();
        } catch (NoSuchElementException e) {
            throw new RuntimeException("No search results found to click.", e);
        }
    }

    public void clickFirstRecentRes() {
        try {
            ILabel firstResult = getRecentElements().getFirst(); // NoSuchElementException if empty
            firstResult.state().waitForClickable();
            firstResult.click();
        } catch (NoSuchElementException e) {
            throw new RuntimeException("No search results found to click.", e);
        }
    }
    public void clickSearchBox(){
        searchBox.click();
    }

    public boolean isCurrentLocationDisplayed(){
        return currentLocationLabel.state().waitForDisplayed();
    }

    public List<String> getTempDisplayed() {
        List<String> tempTexts = new ArrayList<>();
        for (ILabel label : getTempElements()) {
            tempTexts.add(label.getText());
        }
        return tempTexts;
    }

    public void clickMenuBtn(){
        menuBtn.click();
    }

    public void clickSetting(){
        getElementFactory().getButton(By.className("settings-link"),
                "Settings Button").click();
    }

    private List<ILabel> getTempElements() {
        return AqualityServices.getElementFactory().findElements(By.xpath("//span[contains(@class, 'recent-location-temp-unit')]")
                , ElementType.LABEL);
    }

    private List<ILabel> getRecentElements() {
        return AqualityServices.getElementFactory().findElements(By.xpath("//div[contains(@class, 'recent-locaton-name-wrapper')]")
                , ElementType.LABEL);
    }

    private List<ILabel> getResultElements() {
        return AqualityServices.getElementFactory().findElements(By.xpath("//div[contains(@class, 'search-bar-result') and contains(@class, 'source-radar')]")
                , ElementType.LABEL);
    }
}
