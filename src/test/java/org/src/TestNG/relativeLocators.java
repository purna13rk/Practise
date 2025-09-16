package org.src.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class relativeLocators {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/");
        driver.manage().window().maximize();
        Thread.sleep(5000);
        WebElement password= driver.findElement(By.xpath("//*[@name='password']"));
        WebElement username= driver.findElement(RelativeLocator.with(By.tagName("input")).above(password));
        username.sendKeys("admin");
        password.sendKeys("admin123");
        driver.findElement(RelativeLocator.with(By.tagName("button")).near(password)).click();
        /*WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(""));*/

    }
}
