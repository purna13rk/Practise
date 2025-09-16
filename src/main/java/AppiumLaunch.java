import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;


public class AppiumLaunch {
    static AndroidDriver androidDriver;

    public static void main(String[] args) throws MalformedURLException {

        UiAutomator2Options uiAutomator2Options = new UiAutomator2Options();
        uiAutomator2Options.setPlatformVersion("16.0");
        uiAutomator2Options.setPlatformName("Android");
        uiAutomator2Options.setDeviceName("emulator-5554");
        uiAutomator2Options.setAutomationName("UiAutomator2");
        uiAutomator2Options.setApp("C:\\Users\\Vandana\\eclipse-workspace\\SeleniumWebdriver\\src\\test\\resources\\PeopleWorks.apk");
        androidDriver = new AndroidDriver(new URL(" http://127.0.0.1:4723"), uiAutomator2Options);

        androidDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        WebDriverWait wait = new WebDriverWait(androidDriver, Duration.ofSeconds(20));
        // uiAutomator2Options.autoGrantPermissions();
        androidDriver.findElement(AppiumBy.className("android.widget.EditText")).click();

    }
}
