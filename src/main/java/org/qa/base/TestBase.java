package org.qa.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.qa.util.TestUtil;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

public class TestBase {

    public static WebDriver driver;
    public static Properties prop;

    public TestBase(){
        prop = new Properties();
        FileInputStream ip = null;
        try {
            ip = new FileInputStream("C:\\Users\\tkansal\\IdeaProjects\\AR-be-auto\\src\\main\\java\\org\\qa\\config\\config.properties");
            prop.load(ip);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public static void initialization(){
        String browser = prop.getProperty("browser");
        if(browser.equals("chrome")){
            System.setProperty("webdriver.chrome.driver",
                    "C:\\drivers\\chromedriver.exe");
            ChromeOptions options = new ChromeOptions();
            options.setAcceptInsecureCerts(true);
            options.addArguments("--ignore-certificate-errors");
            options.addArguments("--allow-insecure-localhost");// ✅ THIS LINE FIXES PRIVACY ERROR
            driver = new ChromeDriver(options);
        }else if(browser.equals("FF")){
            System.setProperty("webdriver.gecko.driver","C:\\drivers\\geckodriver.exe");
            driver = new FirefoxDriver();
        }
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();

        driver.manage().timeouts().pageLoadTimeout(TestUtil.PAGE_TIMEOUT_LOAD, TimeUnit.SECONDS);
        driver.manage().timeouts().implicitlyWait(TestUtil.IMPLICIT_WAIT,TimeUnit.SECONDS);

        driver.get(prop.getProperty("url"));
    }

}
