package base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import qtrip.driver.DriverManager;
import qtrip.factories.DriverFactory;
import qtrip.pages.*;

public class BaseTest {
    protected HomePage homepage;

    protected RegisterPage registerpage;

    protected LoginPage loginpage;

    protected AdventurePage adventurepage;

    protected AdventureDetailPage adventuredetailpage;

    protected HistoryPage historypage;

    @BeforeMethod
    public void setup() {

        DriverFactory.initDriver();
        // Initialize Pages

        homepage = new HomePage();

        registerpage = new RegisterPage();

        loginpage = new LoginPage();

        adventurepage = new AdventurePage();

        adventuredetailpage= new AdventureDetailPage();

        historypage = new HistoryPage();
    }



    @AfterMethod
    public void tearDown() {

        if (DriverManager.getDriver() != null) {

            DriverManager.getDriver().quit();
            DriverManager.unload();
        }
    }


}
