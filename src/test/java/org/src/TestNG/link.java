package org.src.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class link {
   static WebDriver driver;

    public static void main(String[] args) throws InterruptedException {
        driver= new ChromeDriver();
        driver.get("https://www.flipkart.com/");
        driver.manage().window().maximize();
        Thread.sleep(1000);
        driver.findElement(By.partialLinkText("Become a")).click();

    }
}
