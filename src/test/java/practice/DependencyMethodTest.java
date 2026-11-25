package practice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependencyMethodTest {

    @Test(priority=1, groups = {"sanity"})
    void openApp() {
        System.out.println("Opening app");
        Assert.fail("Test failed");
    }

    @Test(priority=2, dependsOnMethods ={"openApp"}, groups = {"sanity"})
    void login() {
        System.out.println("Login");
        Assert.assertTrue(true);
    }

    @Test(priority=3, groups = {"regression"})
    void search() {
        Assert.assertTrue(true);
    }

    @Test(priority=4, groups = {"regression"})
    void advSearch() {
        Assert.assertTrue(true);
    }

    @Test(priority=5, groups = {"regression", "foo"})
    void logout() {
        Assert.assertTrue(true);
    }
}
