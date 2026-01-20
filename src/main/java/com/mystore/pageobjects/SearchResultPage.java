package com.mystore.pageobjects;

import com.mystore.actiondriver.Action;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SearchResultPage {
    WebDriver driver;

    @FindBy(xpath = "(//a[contains(@href,'/p/')]//img)[1]")
    WebElement productREsult;

    public SearchResultPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean isProductAvailable() throws Throwable {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(productREsult));
        return Action.isDisplayed(driver, productREsult);
    }

    public AddToCartPage clickFirstProduct() {
        Action.click(driver, productREsult);
        return new AddToCartPage(driver);
    }


}
