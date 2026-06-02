package qtrip.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import qtrip.base.BasePage;
import qtrip.utils.WaitUtils;

import java.util.List;

public class HomePage extends BasePage {

    By registerBtn= By.linkText("Register");
    By loginLink=By.linkText("Login Here");
    By logoutBtn = By.xpath("//*[contains(text(),'Logout')]");

    By searchBox = By.xpath("//input[@class='hero-input']");
    By noCityMessage = By.xpath("//*[contains(text(),'No City found')]");
    By cityResultsSuggestion= By.xpath("//ul[@id='results']//li");
    By firstImageCard= By.xpath("//div[1]/a/*[@class='tile']");




    public void openApplication() {

        driver.get("https://qtrip-qa-web.labs.crio.do/");
    }



    public void searchCity(String cityName)
    {
        WaitUtils.getWait().until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        driver.findElement(searchBox).clear();
        driver.findElement(searchBox).click();
        driver.findElement(searchBox).sendKeys(cityName);

    }
    public boolean isNoCityFoundDisplayed(){
        try{
            return WaitUtils.getWait().until(ExpectedConditions.visibilityOfElementLocated(noCityMessage)).isDisplayed();
        }
        catch (Exception e) {

            return false;
        }

    }

    public boolean isCityPresent(String cityName){

       List<WebElement> cities = WaitUtils.getWait().until(ExpectedConditions.visibilityOfAllElementsLocatedBy(cityResultsSuggestion));
        for (WebElement city : cities) {

            if (city.getText().contains(cityName)) {

                return true;
            }
        }
        return false;
    }

    public void selectCity(String cityName) {

        List<WebElement> cities =
                driver.findElements(cityResultsSuggestion);

        for (WebElement city : cities) {

            String text = city.getText();

            if (text.contains(cityName)) {

                city.click();

                break;
            }
        }
    }
    public void clickRegister()
    {
        driver.findElement(registerBtn).click();
    }

    public boolean isLogoutVisible() {

        try {

            return WaitUtils.getWait().until(
                            ExpectedConditions.visibilityOfElementLocated(logoutBtn))
                    .isDisplayed();

        } catch (Exception e) {

            return false;
        }
    }

    public void clickLogout() {
        WaitUtils.getWait().until(
                ExpectedConditions.visibilityOfElementLocated(logoutBtn));
        driver.findElement(logoutBtn).click();
    }

}
