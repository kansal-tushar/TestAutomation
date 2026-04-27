package org.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.qa.base.TestBase;

import static org.qa.base.TestBase.driver;

public class LoginPage extends TestBase {

    //Page Factor - OR

    @FindBy(id = "username")
    WebElement username;

    @FindBy(id = "password")
    WebElement password;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement loginBtn;

    //Initialize
    public LoginPage(){
        PageFactory.initElements(driver,this);
    }

    public HomePage login(String user, String pwd){
        username.sendKeys(user);
        password.sendKeys(pwd);
        loginBtn.click();
        return new HomePage();
    }

}
