package org.src.TestNG;

import org.testng.annotations.*;




public class TestNGAnnotations {
    @BeforeSuite
    public void BeforeSuite() {
        System.out.println("BeforeSuite");
    }

    @BeforeTest
    public void BeforeTest() {
        System.out.println("Before Test");
    }

   /* @BeforeClass
    public void BeforeClass() {
        System.out.println("Before Class");

    }*/

    @BeforeMethod
    public void BeforeMethod() {
        System.out.println("BeforeMethod");
    }

    @BeforeGroups
    public void BeforeGroups() {
        System.out.println("Before Groups");
    }

    @Test
    public void Test() {
        System.out.println("Test");
    }

    @AfterSuite
    public void AfterSuite() {
        System.out.println("After Suite");
    }

    @AfterTest
    public void AfterTest() {
        System.out.println("After Test");
    }

    @AfterClass
    public void AfterClass() {
        System.out.println("After Class");

    }

    @AfterMethod
    public void AfterMethod() {
        System.out.println("After Method");
    }

    @AfterGroups
    public void AfterGroups() {
        System.out.println("After Groups");
    }
}
