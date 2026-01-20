package com.mystore.pageobjects;

import com.mystore.actiondriver.Action;
import com.mystore.base.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BaseClass {
     @FindBy(xpath = "//img[@alt='Cart']")
    WebElement mywishListElement;



public HomePage(WebDriver driver){

    super(driver);
    PageFactory.initElements(driver,this);
}


public boolean validateMyWishList(){
    return Action.isDisplayed(driver,mywishListElement);
}
}