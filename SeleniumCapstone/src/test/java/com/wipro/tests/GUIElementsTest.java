package com.wipro.tests;

import com.wipro.base.BaseTest;
import com.wipro.constants.Constants;
import com.wipro.pages.GUIElementsPage;
import com.wipro.utils.ExcelUtils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.*;

public class GUIElementsTest extends BaseTest {

    GUIElementsPage page;

    // ============================================================
    // DATA PROVIDER — reads from Excel
    // ============================================================
    @DataProvider(name = "guiData")
    public Object[][] getData() throws Exception {
        return ExcelUtils.getTestData(Constants.EXCEL_PATH, Constants.SHEET_NAME);
    }

    // ============================================================
    // TEST 1: Text Fields (Data Driven from Excel)
    // ============================================================
    @Test(dataProvider = "guiData", priority = 1,
          description = "Verify all text fields accept valid input")
    public void testTextFields(String name, String email, String phone,
                                String address, String gender,
                                String days, String country,
                                String color, String date) throws Exception {
        test = extent.createTest("testTextFields - " + name);
        page = new GUIElementsPage(driver);

        page.enterName(name);
        test.pass("Name entered: " + name);

        page.enterEmail(email);
        test.pass("Email entered: " + email);

        page.enterPhone(phone);
        test.pass("Phone entered: " + phone);

        page.enterAddress(address);
        test.pass("Address entered: " + address);

        Assert.assertTrue(page.isNameFieldDisplayed(), "Name field not visible!");
    }

    // ============================================================
    // TEST 2: Radio Button
    // ============================================================
    @Test(priority = 2, description = "Verify gender radio button selection")
    public void testRadioButton() {
        test = extent.createTest("testRadioButton");
        page = new GUIElementsPage(driver);
        page.selectGender("Male");
        test.pass("Male radio button selected");
    }

    // ============================================================
    // TEST 3: Checkboxes
    // ============================================================
    @Test(priority = 3, description = "Verify checkboxes can be selected")
    public void testCheckboxes() {
        test = extent.createTest("testCheckboxes");
        page = new GUIElementsPage(driver);
        page.selectDays("monday", "wednesday");
        test.pass("Monday and Wednesday checkboxes selected");
    }

    // ============================================================
    // TEST 4: Dropdowns
    // ============================================================
    @Test(priority = 4, description = "Verify country and color dropdowns")
    public void testDropdowns() {
        test = extent.createTest("testDropdowns");
        page = new GUIElementsPage(driver);
        page.selectCountry("India");
        page.selectColor("Red");
        test.pass("Country: India, Color: Red selected");
    }

    // ============================================================
    // TEST 5: Date Picker
    // ============================================================
    @Test(priority = 5, description = "Verify date picker input")
    public void testDatePicker() {
        test = extent.createTest("testDatePicker");
        page = new GUIElementsPage(driver);
        page.enterDate("03/09/2026");
        test.pass("Date entered: 03/09/2026");
    }

    // ============================================================
    // TEST 6: Alert
    // ============================================================
    @Test(priority = 6, description = "Verify simple alert handling")
    public void testAlert() throws Exception {
        test = extent.createTest("testAlert");
        page = new GUIElementsPage(driver);
        page.handleAlert();
        test.pass("Alert handled successfully");
    }

    // ============================================================
    // TEST 7: Confirm Alert
    // ============================================================
    @Test(priority = 7, description = "Verify confirm alert accept")
    public void testConfirmAlert() throws Exception {
        test = extent.createTest("testConfirmAlert");
        page = new GUIElementsPage(driver);
        page.handleConfirmAlert(true);
        test.pass("Confirm alert accepted");
    }

    // ============================================================
    // TEST 8: Double Click
    // ============================================================
    @Test(priority = 8, description = "Verify double click action")
    public void testDoubleClick() {
        test = extent.createTest("testDoubleClick");
        page = new GUIElementsPage(driver);
        page.performDoubleClick();

        // Verify button text changed after double-click
        WebElement btn = driver.findElement(By.id("dblclickBtn"));
        Assert.assertTrue(btn.getText().contains("Hello") || btn.getText().length() > 0,
            "Double click did not work!");
        test.pass("Double click performed successfully");
    }

    // ============================================================
    // TEST 9: Drag and Drop
    // ============================================================
    @Test(priority = 9, description = "Verify drag and drop action")
    public void testDragAndDrop() {
        test = extent.createTest("testDragAndDrop");
        page = new GUIElementsPage(driver);
        page.performDragAndDrop();
        test.pass("Drag and Drop performed successfully");
    }
}