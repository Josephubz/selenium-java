package tests;


import core.*;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.lang.reflect.Method;
import java.nio.file.Path;
import java.time.Duration;

public abstract class BaseTest {

    private static final Logger log =
            LoggingManager.getLogger(BaseTest.class);

    protected BaseTest() {}

    private static final ScreenshotManager SCREENSHOT_MANAGER =
            new ScreenshotManager(Path.of(
                    ConfigReader.getString("screenshotDirectory", "target/screenshots")
            ));

    @BeforeMethod(alwaysRun = true)
    public void setUp(Method testMethod) {
        LoggingManager.setTestContext(
                testMethod.getDeclaringClass().getSimpleName(),
                testMethod.getName()
        );

        log.info("========== TEST STARTED ==========");

        try {
            WebDriver driver = DriverFactory.createDriver();
            DriverManager.setDriver(driver);
            getDriver().get(ConfigReader.getString("url", ""));

            log.info("Browser session initialized");
        } catch (Exception e) {
            log.error("Test setup failed", e);

            throw e;
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {

//        if (result.getStatus() == ITestResult.FAILURE) {
//            captureFailureScreenshot(result);
//        }
//
//        DriverManager.quitDriver();
        try {
            switch (result.getStatus()) {

                case ITestResult.SUCCESS ->
                        log.info("========== TEST PASSED ==========");

                case ITestResult.FAILURE -> {
                    log.error(
                            "========== TEST FAILED ==========",
                            result.getThrowable()
                    );
                    captureFailureScreenshot(result);
                }

                case ITestResult.SKIP ->
                        log.warn(
                                "========== TEST SKIPPED ==========",
                                result.getThrowable()
                        );

                default ->
                        log.info(
                                "Test finished with status: {}",
                                result.getStatus()
                        );
            }

        } finally {

            try {
                DriverManager.quitDriver();

                log.debug("Browser cleanup completed");
            } catch (RuntimeException e) {
                log.error("Browser cleanup failed", e);
                throw e;

            } finally {
                LoggingManager.clearTestContext();
            }
        }
    }

    private void captureFailureScreenshot(ITestResult result) {

        String testClass = result.getTestClass()
                .getRealClass()
                .getSimpleName();

        String testMethod = result.getMethod()
                .getMethodName();

        try {
            SCREENSHOT_MANAGER.captureViewport(
                    getDriver(),
                    testClass,
                    testMethod
            );
        } catch (Exception e) {
            throw new IllegalStateException("Screenshot capture failed", e);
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
