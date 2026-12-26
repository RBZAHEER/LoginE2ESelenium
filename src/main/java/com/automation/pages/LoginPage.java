
package com.automation.pages;

import com.automation.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    @FindBy(id = "username")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "submit")
    private WebElement loginButton;

    @FindBy(id = "error")
    private WebElement errorMessage;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void setUsername(String username) {
        waitUtils.waitForVisibility(usernameField).clear();
        usernameField.sendKeys(username);
    }

    public void setPassword(String password) {
        waitUtils.waitForVisibility(passwordField).clear();
        passwordField.sendKeys(password);
    }

    public void clickLoginButton() {
        waitUtils.waitForClickable(loginButton).click();
    }

    public void login(String username, String password) {
        setUsername(username);
        setPassword(password);
        clickLoginButton();
    }
    public String getErrorMsg(){
        return waitUtils.waitForVisibility(errorMessage).getText();
    }
}
