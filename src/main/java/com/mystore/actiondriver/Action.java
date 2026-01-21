package com.mystore.actiondriver;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Action {







        //  Wait until element is visible
        public static WebElement waitForElement(WebDriver driver, WebElement element) {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            return wait.until(ExpectedConditions.visibilityOf(element));
        }





        public static void click(WebDriver driver, WebElement element) {
            try {
                waitForElement(driver, element);

                new Actions(driver)
                        .moveToElement(element)
                        .click()
                        .build()
                        .perform();
            }
            catch (Exception e) {
                // JS click fallback
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].click();", element);
            }
        }

        //  Type into input field safely
        public static void type(WebDriver driver, WebElement element, String value) {
            try {
                waitForElement(driver, element);
                element.clear();
                element.sendKeys(value);
            }
            catch (Exception e) {
                // JS typing fallback
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].value='" + value + "';", element);
            }
        }

        //  Get text safely
        public static String getText(WebDriver driver, WebElement element) {
            try {
                waitForElement(driver, element);
                return element.getText();
            } catch (Exception e) {
                return "";
            }
        }

        //  Scroll to element
        public static void scrollToElement(WebDriver driver, WebElement element) {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true);", element);
        }

        //  Check if element is displayed
        public static boolean isDisplayed(WebDriver driver, WebElement element) {
            try {
                return element.isDisplayed();
            } catch (Exception e) {
                return false;
            }
        }

        //  Accept alert
        public static void acceptAlert(WebDriver driver) {
            try {
                driver.switchTo().alert().accept();
            } catch (Exception e) {
                System.out.println("No alert present");
                System.out.println("yes");
            }
        }

        //  Mouse hover (useful for Flipkart menu)
        public static void moveToElement(WebDriver driver, WebElement element) {
            new Actions(driver).moveToElement(element).build().perform();
        }
    }


