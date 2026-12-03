package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pages.LoginPage;
import pages.HomePage;

public class TestHome {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");

        // Login Page
        LoginPage lp = new LoginPage(driver);

        lp.enterUsername("standard_user");
        lp.enterPassword("secret_sauce");
        lp.clickLogin();
       

        // Home Page
        HomePage home = new HomePage(driver);

        System.out.println("Page Title: " + home.getPageTitle());

        System.out.println("Total Products: " + home.getTotalproduct());

        System.out.println("Product Names: " + home.getProductNames());
        System.out.println("Product Prices: " + home.getProductPrices());
        home.getproductAndPrices();
        home.addBackpackToCart();
       
        System.out.println("Products in cart " + home.getCartCount());
        home.openCart();
       
        Thread.sleep(2000);
       
        driver.quit();
    }
}