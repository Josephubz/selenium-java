package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class Tables {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

//        driver.get("https://testautomationpractice.blogspot.com/");
//        List<WebElement> table = driver.findElements(By.xpath("//table[@name='BookTable']//tr"));

        /*2.
        driver.get("https://blazedemo.com/");

        driver.findElement(By.xpath("//input[@type='submit']")).click();


        List<WebElement> prices = driver.findElements(By.xpath("//tbody//td[6]"));

        Double lowestPrice = Double.MAX_VALUE;
        for(WebElement e:prices){
            double price = Double.parseDouble(e.getText().split("\\$")[1]);
            System.out.println(price);
            if(price < lowestPrice){
                lowestPrice = price;
            }
        }
            System.out.println(lowestPrice);

         */

//        driver.get("https://demo.opencart.com/TlbeVW/index.php?route=common/login");
        driver.get("https://testautomationpractice.blogspot.com/");

        int pages = driver.findElements(By.xpath("//ul[@class='pagination']//li")).size();

        for (int i = 1; i <= pages; i++) {
            WebElement page = driver.findElement(By.xpath("//ul[@class='pagination']//li["+i+"]"));

            if(i>1) {
                page.click();
            }

            int rows = driver.findElements(By.xpath("//table[@id='productTable']//tbody//tr")).size();
            for (int j = 1; j <= rows; j++) {
                String name = driver.findElement(By.xpath("//table[@id='productTable']//tbody//tr["+j+"]//td[2]")).getText();
                System.out.println(name);
                driver.findElement(By.xpath("//table[@id='productTable']//tbody//tr["+j+"]//input")).click();
            }
            Thread.sleep(3000);

        }
    }




//        driver.quit();
}
