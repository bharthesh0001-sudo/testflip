package org.example;

import org.testng.annotations.*;

public class exxx{
    @BeforeSuite
    public void setup(){
        System.out.println("setup a ssystem property for a chrome ");
    }

    @BeforeClass
    public void launchbrowser(){
        System.out.println("launch ");
    }

    @BeforeMethod
    public void enterurl(){
        System.out.println("enter url");
    }

    @BeforeTest
    public void login(){
        System.out.println("login method ");
    }

    @Test
    public void googletitletest(){
        System.out.println("googletittle");
    }
    @AfterMethod
    public void logout(){
        System.out.println("logoutmetgod");
    }
    @AfterTest
    public void deletallcookies(){
        System.out.println("delet cookies");
    }

    @AfterClass
    public void closebrowser(){
        System.out.println("close browser");
    }

    @AfterSuite
    public void generate(){
        System.out.println("geberate test report");
    }

}
