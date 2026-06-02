package qtrip.factories;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;
import qtrip.driver.DriverManager;

public class DriverFactory {


    public static void initDriver() {

        WebDriverManager.chromedriver().setup();

        DriverManager.setDriver(new ChromeDriver());

        DriverManager.getDriver().manage().window().maximize();
    }
}
