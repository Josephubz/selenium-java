package base;


import com.automation.driver.DriverFactory;
import com.automation.driver.DriverManager;
import com.automation.utils.*;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.lang.reflect.Method;
import java.time.Duration;

public abstract class BaseTest {

    private static final Logger log =
            LoggingManager.getLogger(BaseTest.class);

    protected BaseTest() {}


    @BeforeMethod(alwaysRun = true)
    public void setUp(Method testMethod) {
        LoggingManager.setTestContext(
                testMethod.getDeclaringClass().getSimpleName(),
                testMethod.getName()
        );

        try {
            WebDriver driver = DriverFactory.createDriver();
            DriverManager.setDriver(driver);
            getDriver().get(ConfigReader.getString("url", ""));

        } catch (Exception e) {
            log.error("Test setup failed", e);
            throw e;
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {

        try {
            log.info("Starting browser cleanup");
            DriverManager.quitDriver();
            log.info("Browser cleanup completed successfully");

        } catch (RuntimeException e) {
            log.error("Browser cleanup failed", e);

        }finally {
            LoggingManager.clearTestContext();
        }
    }


    protected static WebDriver getDriver() {
        return DriverManager.getDriver();
    }

    protected static WaitManager createWaitManager() {
        return new WaitManager(getDriver());
    }

    protected static WaitManager createWaitManager(long timeout, long pollingInterval) {
        return new WaitManager(
                getDriver(),
                Duration.ofSeconds(timeout),
                Duration.ofMillis(pollingInterval)
        );
    }

}
