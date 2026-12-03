package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import exceptions.InvalidLoginException;
import pages.LoginPage;

public class LoginTest {

    public static void main(String[] args) throws InterruptedException {

        // Open Browser
        WebDriver driver = new ChromeDriver();

        Thread.sleep(3000);

        driver.manage().window().maximize();

        // Open Website
        driver.get("https://www.saucedemo.com/");

        Thread.sleep(3000);

        // Create LoginPage object
        LoginPage lp = new LoginPage(driver);
        try {

            lp.enterUsername("standard_user");

            lp.enterPassword("secret_sauce9");

            lp.clickLogin();

            lp.verifyLogin();

            System.out.println("Login Successful");

        }
        catch (InvalidLoginException e) {

            System.out.println("Login Failed: " + e.getMessage());

        }
        catch (Exception e) {

            System.out.println("Other Error: " + e.getMessage());

        }
        finally {

            driver.quit();

        }

        
        

        // Close Browser
   
    }
}

