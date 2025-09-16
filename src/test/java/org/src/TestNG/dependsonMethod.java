package org.src.TestNG;

import org.testng.annotations.*;

public class dependsonMethod {


    @Test(groups = "smoke", dependsOnMethods = "Test2")
    public void Test1() {
        System.out.println("Test1");
    }

    @Test(groups = "smoke", dependsOnMethods = "Test3")
    public void Test2() {
        System.out.println("Test2");
    }

    @Test(groups = "smoke")
    public void Test3() {
        System.out.println("Test3");
    }

    @Test(groups = {"smoke", "regression"})
    public void Test4() {
        System.out.println("Test4");
    }

    @Test()
    public void Test5() {
        System.out.println("Test5");
    }

    @Test()
    public void Test6() {
        System.out.println("Test6");
    }

    @Test()
    public void Test7() {
        System.out.println("Test7");
    }
}
