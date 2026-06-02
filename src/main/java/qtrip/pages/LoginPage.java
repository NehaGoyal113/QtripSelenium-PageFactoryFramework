package qtrip.pages;

import org.openqa.selenium.By;

import org.openqa.selenium.support.ui.ExpectedConditions;
import qtrip.base.BasePage;
import qtrip.utils.WaitUtils;

public class LoginPage extends BasePage {


    By emailField = By.id("floatingInput");
    By passwordField = By.id("floatingPassword");
    By loginBtn = By.xpath("//button[text()='Login to QTrip']");


    public void login(String email, String password) {

        driver.findElement(emailField).clear();
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);

        driver.findElement(loginBtn).click();
    }

    public boolean isLoginPageDisplayed() {
        WaitUtils.getWait().until(ExpectedConditions.urlContains("login"));
        return driver.getCurrentUrl().contains("login");
    }
}
