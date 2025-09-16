package org.src.inheritance;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static java.lang.Thread.sleep;

public class locator {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.w3schools.com/");
        //driver.findElement(By.xpath("/html/body/div[2]/div/nav/a[2]")).click();
        driver.findElement(By.xpath("//*[@title='Exercises and Quizzes']")).click();
        Thread.sleep(5000);
        driver.findElement(By.xpath("//*[text()='Sign In']")).click();
        driver.findElement(By.xpath("//*[@class='tnb-button-light' and @role='button']")).click();
    }
}
