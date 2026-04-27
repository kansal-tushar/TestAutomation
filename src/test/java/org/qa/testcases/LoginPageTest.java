package org.qa.testcases;

import org.qa.base.TestBase;
import org.qa.pages.HomePage;
import org.qa.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.qa.base.TestBase.*;

public class LoginPageTest extends TestBase {

    LoginPage loginPage;
    HomePage homePage;

    public LoginPageTest(){
        super();
    }

    @BeforeMethod
    public void setUp(){
        initialization();
        loginPage = new LoginPage();
    }

    @DataProvider(name = "users")
    public Object[][] getUsers(){

        return new Object[][]{
                {"steriainternal","service"},
                {"police","service"},
                {"entretien","service"}
        };
    }

    @Test(dataProvider = "users")
    public void loginTest(String user,String pass){
        homePage = loginPage.login(user, pass);
        Assert.assertNotNull(homePage, "Login failed - HomePage is null");
    }

    @AfterMethod
    public void tearDown(){
        driver.quit();
    }

}
