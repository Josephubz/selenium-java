
package core;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;

import java.util.Objects;

public final class LoggingManager {

    private static final String TEST_CLASS_KEY = "testClass";
    private static final String TEST_METHOD_KEY = "testMethod";


    // Prevent object creation
    private LoggingManager() {
    }


    // ==================================
    // LOGGER CREATION
    // ==================================

    public static Logger getLogger(Class<?> clazz) {

        Objects.requireNonNull(
                clazz,
                "Logger class cannot be null"
        );

        return LoggerFactory.getLogger(clazz);
    }


    // ==================================
    // TEST CONTEXT
    // ==================================

    public static void setTestContext(
            String testClass,
            String testMethod
    ) {

        Objects.requireNonNull(testClass);
        Objects.requireNonNull(testMethod);

        MDC.put(TEST_CLASS_KEY, testClass);

        MDC.put(TEST_METHOD_KEY, testMethod);
    }


    // ==================================
    // CLEAN TEST CONTEXT
    // ==================================

    public static void clearTestContext() {

        MDC.remove(TEST_CLASS_KEY);

        MDC.remove(TEST_METHOD_KEY);
    }
}
