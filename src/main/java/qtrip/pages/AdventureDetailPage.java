package qtrip.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import qtrip.base.BasePage;
import qtrip.utils.WaitUtils;

public class AdventureDetailPage extends BasePage {
    By nameField =
            By.name("name");

    By dateField =
            By.name("date");
    By personCount=By.name("person");

    By reserveBtn =
            By.xpath("//button[contains(text(),'Reserve')]");

    By successBanner =
            By.id("reserved-banner");


public void reserveAdventure(
        String name,
        String date,
        int count) {

    WaitUtils.getWait().until(
            ExpectedConditions.visibilityOfElementLocated(
                    nameField));

    driver.findElement(nameField).sendKeys(name);

    driver.findElement(dateField).sendKeys(date);

    driver.findElement(personCount).clear();

    driver.findElement(personCount).sendKeys(String.valueOf(count));

    driver.findElement(reserveBtn).click();
}
    public boolean isReservationSuccessful() {

        try {

            return WaitUtils.getWait().until(
                            ExpectedConditions.visibilityOfElementLocated(
                                    successBanner))
                    .isDisplayed();

        } catch (Exception _) {

            return false;
        }
    }
}