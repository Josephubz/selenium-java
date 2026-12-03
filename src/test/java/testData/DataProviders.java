package testData;


import org.testng.annotations.DataProvider;

public class DataProviders {

    @DataProvider(name = "loginData")
    public static Object[][] getLoginData(){

        return new Object[][]{
                {
                        "Admin",
                        "admin123",
                        true
                },

                {
                        "Admin",
                        "Wrong123",
                        false
                },

                {
                        "wrong@test.com",
                        "admin123",
                        false
                }
        };
    }

    @DataProvider(name = "emptyLoginData")
    public static Object[][] getEmptyLoginData(){

        return new Object[][]{
                {
                        "",
                        "",
                        "both"
                },

                {
                        "",
                        "admin123",
                        "username"
                },

                {
                        "Admin",
                        "",
                        "password"
                },
        };
    }

}
