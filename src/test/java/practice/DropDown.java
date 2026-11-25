package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class DropDown {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://google.com/");

        driver.findElement(By.name("q")).click();
        System.out.println("Page title is: " + driver.findElement(By.name("q")).getText());
        driver.findElement(By.name("q")).sendKeys("Job search");
        Thread.sleep(5000);

        List<WebElement> options = driver.findElements(By.xpath("//ul[@role='listbox']/li"));
        System.out.println("Selected options are: " + options.size());

        for (WebElement option : options) {
            System.out.println("Option: " + option.getText());
            if (option.getText().equalsIgnoreCase("Job search sites")) {
                option.click();
                break;
            }
        }

        driver.quit();

    }
}
