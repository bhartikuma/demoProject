package com.wipro.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import com.wipro.constants.Constants;

public class WaitUtils {

    public static WebElement waitForElement(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, 
            Duration.ofSeconds(Constants.EXPLICIT_WAIT));
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static void waitForAlert(WebDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, 
            Duration.ofSeconds(Constants.EXPLICIT_WAIT));
        wait.until(ExpectedConditions.alertIsPresent());
    }

    public static void hardWait(int seconds) throws InterruptedException {
        Thread.sleep(seconds * 1000L);
    }
}
