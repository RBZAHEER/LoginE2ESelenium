
package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.HomePage;
import com.automation.pages.LoginPage;
import com.automation.utils.ExcelReader;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @DataProvider(name = "loginDataProvider")
    public Object[][] loginDataProvider() {

        return ExcelReader.readExcel(
                "src/main/resources/testdata/logindata.xlsx",
                "Workbook"
        );
    }

    @Test(dataProvider = "loginDataProvider")
    public void verifyLoginWithExcelData(
            String testCaseID,
            String username,
            String password,
            String expectedResult) {

        LoginPage lp = new LoginPage(driver);

        // Perform login
        lp.login(username, password);

        String actualResult;

        if (expectedResult.equals("Logged In Successfully")) {

            HomePage hp = new HomePage(driver);

            actualResult = hp.successmessage();

        } else {

            actualResult = lp.getErrorMsg();
        }

        // Verify expected and actual result
        Assert.assertEquals(
                actualResult,
                expectedResult,
                "Test failed for Test Case: " + testCaseID
        );
    }
}
