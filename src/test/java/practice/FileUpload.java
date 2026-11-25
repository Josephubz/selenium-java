package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class FileUpload {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");

        driver.findElement(By.xpath("//input[@id='filesToUpload']"))
                .sendKeys("'C:\\Users\\QA_Emgineer\\Downloads\\text.txt'");

    }
}
