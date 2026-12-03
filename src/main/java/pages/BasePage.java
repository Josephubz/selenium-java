
package pages;

import com.automation.utils.LoggingManager;
import com.automation.utils.WaitManager;
import org.openqa.selenium.*;
import org.slf4j.Logger;

import java.util.Objects;

public abstract class BasePage {

    private static final Logger log = LoggingManager.getLogger(BasePage.class);
    protected final WebDriver driver;
    private final WaitManager waitManager;
//    private final JavascriptExecutor js;


    protected BasePage(WebDriver driver, WaitManager waitManager) {
        this.driver = Objects.requireNonNull(driver,"WebDriver cannot be null");
        this.waitManager = Objects.requireNonNull(waitManager, "WaitManager cannot be null");
    }


    protected WebElement waitForVisible(By locator) {
        return waitManager.untilVisible(locator);
    }

    protected WebElement waitForClickable(By locator) {
        return waitManager.untilClickable(locator);
    }

    protected void waitForInvisibility(By locator) {
        waitManager.untilInvisible(locator);
    }

    protected void click(By locator) {
        log.debug(
                "Page={} Clicking element: {}",
                getClass().getSimpleName(),
                locator
        );

        waitForClickable(locator).click();

        log.debug(
                "Page={} Click completed: {}",
                getClass().getSimpleName(),
                locator
        );
    }

//    protected void jsClick(By locator) {
//        WebElement element = waitForVisible(locator);
//        js.executeScript("arguments[0].click();", element);
//    }

    protected void type(By locator, String text) {
        Objects.requireNonNull(text, "Input text cannot be null");

        log.debug(
                "Page={} Typing into element: {}",
                getClass().getSimpleName(),
                locator
        );

        WebElement element = waitForVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(By locator) {
        return waitForVisible(locator).getText();
    }

    protected String getAttribute(By locator, String attributeName) {
        return waitForVisible(locator).getAttribute(attributeName);
    }

    protected boolean isVisible(By locator) {
        try {
            waitForVisible(locator);
            return true;

        } catch (TimeoutException e) {
            return false;
        }
    }

    protected boolean isEnabled(By locator) {
        return waitForVisible(locator).isEnabled();
    }

    protected void acceptAlert() {
        waitManager.untilAlertPresent().accept();
    }

    public void waitForUrlContains(String url) {
        waitManager.untilUrlContains(url);
    }

}
