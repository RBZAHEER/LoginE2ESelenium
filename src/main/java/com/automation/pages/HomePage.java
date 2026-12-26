package com.automation.pages;

import com.automation.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
    //Constuctor
    public HomePage(WebDriver driver){
        super(driver);
    }

    @FindBy(xpath = "//h1[@class = 'post-title']")
    public WebElement successMsg;

    @FindBy(xpath = "//a[text() = 'Log out']")
    public WebElement logoutBtn;


    //Actions
    public String successmessage(){
        return waitUtils.waitForVisibility(successMsg).getText();
    }

    public void clickLogout(){
        waitUtils.waitForClickable(logoutBtn).click();
    }
}
