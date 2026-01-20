package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Loginpage {

    WebDriver driver;



    By closeBtn = By.xpath("//button[contains(@class,'_2KpZ6l _2doB4z')]");

    public Loginpage(WebDriver driver) {
        this.driver = driver;
    }

    public void closePopup(){

            try {
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
                wait.until(ExpectedConditions.visibilityOfElementLocated(closeBtn)).click();
                System.out.println("Popup closed");
            } catch (Exception e) {
                System.out.println("Popup not displayed, continuing...");
            }
        }





    }
