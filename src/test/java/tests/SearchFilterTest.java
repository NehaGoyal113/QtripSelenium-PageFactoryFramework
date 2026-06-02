package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;


public class SearchFilterTest extends BaseTest {
    @Test
    public void verifySearchAndFilters() {



        // Step 1
        homepage.openApplication();

        // Step 2
        homepage.searchCity("XYZ");
        Assert.assertTrue(
                homepage.isNoCityFoundDisplayed());
        // Step 4
        homepage.searchCity("Beng");


        Assert.assertTrue(
                homepage.isCityPresent("Bengaluru"));

    //Select City
        // Step 6
        homepage.selectCity("Bengaluru");
        // Step 7
        adventurepage.selectHoursFilter("2-6 Hours");

        // Step 8
        Assert.assertTrue(adventurepage.verifyDurationRange("2-6 Hours"));

        //step 9 10
        adventurepage.selectCategoryFilter("Cycling Routes");
        Assert.assertTrue(adventurepage.verifyCategory("Cycling"));

        //step 11, 12
        adventurepage.clearFilters();




    }
}