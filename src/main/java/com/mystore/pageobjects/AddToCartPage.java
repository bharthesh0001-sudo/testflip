package com.mystore.pageobjects;

import com.mystore.actiondriver.Action;
import org.openqa.selenium.By;
import com.mystore.base.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class AddToCartPage extends BaseClass {


   // @FindBy(xpath = "//div[@class='_1xXSeC']//a[normalize-space()='\" + size + \"']")
   // WebElement selectSize;

    @FindBy(xpath = "//button[normalize-space()='Add to cart']")
    WebElement puttingToCart;
    @FindBy(xpath = "//button[normalize-space()='GO TO CART']")
    WebElement enteringCart;
    @FindBy(xpath="//div[contains(@class,'_1AtVbE')]//a[contains(text(),'VeBNoR Solid Men Polo Neck')]")
    WebElement productInCart;
public AddToCartPage(WebDriver driver)
{  super(driver);
    PageFactory.initElements(driver,this);
}
    public void chooseSize(String size1) throws Throwable {
        WebElement sizeOption = driver.findElement(By.xpath("//div[@class='_1xXSeC']//a[normalize-space()='" + size1 + "']"));
        Action.click(driver, sizeOption);
    }

    public void addToCart() {
        puttingToCart.click();
    }
    public void goTocart(){
       enteringCart.click();
    }

    public boolean isProductInCartDisplayed() {
        return Action.isDisplayed(driver, productInCart);
    }



}
