package com.mystore.pageobjects;

import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountCreationPage {
WebDriver driver;
   @FindBy(xpath = "//div[@class='aHEnsO POpXL2']")
    WebElement profileInformation;
   
   public AccountCreationPage(WebDriver driver){
       this.driver=driver;
       PageFactory.initElements(driver,this);
   }
   public boolean validatedprofileinformation(){
       return profileInformation.isDisplayed();
   }



}
