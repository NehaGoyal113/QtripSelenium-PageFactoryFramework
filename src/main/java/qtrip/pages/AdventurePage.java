package qtrip.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import qtrip.base.BasePage;
import qtrip.utils.WaitUtils;

import java.util.List;

public class AdventurePage extends BasePage
{
    By filterHours =
            By.id("duration-select");

    By categoryFilter =
            By.id("category-select");

    By adventureSearch= By.id("search-adventures");


    By activityCard= By.className("activity-card");
    By activityCardDuration=
            By.xpath("//div[@class='activity-card']//div[contains(.,'Duration')]/p");
    By activityCardCategory=
            By.xpath("//*[contains(@class,'activity-card')]/preceding-sibling::div[@class='category-banner']");
    By activityCardAdventure=
            By.xpath("//*[contains(@class,'activity-card')]/div[1]/h5");
    By firstCard=By.xpath("(//*[contains(@class,'activity-card')])[1]//img");



    By clearHourFilter =
            By.xpath("//*[@onclick='clearDuration(event)']");

    By clearCategoryFilter =
            By.xpath("//*[@onclick='clearCategory(event)']");

    By clearAdventureFilter =
            By.xpath("//*[@onclick='resetAdventuresData()']");


    public void searchAdventure(String adventure) {

        WaitUtils.getWait().until(
                ExpectedConditions.visibilityOfElementLocated(
                        adventureSearch));

        driver.findElement(adventureSearch).clear();

        driver.findElement(adventureSearch)
                .sendKeys(adventure);

        WaitUtils.getWait().until(
                ExpectedConditions.numberOfElementsToBeMoreThan(
                        activityCardAdventure,
                        0));

    }

    public boolean verifyAdventure(String expectedAdventure)
    {
        WaitUtils.getWait().until(
                ExpectedConditions.visibilityOfElementLocated(
                        activityCardAdventure));

        List<WebElement> adventures =
                driver.findElements(activityCardAdventure);

        for (WebElement adventure : adventures)
        {
            String text = adventure.getText().trim();
            System.out.println("Adventure Found = " + text);

            if (text.toLowerCase().contains(expectedAdventure.toLowerCase()))
            {
                return true;
            }
        }

        return false;
    }

    public void ClickfirstAdventure()
    {
        WebElement firstAdventure =
                WaitUtils.getWait().until(
                        ExpectedConditions
                                .elementToBeClickable(firstCard));

        firstAdventure.click();
    }



    public void selectHoursFilter(String hoursRange) {

        WaitUtils.getWait().until(
                ExpectedConditions.visibilityOfElementLocated(
                        filterHours));

        Select select = new Select(
                driver.findElement(filterHours));

        select.selectByVisibleText(hoursRange);
    }

    public void selectCategoryFilter(String category) {

        WaitUtils.getWait().until(
                ExpectedConditions.visibilityOfElementLocated(
                        categoryFilter));

        Select select = new Select(
                driver.findElement(categoryFilter));

        select.selectByVisibleText(category);
    }

    public boolean verifyDurationRange(String hoursRange)
    {
        String range = hoursRange.replaceAll("[^0-9-]", "").trim();

        String[] values = range.split("-");

        int min = Integer.parseInt(values[0].trim());
        int max = Integer.parseInt(values[1].trim());

        WaitUtils.getWait().until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(activityCardDuration));

        List<WebElement> durations = driver.findElements(activityCardDuration);

        for (WebElement duration : durations)
        {
            String text = duration.getText()
                    .replaceAll("[^0-9]", "")
                    .trim();

            int acculturation = Integer.parseInt(text);

            if (acculturation < min || acculturation > max)
            {
                return false;
            }
        }

        return true;
    }

    public boolean verifyCategory(String expectedCategory) {

        WaitUtils.getWait().until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        activityCardCategory));

        List<WebElement> categories =
                driver.findElements(activityCardCategory);

        for (WebElement category : categories) {

            if (!category.getText()
                    .contains(expectedCategory)) {

                return false;
            }
        }

        return true;
    }

    public void clearFilters() {

        WaitUtils.getWait().until(
                ExpectedConditions.elementToBeClickable(clearHourFilter));
        WaitUtils.getWait().until(
                ExpectedConditions.elementToBeClickable(clearCategoryFilter));
        WaitUtils.getWait().until(
                ExpectedConditions.elementToBeClickable(clearAdventureFilter));

        driver.findElement(clearHourFilter).click();
        driver.findElement(clearCategoryFilter).click();
        driver.findElement(clearAdventureFilter).click();
    }

    public int getAdventureCount()
    {

        WaitUtils.getWait().until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        activityCard));

        List<WebElement> cards =
                driver.findElements(activityCard);

        return cards.size();
    }


}





