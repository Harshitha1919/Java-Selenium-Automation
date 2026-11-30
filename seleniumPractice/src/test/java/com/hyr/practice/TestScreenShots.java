
package com.hyr.practice;

import java.io.File;
import java.io.FileOutputStream;
import java.util.Base64;
//
//import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeDriver;


/**
 * @author Yadagiri Reddy
 * How to capture screenshots using Selenium WebDriver?
 */

public class TestScreenShots {

    public static void main(String[] args) throws Exception {

     

        ChromeDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.google.com/");

        // 1. Using FILE

        File sourceFile = driver.getScreenshotAs(OutputType.FILE);

        File destFile = new File("./Screenshots/img1.jpg");

//        FileUtils.copyFile(sourceFile, destFile);

        System.out.println("Screenshot saved successfully using FILE");


        // 2. Using BYTES

        byte[] byteArr = driver.getScreenshotAs(OutputType.BYTES);

        File destFile2 = new File("./Screenshots/img2.jpg");

        FileOutputStream fos = new FileOutputStream(destFile2);

        fos.write(byteArr);

        fos.close();

        System.out.println("Screenshot saved successfully using BYTES");


        // 3. Using BASE64

        String base64code = driver.getScreenshotAs(OutputType.BASE64);

        byte[] byteArr2 = Base64.getDecoder().decode(base64code);

        File destFile3 = new File("./Screenshots/img3.jpg");

        FileOutputStream fos2 = new FileOutputStream(destFile3);

        fos2.write(byteArr2);

        fos2.close();

        System.out.println("Screenshot saved successfully using BASE64");

        driver.quit();
    }
}
