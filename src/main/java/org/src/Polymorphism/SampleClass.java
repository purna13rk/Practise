package org.src.Polymorphism;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.sound.midi.Soundbank;
import java.sql.Driver;
import java.time.Duration;

public class SampleClass {
    public static void main(String[] Args) {
        SampleClass sampleClass = new SampleClass();
        sampleClass.sum(10, 10);
        sampleClass.sum(10, 10, 30);
        sampleClass.sum("Purna", "Kolli");
        sampleClass.sum("Purna", "Kolli", "Reddy");
    }

    public void sum(int a, int b) {
        System.out.println(a + b);
    }

    public void sum(int a, int b, int c) {
        System.out.println(a + b + c);
    }

    public void sum(String a, String b) {
        System.out.println("Print >>" + a + b);
    }

    public void sum(String a, String b, String c) {
        System.out.println("Print >>" + a + b + c);
    }

    public void Register(String a) {
        System.out.print("Print Parent");
    }


}
