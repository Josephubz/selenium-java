package practice;

import core.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.time.Duration;
import java.util.List;

public class BrokenLinks {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get(ConfigReader.getString("url",""));

        List<WebElement> links = driver.findElements(By.tagName("a"));

        for(WebElement link : links){

            String href = link.getAttribute("href");

            if(href==null || href.isEmpty()){
                System.out.println("No href found");
                continue;
            }

            try {
                URL url = new URL(href);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection(); //open connection
                connection.connect(); // Send request

                if (connection.getResponseCode() >= 400) {
                    System.out.println("Bad Request: "+connection.getURL().toString());
                } else {
                    System.out.println("Success");
                }
            } catch (Exception e) {
            }
        }

        driver.quit();

    }
}
