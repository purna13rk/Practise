package org.src.inheritance;


import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class Waits extends ParentClass {
    public static void main(String[] args) throws IOException {
        int a = 10;
        ChromeDriver driver = new ChromeDriver();

        driver.get("https://www.hyrtutorials.com/p/waits-demo.html");
		/*driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
		driver.manage().window().maximize();
		Thread.sleep(5000);
        driver.findElement(By.id("btn1")).click();
        Thread.sleep(5000);
        driver.findElement(By.id("txt1")).sendKeys("ABC");
        driver.navigate().refresh();*/
        //Thread.sleep(5000);
        //Thread.sleep(5000);
        driver.findElement(By.id("btn2")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));
        wait.until(ExpectedConditions.elementToBeClickable(By.id("txt2")));
        driver.findElement(By.id("txt2")).sendKeys("DEF");
        File scr = driver.getScreenshotAs(OutputType.FILE);
        File destfile = new File("C:\\Users\\Vandana\\eclipse-workspace\\SeleniumWebdriver\\src\\test12.jpg");
        FileHandler.copy(scr, destfile);
        // System.out.println("Hello");
        Waits waits = new Waits();
        waits.sample123();
        waits.sample1();

    }

    public void sample123() {
        System.out.println("Hello");
        super.login();
        super.Register();


    }

    public void sample1() {
        this.sample123();

    }
}