package login;

import base.BaseTests;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.SecureAreaPage;

import static org.testng.Assert.*;


public class LoginTests extends BaseTests {
    //this @Test helps the testng know this is a test method
    @Test
    public void testSuccessfulLogin(){
        LoginPage loginPage = homePage.clickFormAutotication();
        loginPage.setUsername("tomsmith");
        loginPage.setPassword("SuperSecretPassword!");
        SecureAreaPage secureAreaPage = loginPage.clickLoginButton();

        // if what we expect fail second parametor give this method
        assertTrue(secureAreaPage.getAlertText()
                        .contains("You logged into a secure area!"),
                "Alert message is incorect");
    }
}
