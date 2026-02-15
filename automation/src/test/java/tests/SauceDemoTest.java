package tests;

import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;

public class SauceDemoTest {

    WebDriver driver;
    WebDriverWait wait;

    // Slow execution helper
    public void pause(int time) throws InterruptedException {
        Thread.sleep(time);
    }

    
    @BeforeTest
    public void setup() {

        ChromeOptions options = new ChromeOptions();

        // ✅ Use fresh Chrome profile (VERY IMPORTANT)
        options.addArguments("--user-data-dir=C:/temp/selenium-profile");
        options.addArguments("--profile-directory=Default");

        // ✅ Disable notifications & password popup
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-infobars");
        options.addArguments("--disable-save-password-bubble");
        options.addArguments("--disable-features=PasswordManager");

        // ✅ Disable automation info bar (optional)
        options.setExperimentalOption("excludeSwitches",
                new String[]{"enable-automation"});

        // ✅ Turn off password manager completely
        Map<String, Object> prefs = new HashMap<>();

        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);

        options.setExperimentalOption("prefs", prefs);

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test
    public void completeOrderFlow() throws InterruptedException {

        // Open site
        driver.get("https://www.saucedemo.com/");
        pause(2000);

        // Login
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")))
                .sendKeys("standard_user");
        pause(1500);

        driver.findElement(By.id("password"))
                .sendKeys("secret_sauce");
        pause(1500);

        wait.until(ExpectedConditions.elementToBeClickable(By.id("login-button")))
                .click();
        pause(2000);

        // Add product
        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("add-to-cart-sauce-labs-backpack")))
                .click();
        pause(1500);

        // Open cart
        wait.until(ExpectedConditions.elementToBeClickable(
                By.className("shopping_cart_link")))
                .click();
        pause(2000);

        // Checkout
        wait.until(ExpectedConditions.elementToBeClickable(By.id("checkout")))
                .click();
        pause(2000);

        // Fill checkout form
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("first-name")))
                .sendKeys("MY");
        pause(1000);

        driver.findElement(By.id("last-name"))
                .sendKeys("Name");
        pause(1000);

        driver.findElement(By.id("postal-code"))
                .sendKeys("543367");
        pause(1500);

        // Continue
        wait.until(ExpectedConditions.elementToBeClickable(By.id("continue")))
                .click();
        pause(2000);

        // Finish
        wait.until(ExpectedConditions.elementToBeClickable(By.id("finish")))
                .click();
        pause(2000);

        // Back home
        wait.until(ExpectedConditions.elementToBeClickable(By.id("back-to-products")))
                .click();
        pause(2000);

        System.out.println("✅ Order completed successfully!");
    }
    
    @AfterTest
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
    
   
}
