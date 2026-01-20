package com.mystore.testcases;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

    public class Testbase {

        protected WebDriver driver;

        @BeforeMethod
        public void setup() {

            ChromeOptions options = new ChromeOptions();
            options.addArguments("--disable-blink-features=AutomationControlled");
            options.addArguments("--remote-allow-origins=*");

            driver = new ChromeDriver(options);
            driver.manage().window().maximize();
            driver.get("https://www.flipkart.com");
        }

        @AfterMethod
        public void tearDown() {
            driver.quit();
        }
    }


