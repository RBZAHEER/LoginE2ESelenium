package com.automation.base;

import com.automation.utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    public WebDriver driver;

    @BeforeMethod
    public void setup(){
        String browser  = ConfigReader.getProperties("browser");
        if(browser.equalsIgnoreCase("chrome")){
            driver= new ChromeDriver();
        } else {
            throw new IllegalArgumentException("Unsupported browser: " + browser);
        }

        driver.manage().window().maximize();

        String url = ConfigReader.getProperties("url");
        driver.get(url);
    }

    @AfterMethod
    public void tear(){
        if(driver !=null){
            driver.quit();
        }
    }
}
