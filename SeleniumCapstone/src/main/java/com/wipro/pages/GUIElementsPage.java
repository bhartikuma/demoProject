package com.wipro.pages;

import com.wipro.utils.WaitUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.Select;

public class GUIElementsPage {

    private WebDriver driver;

    // -------- Locators (PageFactory) --------
    @FindBy(id = "Wikipedia1_wikipedia-search-input")
    private WebElement nameField;

    @FindBy(name = "Email")
    private WebElement emailField;

    @FindBy(name = "Phone")
    private WebElement phoneField;

    @FindBy(name = "Address")
    private WebElement addressField;

    @FindBy(id = "male")
    private WebElement maleRadio;

    @FindBy(id = "female")
    private WebElement femaleRadio;

    

    @FindBy(id = "monday")
    private WebElement mondayCheckbox;

    @FindBy(id = "tuesday")
    private WebElement tuesdayCheckbox;

    @FindBy(id = "wednesday")
    private WebElement wednesdayCheckbox;

    @FindBy(id = "country")
    private WebElement countryDropdown;

    @FindBy(id = "colors")
    private WebElement colorsDropdown;

    @FindBy(id = "datepicker")
    private WebElement datePicker;

    @FindBy(id = "alertBtn")
    private WebElement alertButton;

    @FindBy(id = "confirmBtn")
    private WebElement confirmButton;

    @FindBy(xpath = "//button[contains(text(),'Double-Click Me')]")
    private WebElement doubleClickButton;

    @FindBy(id = "draggable")
    private WebElement dragElement;

    @FindBy(id = "droppable")
    private WebElement dropTarget;

    // Constructor
    public GUIElementsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // -------- Actions --------

    public void enterName(String name) {
        WaitUtils.waitForElement(driver, By.id("Wikipedia1_wikipedia-search-input"));
        nameField.clear();
        nameField.sendKeys(name);
    }

    public void enterEmail(String email) {
        emailField.clear();
        emailField.sendKeys(email);
    }

    public void enterPhone(String phone) {
        phoneField.clear();
        phoneField.sendKeys(phone);
    }

    public void enterAddress(String address) {
        addressField.clear();
        addressField.sendKeys(address);
    }

    public void selectGender(String gender) {
        if (gender.equalsIgnoreCase("Male")) maleRadio.click();
        else if (gender.equalsIgnoreCase("Female")) femaleRadio.click();
    }

    public void selectDays(String... days) {
        for (String day : days) {
            switch (day.toLowerCase()) {
                case "monday":    if (!mondayCheckbox.isSelected())    mondayCheckbox.click();    break;
                case "tuesday":   if (!tuesdayCheckbox.isSelected())   tuesdayCheckbox.click();   break;
                case "wednesday": if (!wednesdayCheckbox.isSelected()) wednesdayCheckbox.click(); break;
            }
        }
    }

    public void selectCountry(String country) {
        new Select(countryDropdown).selectByVisibleText(country);
    }

    public void selectColor(String color) {
        new Select(colorsDropdown).selectByVisibleText(color);
    }

    public void enterDate(String date) {
        datePicker.clear();
        datePicker.sendKeys(date);
    }

    public void handleAlert() throws InterruptedException {
        alertButton.click();
        WaitUtils.waitForAlert(driver);
        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();
        System.out.println("Alert Text: " + alertText);
        alert.accept();
    }

    public void handleConfirmAlert(boolean accept) throws InterruptedException {
        confirmButton.click();
        WaitUtils.waitForAlert(driver);
        Alert alert = driver.switchTo().alert();
        if (accept) alert.accept();
        else alert.dismiss();
    }

    public String performDoubleClick() {
        WaitUtils.waitForElement(driver, 
            By.xpath("//button[contains(text(),'Double-Click Me')]"));
        Actions actions = new Actions(driver);
        actions.doubleClick(doubleClickButton).perform();
        
        // Get the result text that appears after double click
        try {
            Thread.sleep(1000);
            WebElement result = driver.findElement(
                By.xpath("//*[@id='dblClickMsg' or contains(@class,'dblClick')]"));
            return result.getText();
        } catch (Exception e) {
            return "double-click performed";
        }
    }

    public void performDragAndDrop() {
        WaitUtils.waitForElement(driver, By.id("draggable"));
        
        // JavaScript drag-and-drop simulation (more reliable on Chrome)
        JavascriptExecutor js = (JavascriptExecutor) driver;
        String script =
            "function simulateDragDrop(sourceNode, destinationNode) {" +
            "  var EVENT_TYPES = ['dragstart','dragenter','dragover','drop','dragend'];" +
            "  function createEvent(eventType) {" +
            "    var event = document.createEvent('CustomEvent');" +
            "    event.initCustomEvent(eventType, true, true, null);" +
            "    event.dataTransfer = { data: {}," +
            "      setData: function(type, val) { this.data[type] = val; }," +
            "      getData: function(type) { return this.data[type]; } };" +
            "    return event;" +
            "  }" +
            "  var event;" +
            "  EVENT_TYPES.forEach(function(eventType) {" +
            "    event = createEvent(eventType);" +
            "    if (eventType.includes('drag')) sourceNode.dispatchEvent(event);" +
            "    else destinationNode.dispatchEvent(event);" +
            "  });" +
            "}" +
            "simulateDragDrop(arguments[0], arguments[1]);";
        
        js.executeScript(script, dragElement, dropTarget);
    }

    public void performMouseHover(WebElement element) {
        Actions actions = new Actions(driver);
        actions.moveToElement(element).perform();
    }

    public boolean isNameFieldDisplayed() {
        return nameField.isDisplayed();
    }
}
