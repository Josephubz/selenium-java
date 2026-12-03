
package com.automation.listeners;

import com.automation.utils.ConfigReader;
import com.automation.driver.DriverManager;
import com.automation.utils.LoggingManager;
import com.automation.utils.ScreenshotManager;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import java.nio.file.Path;

public class TestListener implements ITestListener {

    private static final Logger log = LoggingManager.getLogger(TestListener.class);
    private final ScreenshotManager screenshotManager;

    public TestListener() {
        String screenshotDirectory =
                ConfigReader.getString("screenshotDirectory","target/screenshots");

        this.screenshotManager =
                new ScreenshotManager(Path.of(screenshotDirectory));
    }


    @Override
    public void onTestStart(ITestResult result) {
        String testName = getTestIdentifier(result);

        log.info("TEST STARTED: {}", testName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String testName = getTestIdentifier(result);

        log.info("TEST PASSED: {}", testName);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = getTestIdentifier(result);

        log.error("TEST FAILED: {}", testName);

        Throwable failure = result.getThrowable();
        if (failure != null) {
            log.error("Failure details:", failure);
        }

        captureFailureScreenshot(result);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String testName = getTestIdentifier(result);

        log.warn("TEST SKIPPED: {}", testName);

        Throwable reason = result.getThrowable();
        if (reason != null) {
            log.warn("Skip reason:", reason);
        }
    }

    @Override
    public void onStart(ITestContext context) {

        log.info(
                "TEST CONTEXT STARTED: {}",
                context.getName()
        );
    }

    @Override
    public void onFinish(ITestContext context) {

        log.info(
                "TEST CONTEXT FINISHED: {} | Passed: {} | Failed: {} | Skipped: {}",
                context.getName(),
                context.getPassedTests().size(),
                context.getFailedTests().size(),
                context.getSkippedTests().size()
        );
    }

    private String getTestIdentifier(ITestResult result) {

        String className = result.getTestClass()
                .getRealClass()
                .getSimpleName();

        String methodName = result.getMethod()
                .getMethodName();

        return className + "." + methodName;
    }

    private void captureFailureScreenshot(ITestResult result) {

        WebDriver driver = DriverManager.getDriver();

        String className = result.getTestClass()
                .getRealClass()
                .getSimpleName();

        String methodName = result.getMethod()
                .getMethodName();

        try {

            Path destination = screenshotManager.captureViewport(
                    driver,
                    className,
                    methodName
            );

            log.info(
                    "Screenshot saved successfully: {}",
                    destination.toAbsolutePath()
            );

        } catch (Exception e) {
            log.error(
                    "Could not capture failure screenshot for {}",
                    getTestIdentifier(result),
                    e
            );
        }
    }
}
