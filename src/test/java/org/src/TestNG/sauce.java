package org.src.TestNG;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.*;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.beans.PropertyChangeListener;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.*;
import java.util.ArrayList;

public class sauce {
   AndroidDriver driver;

    @Test
    public void login() throws MalformedURLException {
        UiAutomator2Options uiAutomator2Options = new UiAutomator2Options();
        uiAutomator2Options.setDeviceName("emulator-5554");
        uiAutomator2Options.setAutomationName("UiAutomator2");
        uiAutomator2Options.setPlatformName("android");
        uiAutomator2Options.setApp("C:\\Users\\Vandana\\Downloads\\Android.SauceLabs.Mobile.Sample.app.2.7.1.apk");
        uiAutomator2Options.setPlatformVersion("16.0");
        uiAutomator2Options.setAppPackage("com.swaglabsmobileapp.MainActivity");
        driver= new AndroidDriver(new URL("http://127.0.0.1:4723"),uiAutomator2Options);

      //  driver = new ChromeDriver();
     //   driver.get("https://www.saucedemo.com/v1/");
     //   driver.findElement(By.id("user-name")).sendKeys("standard_user");
       // driver.findElement(By.id("password")).sendKeys("secret_sauce");
        //driver.findElement(By.id("login-button")).click();

        }
    }









