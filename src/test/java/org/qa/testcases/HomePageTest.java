package org.qa.testcases;

import org.qa.base.TestBase;
import org.qa.pages.HomePage;
import org.qa.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class HomePageTest extends TestBase {

    LoginPage loginPage;
    HomePage homePage;

    public HomePageTest(){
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
                {"steriainternal","service", new String[]{"alarmIcon","dpInhibesIcon","modeIcon"}},
                {"police","service", new String[]{"alarmIcon","automatismIcon","modeIcon"}},
                {"entretien","service", new String[]{"alarmIcon","dpInhibesIcon","modeIcon"}}
        };
    }

    @Test(dataProvider = "users")
    public void verifyRoleBasedIcons(String user, String pass, String[] expectedIcons){

        homePage = loginPage.login(user, pass);

        for(String icon : expectedIcons){
            Assert.assertTrue(homePage.isIconDisplayed(icon), icon + " NOT visible for user: " + user);
        }
    }

    @AfterMethod
    public void tearDown(){
        driver.quit();
    }

}
