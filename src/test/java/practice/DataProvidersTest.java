package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;

public class DataProvidersTest {

    WebDriver driver;

    @BeforeClass
    void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterClass
    void tearDown() {
        driver.quit();
    }

    @Test(dataProvider = "login")
    void loginTest(String username,String password, boolean result) {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        WebElement usernameInput = driver.findElement(By.name("username"));
        WebElement passwordInput = driver.findElement(By.name("password"));
        WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));

        usernameInput.sendKeys(username);
        passwordInput.sendKeys(password);
        loginButton.click();

        if (result) {
            boolean dashboard = driver.findElement(By.xpath("//h6[normalize-space()='Dashboard']")).isDisplayed();
            Assert.assertTrue(dashboard);
        } else {
            String alertText = driver.findElement(By.xpath("//div[@role='alert']")).getText();
            Assert.assertEquals(alertText, "Invalid credentials");
        }


    }

    @DataProvider(name = "login")
    public Object[][] loginData() {
        return new Object[][] {
                {"admin", "admin", false},
                {"user", "user", false},
                {"Admin", "password", false},
                {"Admin", "admin123", true},
        };
    }
}
