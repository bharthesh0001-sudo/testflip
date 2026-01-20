package com.mystore.pageobjects;



import com.mystore.actiondriver.Action;
import com.mystore.base.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrderSummary extends BaseClass {

    // Order Summary heading
    @FindBy(xpath = "//span[contains(text(),'Order Summary')]")
    WebElement orderSummaryText;

    // Product name
    @FindBy(xpath = "//a[contains(text(),'VeBNoR')]")
    WebElement productName;

    // Delivery address section
    @FindBy(xpath = "//div[contains(text(),'Delivery Address')]")
    WebElement deliveryAddress;

    // Total payable amount
    @FindBy(xpath = "//span[contains(text(),'Total Payable')]")
    WebElement totalPayableAmount;

    // Continue / Place Order button
    @FindBy(xpath = "//button[contains(text(),'Place Order') or contains(text(),'Continue')]")
    WebElement placeOrderBtn;


    public OrderSummary(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    // Validate Order Summary page is opened
    public boolean validateOrderSummaryPage() {
        return Action.isDisplayed(driver, orderSummaryText);
    }

    // Validate product is visible
    public boolean validateProduct() {
        return Action.isDisplayed(driver, productName);
    }

    // Validate delivery address
    public boolean validateDeliveryAddress() {
        return Action.isDisplayed(driver, deliveryAddress);
    }

    // Click Place Order
    public void clickPlaceOrder() throws Throwable {
        Action.click(driver, placeOrderBtn);
    }
}

