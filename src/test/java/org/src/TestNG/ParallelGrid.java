package org.src.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.net.MalformedURLException;
import java.net.URL;

public class ParallelGrid {
  public WebDriver driver;


        public void setBrowser(String browser) throws MalformedURLException {
            switch (browser){
                case"chrome":
                    ChromeOptions chromeOptions= new ChromeOptions();
                    chromeOptions.setBrowserVersion("131");
                    driver = new RemoteWebDriver(new URL( "http://192.168.0.216:4444/wd/hub"), chromeOptions);
                    break;
                case"fireFox":
                    FirefoxOptions firefoxOptions= new FirefoxOptions();
                    firefoxOptions.setBrowserVersion("");
                    driver = new FirefoxDriver(firefoxOptions);
                    break;
                case"IEBrowser":
                    EdgeOptions edgeOptions= new EdgeOptions();
                    edgeOptions.setBrowserVersion("");
                    driver= new EdgeDriver(edgeOptions);
                    break;

            }

    }



    @Parameters({"browser"})
    @BeforeTest
        public void url(@Optional("chrome") String browser) throws MalformedURLException {
        setBrowser("browser");
            driver.get("https://opensource-demo.orangehrmlive.com/");

        }

        @AfterTest
    public void killServer(){
            driver.quit();
    }
    @Test
    public void launch(){
        boolean status = driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
        Assert.assertTrue(status);
    }

}
