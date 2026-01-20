package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Searchpage {

    WebDriver driver;
    By searchBox = By.name("q");
    By searchBtn = By.xpath("//button[@type='submit']");

    public Searchpage(WebDriver driver) {
        this.driver = driver;
    }

    public void searchProduct(String product) {
        driver.findElement(searchBox).sendKeys(product);
        driver.findElement(searchBtn).click();
    }}



