
package com.hyr.practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;



public class TestFrames {

    public static void main(String[] args) throws Exception {

     

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.hyrtutorials.com/p/frames-practice.html");

        driver.findElement(By.id("name")).sendKeys("Text1");

        // Main document

        driver.switchTo().frame("frm1"); // Frame 1

        Select courseName_dd = new Select(driver.findElement(By.id("course")));

        courseName_dd.selectByVisibleText("Java");

        driver.switchTo().frame("frm2"); // Frame 2

        driver.findElement(By.id("firstName")).sendKeys("Yadagiri");

        driver.switchTo().defaultContent(); // Main document

        driver.switchTo().frame("frm3"); // Frame 3

        courseName_dd = new Select(driver.findElement(By.id("course")));

        courseName_dd.selectByVisibleText("Dot Net");

        driver.switchTo().defaultContent(); // Main document

        driver.findElement(By.id("name")).clear();

        driver.findElement(By.id("name")).sendKeys("Text2");

        Thread.sleep(3000);

        driver.quit();
    }
}
