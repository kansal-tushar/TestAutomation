package org.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.qa.base.TestBase;

public class HomePage extends TestBase {

    @FindBy(xpath = "//img[contains(@src,'AlarmListe')]")
    WebElement alarmIcon;

    @FindBy(xpath = "//img[contains(@src,'AlarmUnterdruecktListe')]")
    WebElement dpInhibesIcon;

    @FindBy(xpath = "//img[contains(@src,'automatism')]")
    WebElement automatismIcon;

    @FindBy(xpath = "//*[@id[contains(., 'SACHAnlageAR')]]")
    WebElement modeIcon;

    public HomePage(){
        PageFactory.initElements(driver, this);
    }

    public boolean isIconDisplayed(String iconName){

        switch(iconName){

            case "alarmIcon":
                return alarmIcon.isDisplayed();

            case "dpInhibesIcon":
                return dpInhibesIcon.isDisplayed();

            case "modeIcon":
                return modeIcon.isDisplayed();

            case "automatismIcon":
                return automatismIcon.isDisplayed();

            default:
                return false;
        }
    }
}
