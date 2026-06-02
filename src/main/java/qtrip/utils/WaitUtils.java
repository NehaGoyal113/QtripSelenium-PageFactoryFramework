package qtrip.utils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import qtrip.driver.DriverManager;

public class WaitUtils {

    public static WebDriverWait getWait() {

        WebDriver driver = DriverManager.getDriver();

        return new WebDriverWait(driver, Duration.ofSeconds(30));
    }
}