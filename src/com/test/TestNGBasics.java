package com.test;

import org.testng.annotations.*;

public class TestNGBasics {
    @BeforeSuite
    public void SetReport(){
        System.out.println("Start Reporting");
    }
    @BeforeTest
    public void setEnv(){
        System.out.println("Setting up QA Environment");
    }
    @BeforeClass
    public void openBrowser(){
        System.out.println("Opening the browser");
    }
    @BeforeMethod
    public void login(){
        System.out.println("Logging to the App");
    }
    @Test
    public void selectSeat(){
        System.out.println("Seat selection");
    }
    @Test
    public void payment(){
        System.out.println("Selecting the payment method");
    }
    @AfterMethod
    public void logout(){
        System.out.println("Logout the App");
    }
    @AfterClass
    public void closeBrowser(){
        System.out.println("Close the browser");
    }
    @AfterTest
    public void closeTest(){
        System.out.println("End all test logs");
    }


}
