package org.src.TestNG;

import org.testng.annotations.*;

public class Groups {






        @BeforeClass
        public void BeforeClass() {
            System.out.println("Before Class");

        }

        @BeforeMethod
        public void BeforeMethod() {
            System.out.println("BeforeMethod");
        }

        @BeforeGroups
        public void BeforeGroups() {
            System.out.println("Before Groups");
        }

        @Test(priority = 6,groups = "smoke")
        public void Test1() {
            System.out.println("Test1");
        }

        @Test(priority = 7,groups = "smoke")
        public void Test2(){
            System.out.println("Test2");
        }
    @Test(enabled = true, groups = "smoke" )
    public void Test3(){
        System.out.println("Test3");
    }
    @Test(groups = {"smoke","regression"},priority = 0)
    public void Test4(){
        System.out.println("Test4");
    }
    @Test(priority = 1)
    public void Test5(){
        System.out.println("Test5");
    }
    @Test(priority = 2)
    public void Test6(){
        System.out.println("Test6");
    }
    @Test(priority = 5)
    public void Test7(){
        System.out.println("Test7");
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
