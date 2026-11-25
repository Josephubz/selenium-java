package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

public class MouseActions {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        Actions actions = new Actions(driver);

        driver.get("https://testautomationpractice.blogspot.com/");

//        WebElement pointButton = driver.findElement(By.xpath("//button[@class='dropbtn']"));
//        WebElement mobiles = driver.findElement(By.xpath("//a[normalize-space()='Mobiles']"));
//        actions.moveToElement(pointButton).moveToElement(mobiles).click().perform();

//        WebElement drag = driver.findElement(By.id("draggable"));
//        WebElement drop = driver.findElement(By.id("droppable"));
//        actions.dragAndDrop(drag, drop).perform();
//        Assert.assertEquals(drop.getText(), "Dropped!", "Text not matched!");

//        List<WebElement> left = driver.findElements(By.xpath("//div[@id='slider-range']//span"));
//        WebElement left = driver.findElement(By.xpath("//div[@id='slider-range']//span[2]"));
//        System.out.println(left.getLocation());
//        actions.dragAndDropBy(left,10,2067).perform();
//        System.out.println(left.getLocation());

//        driver.get("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/");
//        WebElement el = driver.findElement(By.xpath("//div[@id='slider-range']//span[1]"));
//        actions.dragAndDropBy(el, 150, el.getLocation().getY()).perform();

        actions.keyDown(Keys.CONTROL);
        driver.switchTo().getClass();





    }
}
