package com.mystore.pageobjects;


import com.mystore.actiondriver.Action;
import com.mystore.base.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrderPage extends BaseClass {

        //  Cart page title / order page header
        @FindBy(xpath = "//span[contains(text(),'My Cart')]")
        WebElement myCartText;

        //  Product name in cart
        @FindBy(xpath = "//a[contains(text(),'VeBNoR')]")
        WebElement productName;

        // Product image
        @FindBy(xpath = "//img[contains(@src,'flixcart')]")
        WebElement productImage;

        //  Quantity input box
        @FindBy(xpath = "//input[@class='j93Ywx']")
        WebElement quantityBox;

        //  Increase quantity
        @FindBy(xpath = "//button[text()=' + ']")
        WebElement increaseQty;

        //  Decrease quantity
        @FindBy(xpath = "//button[text()=' – ']")
        WebElement decreaseQty;

        //  Remove button
        @FindBy(xpath = "//div[text()='Remove']")
        WebElement removeBtn;

        //  Constructor
        public OrderPage(WebDriver driver) {
            super(driver);
            PageFactory.initElements(driver, this);
        }

        // Validate cart page is displayed
        public boolean validateMyCart() {
            return Action.isDisplayed(driver, myCartText);
        }

        //  Validate product is displayed in cart
        public boolean validateProductInCart() {
            return Action.isDisplayed(driver, productName);
        }

        //  Get quantity
        public String getQuantity() {
            return quantityBox.getAttribute("value");
        }

        //  Increase quantity
        public void increaseQuantity() throws Throwable {
            Action.click(driver, increaseQty);
        }

        //  Decrease quantity
        public void decreaseQuantity() throws Throwable {
            Action.click(driver, decreaseQty);
        }

        //  Remove product
        public void removeProduct() throws Throwable {
            Action.click(driver, removeBtn);
        }
    }





