package practice;

import net.bytebuddy.implementation.bytecode.Throw;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TakeScreen {

    public static void main(String[] args) {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        TakesScreenshot ts = (TakesScreenshot) driver;

        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("ddMMyyyy-HHmmss-SSS"));

        driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");

        // full page
//        File sourceFile = ts.getScreenshotAs(OutputType.FILE);
//        File targetFile = new File("src/test/java/practice/screenshots/"+timestamp+".png");
//        sourceFile.renameTo(targetFile);

        // Element
        File elShot = driver.findElement(By.className("new-main-popular")).getScreenshotAs(OutputType.FILE);
        File targetFile = new File("src/test/java/practice/screenshots/"+timestamp+".png");
        elShot.renameTo(targetFile);


        driver.quit();

    }
}
