package tests;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import qtrip.utils.CommonUtils;

public class UserOnboardingTest extends BaseTest {
    @Test
    public void VerifyRegistrationLogin()
    {
        String email= CommonUtils.generateEmail();
        String password="Test@12345";


        homepage.openApplication();
        homepage.clickRegister();
        Assert.assertTrue(registerpage.isRegisterPageDisplayed());
        registerpage.registerUser(email,password);

        Assert.assertTrue(loginpage.isLoginPageDisplayed());
        loginpage.login(email,password);
        Assert.assertTrue( homepage.isLogoutVisible());

        // Step 9
        homepage.clickLogout();

        // Step 10
        Assert.assertFalse(homepage.isLogoutVisible());

    }

}
