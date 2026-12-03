import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.Objects;

public class AddCartRemoveCartTest {

    WebDriver driver;

    @BeforeTest
    public void init(){
        driver = new ChromeDriver();
        driver.get("https://saucedemo.com");
    }

    @Test(priority = 1)
    public void testUserPassword() {
        try{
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

            if(Objects.requireNonNull(driver.getCurrentUrl()).contains("inventory.html")){
                System.out.println("Logged in Successfully");
            }
            else{
                System.out.println("Retry Logged in");
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }


    @Test(priority = 2)
    public void addToCartCheck(){
        if(!Objects.requireNonNull(driver.getCurrentUrl()).contains("inventory.html")){
            System.out.println("Logged Required");
            return;
        }
        try{
            Thread.sleep(1000);
            WebElement addToCartItem = driver.findElement(By.id("add-to-cart-sauce-labs-onesie"));
            addToCartItem.click();
            Thread.sleep(1000);
            WebElement shoppingCartBadge = driver.findElement(By.xpath("//span[@data-test='shopping-cart-badge']"));
            Assert.assertEquals(Integer.parseInt(shoppingCartBadge.getText()), 1,"Add to cart failed updating cart badge count");
            Thread.sleep(1000);
            WebElement removeDisplayButton = driver.findElement(By.id("remove-sauce-labs-onesie"));
            Assert.assertTrue(removeDisplayButton.isDisplayed(), "Remove button not displayed");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @Test(priority = 3)
    public void removeFromCart(){
        if(!Objects.requireNonNull(driver.getCurrentUrl()).contains("inventory.html")){
            System.out.println("Logged Required");
            return;
        }
        try{
            Thread.sleep(1000);
            WebElement shoppingCartBadge = driver.findElement(By.xpath("//span[@data-test='shopping-cart-badge']"));
            Assert.assertEquals(Integer.parseInt(shoppingCartBadge.getText()), 1,"Remove from cart failed updating cart badge count");

            WebElement removeFromCartItem = driver.findElement(By.id("remove-sauce-labs-onesie"));
            removeFromCartItem.click();
            Thread.sleep(1000);

            WebElement addToCartDisplayButton = driver.findElement(By.id("add-to-cart-sauce-labs-onesie"));
            Assert.assertTrue(addToCartDisplayButton.isDisplayed(), "Add to cart button not displayed");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @AfterTest
    public void cleanup(){
        driver.quit();
    }
}
