package com.mystore.testcases;
import com.mystore.base.BaseClass;
import com.mystore.pageobjects.AddToCartPage;
import com.mystore.pageobjects.IndexPage;
import com.mystore.pageobjects.OrderPage;
import com.mystore.pageobjects.SearchResultPage;
import org.testng.Assert;
import org.testng.annotations.Test;

    public class Addcart extends Testbase {

        @Test
        public void flipkartAddToCartTest() throws Throwable {

            IndexPage indexPage = new IndexPage(driver);


            Assert.assertTrue(indexPage.validlogo(), "Flipkart logo not displayed");


            SearchResultPage searchResultPage = indexPage.searchProduct("t shirt");


            Assert.assertTrue(
                    searchResultPage.isProductAvailable(),
                    "Product not available in search results"
            );


            AddToCartPage addToCartPage =
                    searchResultPage.clickFirstProduct();


            addToCartPage.chooseSize("M");   // M / L / XL
            addToCartPage.addToCart();
            addToCartPage.goTocart();

            // Order Page (Cart)
            OrderPage orderPage = new OrderPage(driver);

            Assert.assertTrue(
                    orderPage.validateMyCart(),
                    "My Cart page not displayed"
            );

            Assert.assertTrue(
                    orderPage.validateProductInCart(),
                    "Product not displayed in cart"
            );

            System.out.println("Quantity : " + orderPage.getQuantity());

            // Increase quantity
            orderPage.increaseQuantity();

            System.out.println("Flipkart Add To Cart Test PASSED ");
        }
    }




