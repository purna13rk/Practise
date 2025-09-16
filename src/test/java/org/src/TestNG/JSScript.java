package org.src.TestNG;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JSScript {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver= new ChromeDriver();
      driver.get("https://www.facebook.com/");
       driver.get("https://www.facebook.com/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        JavascriptExecutor js= (JavascriptExecutor)driver;
        js.executeScript("document.getElementById('email').value='HYR';");
        js.executeScript("document.getElementsByName('pass')[0].value='HYR';");
        js.executeScript("document.getElementsByName('login')[0].click()");
        driver.quit();

     //   driver= new ChromeDriver();
        driver.get("https://www.hyrtutorials.com/");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        js.executeScript("window.scrollTo(0,500)");
        Thread.sleep(3000);
        js.executeScript("window.scrollBy(0,500)");
        js.executeScript("document.getElementsByClassName('ty_footer_copyright')[0].scrollIntoView();");

    }
}
