package qtrip.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import qtrip.driver.DriverManager;


public class BasePage {

    protected WebDriver driver;
    //Step1
    public BasePage() {

        this.driver = DriverManager.getDriver();
        PageFactory.initElements(driver, this);
    }
}