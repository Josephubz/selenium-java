
package com.automation.utils;

import org.slf4j.Logger;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

import java.util.concurrent.atomic.AtomicInteger;

public class RetryAnalyzer implements IRetryAnalyzer {

    private static final Logger log =
            LoggingManager.getLogger(RetryAnalyzer.class);

    private static final int MAX_RETRIES = ConfigReader.getInt("maxRetry",2);

    private final AtomicInteger retryCount =
            new AtomicInteger(0);


    @Override
    public boolean retry(ITestResult result) {

        int currentRetry = retryCount.getAndIncrement();

        String testName = result.getTestClass()
                .getRealClass()
                .getSimpleName()
                + "."
                + result.getMethod().getMethodName();


        if (currentRetry < MAX_RETRIES) {

            log.warn(
                    "Retrying test: {} | Retry attempt: {} of {}",
                    testName,
                    currentRetry + 1,
                    MAX_RETRIES
            );

            return true;
        }


        log.error(
                "Maximum retry limit reached for test: {} | Total retries: {}",
                testName,
                MAX_RETRIES
        );

        return false;
    }
}
