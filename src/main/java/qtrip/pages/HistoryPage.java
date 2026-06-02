package qtrip.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import qtrip.base.BasePage;
import qtrip.utils.WaitUtils;

import java.util.ArrayList;
import java.util.List;

public class HistoryPage extends BasePage {

    By historyBtn =
            By.linkText("Reservations");

    By transactionIds =
            By.xpath("//tbody[@id='reservation-table']//th");

    By cancellations =
            By.xpath("//button[contains(text(),'Cancel')]");

    By noReservationBanner =
            By.id("no-reservation-banner");


    By homeLink = By.linkText("Home");


    public void openHistoryPage() {

        WaitUtils.getWait().until(
                ExpectedConditions.elementToBeClickable(
                        historyBtn));

        driver.findElement(historyBtn)
                .click();
    }


    public List<String> getAllTransactionIds() {
        WaitUtils.getWait().until(
                ExpectedConditions.or(

                        ExpectedConditions.presenceOfElementLocated(
                                By.id("reservation-table")),

                        ExpectedConditions.visibilityOfElementLocated(
                                noReservationBanner)
                ));

        List<WebElement> transactions =
                driver.findElements(transactionIds);

        List<String> ids =
                new ArrayList<>();

        for (WebElement transaction : transactions) {
            ids.add(transaction.getText().trim());
        }

        return ids;
    }

    public int getReservationCount() {
        WaitUtils.getWait().until(
                ExpectedConditions.or(

                        ExpectedConditions.presenceOfElementLocated(
                                By.id("reservation-table")),

                        ExpectedConditions.visibilityOfElementLocated(
                                noReservationBanner)
                ));

        return driver.findElements(transactionIds)
                .size();
    }

    public void cancelFirstReservation() {
        WaitUtils.getWait().until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        cancellations));

        List<WebElement> cancelList =
                driver.findElements(cancellations);

        WebElement firstButton =
                cancelList.getFirst();

        firstButton.click();

        WaitUtils.getWait().until(
                ExpectedConditions.stalenessOf(
                        firstButton));
    }

    public boolean isNoReservationBannerDisplayed() {
        WaitUtils.getWait().until(
                ExpectedConditions.visibilityOfElementLocated(
                        noReservationBanner));

        return driver.findElement(noReservationBanner)
                .isDisplayed();
    }

    public boolean isTransactionPresent(
            String transactionId) {
        return getAllTransactionIds()
                .contains(transactionId);
    }


}
