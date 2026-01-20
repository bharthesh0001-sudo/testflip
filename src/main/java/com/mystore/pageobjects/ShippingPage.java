package com.mystore.pageobjects;


import com.mystore.actiondriver.Action;
import com.mystore.base.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ShippingPage extends BaseClass {

    // Delivery address heading
    @FindBy(xpath = "//span[contains(text(),'Delivery Address')]")
    WebElement deliveryAddressText;

    // Select existing address (radio button / container)
    @FindBy(xpath = "//div[contains(@class,'_3KcLKL')]")
    WebElement selectAddress;

    // Deliver Here button
    @FindBy(xpath = "//button[contains(text(),'Deliver Here')]")
    WebElement deliverHereBtn;

    // Add new address button
    @FindBy(xpath = "//button[contains(text(),'Add New Address')]")
    WebElement addNewAddressBtn;

    // ✅ Constructor
    public ShippingPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    // Validate Shipping page is opened
    public boolean validateShippingPage() {
        return Action.isDisplayed(driver, deliveryAddressText);
    }

    // Select existing address
    public void selectExistingAddress() throws Throwable {
        Action.click(driver, selectAddress);
    }

    // Click Deliver Here
    public void clickDeliverHere() throws Throwable {
        Action.click(driver, deliverHereBtn);
    }

    // Click Add New Address
    public void clickAddNewAddress() throws Throwable {
        Action.click(driver, addNewAddressBtn);
    }
}

