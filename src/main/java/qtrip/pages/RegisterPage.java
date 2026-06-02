package qtrip.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import qtrip.base.BasePage;
import qtrip.utils.WaitUtils;

public class RegisterPage extends BasePage {


    By emailField = By.id("floatingInput");
    By passwordField = By.id("floatingPassword");
    By confirmPassword = By.name("confirmpassword");
    By registerNowBtn = By.xpath("//button[text()='Register Now']");
    public boolean isRegisterPageDisplayed() {

        WaitUtils.getWait().until(ExpectedConditions.urlContains("register"));

        return driver.getCurrentUrl().contains("register");
    }

    public void registerUser(String email, String password) {
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(confirmPassword).sendKeys(password);
        driver.findElement(registerNowBtn).click();

    }

}
