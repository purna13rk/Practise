package org.src.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class brokenLinks {
    public static void main(String[] args) throws IOException {
        WebDriver driver= new ChromeDriver();
        driver.get("https://www.w3.org/QA/2002/04/valid-dtd-list.html");
        driver.manage().window().maximize();
        List<WebElement> web= driver.findElements(By.tagName("a"));
        Set<String> brokenlink= new HashSet<String>();
        System.out.println(web.size());
        for(WebElement web1:web){
            String linkURL= web1.getAttribute("href");
            URL url= new URL(linkURL);
            URLConnection uc= url.openConnection();
            HttpURLConnection hc= (HttpURLConnection)uc;
            hc.setConnectTimeout(5000);
            hc.connect();;
            if(hc.getResponseCode()!=200){
                brokenlink.add(linkURL);
                hc.disconnect();
            }


            for(String bl:brokenlink){
                System.out.println(brokenlink);
            }


        }
    }

}
