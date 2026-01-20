package com.mystore.pageobjects;

import com.mystore.base.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

    public class loginPage extends BaseClass {



        public loginPage(WebDriver driver) {
            super(driver);
            PageFactory.initElements(driver, this);
        }

        // Mobile number input
        @FindBy(css = "input[class='c3Bd2c yXUQVt']")
        WebElement mobileNumber;

        //  Request OTP button
        @FindBy(xpath = "//button[contains(text(),'Request OTP')]")
        WebElement requestOtpBtn;

        //  OTP input box
        @FindBy(xpath = "//input[@type='text' and @maxlength='6']")
        WebElement otpBox;

        //  Verify button
        @FindBy(xpath = "//button[contains(text(),'Verify')]")
        WebElement verifyBtn;

        // Actions
        public void enterMobile(String mobile) {
            mobileNumber.sendKeys(mobile);
        }

        public void clickRequestOtp() {
            requestOtpBtn.click();
        }

        public void enterOtp(String otp) {
            otpBox.sendKeys(otp);
        }

        public void clickVerify() {
            verifyBtn.click();
        }
    }





