package org.src.javaBasics;

import io.qameta.allure.testng.TestInstanceParameter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstClass {
    WebDriver driver;

    public static void main(String[] args) {
        System.out.println("Hello");
        FirstClass firstSession = new FirstClass();
        SecondClass secondClass = new SecondClass();
        secondClass.Test1();
        secondClass.Test2();
        SecondClass.Test3();
        firstSession.launch();
        Browser();
        int b = firstSession.sum();
        String S = firstSession.Add();
        System.out.println(b);
        System.out.println(S);
        int s1 = sum1();
        System.out.println(s1);
    }


    public void launch() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://mvnrepository.com/");

    }

    public static void Browser() {
        System.out.println("Hello123");
    }

    public int sum() {
        return 10;
    }

    public String Add() {
        return "Hello112";
    }

    public static int sum1() {
        return 100;
    }

    static {
        String s = "Hello456";
        System.out.println(s);
    }
}
