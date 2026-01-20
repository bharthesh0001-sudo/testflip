package com.mystore.pageobjects;
import com.mystore.base.BaseClass;
import com.mystore.actiondriver.Action;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class IndexPage extends BaseClass {


    @FindBy(xpath = "//div[@class='KegjBN']")
    WebElement loginBtn;
    @FindBy(xpath = "//img[@title='Flipkart']")
    WebElement mystorelogo;
    @FindBy(xpath = "//input[@placeholder='Search for Products, Brands and More']")
    WebElement searchbox;
    @FindBy(xpath = "//button[@title='Search for Products, Brands and More']//*[name()='svg']")
    WebElement Searchbutton;

    public IndexPage(WebDriver driver) {
super(driver);
        PageFactory.initElements(driver, this);

    }

    public void clickLogin() throws Throwable
    {
        Action.click(driver,loginBtn);
    }

    public boolean validLogo() throws Throwable{
       return Action.isDisplayed(driver,mystorelogo);

    }

    public String getMystoreTittle(){
       String mystoretittle= driver.getTitle();
       return mystoretittle;
    }
    public SearchResultPage searchProduct( String productName ) throws Throwable{
        Action.type( driver,searchbox, productName);
        Action.click(driver,Searchbutton);
        return new SearchResultPage(driver);
    }


}
