package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import qtrip.driver.DriverManager;
import qtrip.utils.CommonUtils;
import java.util.List;


public class ReservationFlowTest extends BaseTest
{
    @Test
    public void verifyReservationFlow() {
        String email= CommonUtils.generateEmail();
        String password="Test@12345";

        //Step1
       homepage.openApplication();
       homepage.clickRegister();
       Assert.assertTrue(registerpage.isRegisterPageDisplayed());

        //step 2
        registerpage.registerUser(email,password);
        Assert.assertTrue(loginpage.isLoginPageDisplayed());
        loginpage.login(email,password);
        // Step 3
        homepage.searchCity("Beng");
        Assert.assertTrue(
                homepage.isCityPresent("Bengaluru"));

        homepage.selectCity("Bengaluru");

        adventurepage.clearFilters();
        adventurepage.searchAdventure("Fort");

        adventurepage.verifyAdventure("Fort");

        //Step 4
        adventurepage.ClickfirstAdventure();

        adventuredetailpage.reserveAdventure("Neha","06/20/2026",2);

        // Step 5
        Assert.assertTrue(adventuredetailpage
                        .isReservationSuccessful());


        // Step 6 - Open History Page
        historypage.openHistoryPage();

        // Step 7 - Verify reservation exists
        int beforeCount =
                historypage.getReservationCount();
        System.out.println(
                "Reservation Count Before Cancel = "
                        + beforeCount);
        List<String> beforeCancelIds =
                historypage.getAllTransactionIds();


        Assert.assertTrue(beforeCount > 0);

        String deletedTransactionId =
                beforeCancelIds.getFirst();

        // Step 8 - Cancel first reservation
        historypage.cancelFirstReservation();
        DriverManager.getDriver()
                .navigate()
                .refresh();
        int afterCancelCount =
                historypage.getReservationCount();
        System.out.println(
                "Reservation Count After Cancel = "
                        + afterCancelCount);



        // Step 9 - Verify reservation count reduced


        Assert.assertEquals(
                afterCancelCount,
                beforeCount- 1);

        // Step 10 - If no reservations remain,
        // verify No Reservation banner
        if(afterCancelCount == 0)
        {
            Assert.assertTrue(
                    historypage
                            .isNoReservationBannerDisplayed());
        }

        else
        {
            // Verify deleted transaction ID removed
            Assert.assertFalse(
                    historypage.isTransactionPresent(
                            deletedTransactionId));
        }


   }


    }

