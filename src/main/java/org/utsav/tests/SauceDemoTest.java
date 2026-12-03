package org.utsav.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SauceDemoTest {

    public static void main(String... main)  {
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://saucedemo.com");

            WebElement username = driver.findElement(By.id("user-name"));
            System.out.println(username.isDisplayed());
            WebElement password = driver.findElement(By.id("password"));

            username.sendKeys("standard_user");
            Thread.sleep(1000);
            password.sendKeys("secret_sauce");
            Thread.sleep(1000);

            WebElement loginButton = driver.findElement(By.id("login-button"));

            loginButton.click();
            Thread.sleep(1000);

            if(driver.getCurrentUrl().contains("inventory.html")){
                System.out.println("Logged in Successfully");
            }
            else{
                System.out.println("Retry Logged in");
            }
        }
        catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        finally{
            driver.quit();
        }

    }
}
