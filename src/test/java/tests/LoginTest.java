package tests;

import base.BaseTest;
import com.automation.utils.ConfigReader;
import org.testng.Assert;
import pages.DashboardPage;
import pages.LoginPage;

import org.testng.annotations.Test;
import testData.DataProviders;

public class LoginTest extends BaseTest {

    @Test (dataProvider = "loginData", dataProviderClass = DataProviders.class)
    public void loginTest(String username, String password, boolean status) {

        LoginPage loginPage = new LoginPage(getDriver(), createWaitManager());

        loginPage.login(username, password);

        if (status) {
            DashboardPage dashboardPage = new DashboardPage(getDriver(), createWaitManager());
            Assert.assertTrue(dashboardPage.isDashboardVisible(), "Dashboard is not visible");
        } else {
            String expectedErrorMessage = "Invalid credentials";
            String actualErrorMessage= loginPage.getErrorMessage();
            Assert.assertEquals(actualErrorMessage, expectedErrorMessage, "Error message not matches");
        }

    }

    @Test(dataProvider = "emptyLoginData",  dataProviderClass = DataProviders.class)
    public void errorMessageVisibilityTest(String username, String password, String whichField) {

        LoginPage loginPage = new LoginPage(getDriver(), createWaitManager());

        loginPage.login(username, password);

        switch (whichField) {
            case "username" -> {
                String usernameErrorMessage = loginPage.getUsernameInputErrorMessage();
                Assert.assertEquals(usernameErrorMessage, "Required",  "Username input error message not matches");

            }
            case "password" -> {
                String passwordErrorMessage = loginPage.getPasswordInputErrorMessage();
                Assert.assertEquals(passwordErrorMessage, "Required",  "Password input error message not matches");

            }
            case "both" -> {
                String usernameErrorMessage = loginPage.getUsernameInputErrorMessage();
                String passwordErrorMessage = loginPage.getPasswordInputErrorMessage();

                Assert.assertEquals(usernameErrorMessage, "Required",  "Username input error message not matches");
                Assert.assertEquals(passwordErrorMessage, "Required",  "Password input error message not matches");
            }
            default -> throw new IllegalArgumentException(
                    "Unsupported field: " + whichField
            );
        }
    }

    @Test
    public void logoutTest(){

        LoginPage loginPage = new LoginPage(getDriver(), createWaitManager());
        loginPage.login(ConfigReader.getUsername(), ConfigReader.getPassword());

        DashboardPage dashboardPage = new DashboardPage(getDriver(), createWaitManager());
        Assert.assertTrue(dashboardPage.isDashboardVisible(), "Dashboard is not visible");

        dashboardPage.clickLogoutButton();
        loginPage.waitForUrlContains("/auth/login");
        String currentUrl = getDriver().getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/auth/login"), "Should be redirected to login page");
    }

}
