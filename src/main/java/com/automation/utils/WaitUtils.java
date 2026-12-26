package com.automation.utils;

import com.automation.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.lang.model.element.Element;
import java.time.Duration;

public class WaitUtils {

    WebDriverWait wait;


    public WaitUtils(WebDriver driver){
        int timeout = Integer.parseInt(ConfigReader.getProperties("wait"));
        wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
    }


    public WebElement waitForVisibility(WebElement element){
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    public WebElement waitForClickable(WebElement element){
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }
}
