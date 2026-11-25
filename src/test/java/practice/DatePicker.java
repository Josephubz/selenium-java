package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class DatePicker {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

//        driver.get("https://jqueryui.com/datepicker/");
//
//        driver.switchTo().frame(0);
//        driver.findElement(By.xpath("//input[@id='datepicker']")).click();
        int year = 2023;
        String month = "December";
        String date = "12";
//
//        while (true) {
//            int actualYear = Integer.parseInt(driver.findElement(By.className("ui-datepicker-year")).getText());
//            String actualMonth = driver.findElement(By.className("ui-datepicker-month")).getText();
//
//            if (actualYear == year && actualMonth.equals(month)) {
//                break;
//            }
//            driver.findElement(By.className("ui-datepicker-prev")).click();
//            System.out.println("Clicked");
//        }
//        driver.findElement(By.xpath("//a[@data-date='"+date+"']")).click();


        driver.get("https://testautomationpractice.blogspot.com/");
        driver.findElement(By.xpath("//input[@name='SelectedDate']")).click();
        WebElement monthPicker = driver.findElement(By.className("ui-datepicker-month"));
        Select months = new Select(monthPicker);
        months.selectByVisibleText("Dec");

        WebElement yearPicker = driver.findElement(By.className("ui-datepicker-year"));
        Select years = new Select(yearPicker);
        years.selectByVisibleText("2026");

        driver.findElement(By.xpath("//tbody//a[@data-date='27']")).click();

    }
}
