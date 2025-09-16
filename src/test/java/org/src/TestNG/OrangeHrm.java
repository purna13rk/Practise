package org.src.TestNG;

import com.sun.source.tree.CatchTree;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;

public class OrangeHrm {
    WebDriver driver;

   /* @BeforeTest
    public void OrangeHRM() throws InterruptedException {
        driver = new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/");
       // driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        Thread.sleep(10000);

    }*/

    @Test(priority = 1)
    void testLogo() {

        boolean status = driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
        Assert.assertTrue(status);
    }

    @Test(priority = 2)
   public void testUrl() {

            Assert.assertEquals(driver.getCurrentUrl(), "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");


    }

    @Test(priority = 3,dependsOnMethods = "testUrl")
    void getTitle() {
        Assert.assertEquals(driver.getTitle(), "OrangeHRM");
    }

    @AfterTest
    void close(){
        driver.quit();
    }



    }

