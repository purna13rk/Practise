package org.src.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class dataprov {

@Test(dataProvider = "Login1")
        public void login(String username, String password) throws InterruptedException {

         WebDriver driver= new ChromeDriver();
            driver.get("https://www.saucedemo.com/v1/");
            driver.manage().window().maximize();
            driver.findElement(By.id("user-name")).sendKeys(username);
            driver.findElement(By.id("password")).sendKeys(password);
            driver.findElement(By.id("login-button")).click();
            Thread.sleep(5000);
            driver.quit();

        }
        @DataProvider(name="Login1")
       public Object[][] logindata(){
            Object[][] data= new Object[2][2];
            data[0][0]="standard_user";
            data[0][1]="secret_sauce";

            data[1][0]="locked_out_user";
            data[1][1]="secret_sauce";
            return data;
        }
    }

