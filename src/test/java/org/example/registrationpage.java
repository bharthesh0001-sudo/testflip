package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class registrationpage {


        WebDriver driver;
        //constructor
        public registrationpage (WebDriver driver){
            this.driver=driver;
            PageFactory.initElements(driver,this);

        }

        //locaters

 @FindBy(xpath = "//input[@id='input-firstname']")
    WebElement firstname;

  @FindBy(xpath = "//input[@id='input-lastname']")
  WebElement lastname;

  @FindBy(css="#input-email")
    WebElement telephone;

  @FindBy(xpath = "//input[@id='input-password']")
    WebElement confirmedPassword;
  @FindBy(xpath = "//input[@name='agree']")
    WebElement policy;
  @FindBy(css = "input[value='continue']")
    WebElement continueBtn;
  @FindBy(xpath = "//h1[normalize-space()='your Account Has Been Created!']")
    WebElement msgconfirmation;


  //action methods
    public void setFirstname(String myFname ){
        firstname.sendKeys(myFname);
    }
    public void setLastname(String mylname ){
        lastname.sendKeys(mylname);
    }

    public void setTelephone(String mytelephonel ){
        telephone.sendKeys(mytelephonel);
    }

    public void setConfirmedPassword(String mypass ){
        confirmedPassword.sendKeys(mypass);
    }
     public void checkPolicy(){
        policy.click();
     }

public void  clickContinue(){
        continueBtn.click();
}


 public String getconfirmationMsg(){
        try {


          return  msgconfirmation.getText();
        }catch (Exception e){
            return e.getMessage();
        }

}




}
