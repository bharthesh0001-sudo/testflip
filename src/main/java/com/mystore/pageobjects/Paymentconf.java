package com.mystore.pageobjects;



import com.mystore.actiondriver.Action;
import com.mystore.base.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Paymentconf extends BaseClass {

    // Payment page heading
    @FindBy(xpath = "//span[contains(text(),'Payment')]")
    WebElement paymentPageText;

    // Cash on Delivery option
    @FindBy(xpath = "//div[contains(text(),'Cash on Delivery')]")
    WebElement codOption;

    // UPI option
    @FindBy(xpath = "//div[contains(text(),'UPI')]")
    WebElement upiOption;

    // Continue / Pay button
    @FindBy(xpath = "//button[contains(text(),'Continue') or contains(text(),'Pay')]")
    WebElement continueBtn;

    // Order confirmation text
    @FindBy(xpath = "//span[contains(text(),'Order placed')]")
    WebElement orderPlacedText;

    // ✅ Constructor
    public Paymentconf(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    // Validate payment page is displayed
    public boolean validatePaymentPage() {
        return Action.isDisplayed(driver, paymentPageText);
    }

    // Select Cash on Delivery
    public void selectCOD() throws Throwable {
        Action.click(driver, codOption);
    }

    // Select UPI
    public void selectUPI() throws Throwable {
        Action.click(driver, upiOption);
    }

    // Click Continue / Pay
    public void clickContinue() throws Throwable {
        Action.click(driver, continueBtn);
    }

    // Validate order placed successfully
    public boolean validateOrderPlaced() {
        return Action.isDisplayed(driver, orderPlacedText);
    }
}

