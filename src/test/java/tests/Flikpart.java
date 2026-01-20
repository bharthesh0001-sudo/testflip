package tests;

import base.Baseclass;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import pages.Loginpage;
import pages.Searchpage;

public class Flikpart extends Baseclass {

    @Test
    public void flipkartTest() throws InterruptedException {
        Loginpage popup = new Loginpage(driver);
        popup.closePopup();

        Thread.sleep(2000);

        Searchpage home = new Searchpage(driver);
        home.searchProduct("iPhone 15");
    }


    }





