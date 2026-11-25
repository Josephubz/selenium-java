package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class JsExecutor {

    public static void main(String[] args) {
        //ElementInterceptedException --
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        driver.get("https://testautomationpractice.blogspot.com/");

        WebElement nameField = driver.findElement(By.id("broken-links"));
        WebElement checkBox = driver.findElement(By.xpath("//input[@value='monday']"));

//        js.executeScript("arguments[0].setAttribute('value','John');", nameField); //sendKeys
//        js.executeScript("arguments[0].click()",  checkBox); //click()

        // Scroll by pixel
//        js.executeScript("window.scrollBy(0,500)");

        //scroll to elem
//        js.executeScript("arguments[0].scrollIntoView()", checkBox);
//        System.out.println(js.executeScript("return window.pageYOffset;"))
//
//        //scroll to end of page;
//        js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
//        js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");

        //zoom
        js.executeScript("document.body.style.zoom='150%';");



    }
}
