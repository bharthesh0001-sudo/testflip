package com.mystore.pageobjects;



import com.mystore.actiondriver.Action;
import com.mystore.base.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

    public class OrderConfirm extends BaseClass {

        // Order confirmation heading
        @FindBy(xpath = "//span[contains(text(),'Order Summary')]")
        WebElement orderSummaryText;

        // Delivery address section
        @FindBy(xpath = "//div[contains(text(),'Delivery Address')]")
        WebElement deliveryAddress;

        // Place Order button
        @FindBy(xpath = "//button[contains(text(),'Place Order')]")
        WebElement placeOrderBtn;

        // Total price
        @FindBy(xpath = "//span[contains(text(),'Total Amount')]")
        WebElement totalAmount;

        // ✅ Constructor
        public OrderConfirm(WebDriver driver) {
            super(driver);
            PageFactory.initElements(driver, this);
        }

        // Validate order summary page
        public boolean validateOrderConfirmPage() {
            return Action.isDisplayed(driver, orderSummaryText);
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




