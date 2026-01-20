package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class pageobjects {
    WebDriver driver;
    //constructor
    public pageobjects (WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver,this);

    }
    //loctors

     @FindBy(xpath = "//span[normalize-space()='My Account']")
     WebElement myAccount;

    @FindBy(xpath = "//a[text()='Register']")
    WebElement register;

    //action methods

    public void  clickmyAccount()  {
      //  driver.findElement(By.xpath("")).click();
        myAccount.click();
    }

    public void  clickRegister()  {
        //  driver.findElement(By.xpath("")).click();
        register.click();
    }

}
