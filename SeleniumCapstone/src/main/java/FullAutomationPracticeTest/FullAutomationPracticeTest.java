package FullAutomationPracticeTest;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import java.time.Duration;
import java.util.List;

public class FullAutomationPracticeTest {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://testautomationpractice.blogspot.com/");

        // ---------- TEXT FIELDS ----------
        driver.findElement(By.id("name")).sendKeys("Bharti");
        driver.findElement(By.id("email")).sendKeys("bharti@test.com");
        driver.findElement(By.id("phone")).sendKeys("9999999999");
        driver.findElement(By.id("textarea")).sendKeys("India Automation Testing");

        // ---------- RADIO BUTTON ----------
        driver.findElement(By.id("female")).click();

        // ---------- CHECKBOX ----------
        List<WebElement> days = driver.findElements(By.xpath("//input[@type='checkbox']"));
        for(WebElement day : days){
            day.click();
        }

        // ---------- DROPDOWN ----------
        Select country = new Select(driver.findElement(By.id("country")));
        country.selectByVisibleText("India");

        // ---------- DATE PICKER ----------
        WebElement date = driver.findElement(By.id("datepicker"));
        date.click();
        date.sendKeys("07/10/2026");

        // ---------- FILE UPLOAD ----------
        driver.findElement(By.id("singleFileInput"))
        .sendKeys("C:\\Users\\sonal\\eclipse-workspace\\SeleniumCapstone\\testdata\\testfile.txt");

        driver.findElement(By.xpath("//button[text()='Upload Single File']")).click();

        // ---------- STATIC TABLE ----------
        List<WebElement> rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr"));
        System.out.println("Total rows: " + rows.size());

        for(WebElement r: rows){
            System.out.println(r.getText());
        }

        // ---------- PAGINATION TABLE ----------
        List<WebElement> pages = driver.findElements(By.xpath("//ul[@class='pagination']//li"));
        for(WebElement p: pages){
            p.click();
        }

        // ---------- ALERT ----------
        driver.findElement(By.xpath("//button[text()='Simple Alert']")).click();
        driver.switchTo().alert().accept();

        driver.findElement(By.xpath("//button[text()='Confirmation Alert']")).click();
        driver.switchTo().alert().dismiss();

        driver.findElement(By.xpath("//button[text()='Prompt Alert']")).click();
        Alert prompt = driver.switchTo().alert();
        prompt.sendKeys("Automation");
        prompt.accept();

        // ---------- NEW TAB ----------
        driver.findElement(By.xpath("//button[text()='New Tab']")).click();

        // ---------- MOUSE HOVER ----------
        Actions act = new Actions(driver);
        WebElement hover = driver.findElement(By.xpath("//button[text()='Point Me']"));
        act.moveToElement(hover).perform();

        driver.findElement(By.linkText("Mobiles")).click();

        // ---------- DOUBLE CLICK ----------
        driver.findElement(By.id("field1")).sendKeys("Hello Automation");

        WebElement copy = driver.findElement(By.xpath("//button[text()='Copy Text']"));
        act.doubleClick(copy).perform();

        // ---------- DRAG AND DROP ----------
        WebElement source = driver.findElement(By.id("draggable"));
        WebElement target = driver.findElement(By.id("droppable"));

        act.dragAndDrop(source,target).perform();

        // ---------- SLIDER ----------
        WebElement slider = driver.findElement(By.xpath("//input[@type='range']"));
        act.dragAndDropBy(slider,50,0).perform();

        // ---------- SCROLL ----------
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,3000)");

        Thread.sleep(3000);

        driver.quit();
    }
}