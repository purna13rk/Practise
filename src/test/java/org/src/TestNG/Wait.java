package org.src.TestNG;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

import java.time.Duration;

public class Wait<W extends SearchContext> {
    public static void main(String[] args) {
        WebDriver driver= new ChromeDriver();
        driver.get("https://www.hyrtutorials.com/p/waits-demo.html");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//*[text()='Add Textbox2']")).click();


       /* WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(500));
        wait.until(ExpectedConditions.elementToBeClickable(By.id("txt2")));
        driver.findElement(By.id("txt2")).sendKeys("Hello");
        driver.navigate().refresh();*/
    //    Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
    //            .withTimeout(Duration. ofSeconds(30L))
       //         .pollingEvery(Duration. ofSeconds(5L))
       //         .ignoring(NoSuchElementException. class);

      //  wait1.until(ExpectedConditions.elementToBeClickable(By.id("txt2")));
        driver.findElement(By.id("txt2")).sendKeys("Hello");
    }
}
