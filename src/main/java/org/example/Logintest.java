package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Logintest {

    public static void main(String[] args) {

        testValidUser("standard_user");
        testValidUser("problem_user");
        testValidUser("performance_glitch_user");
        testValidUser("error_user");
        testValidUser("visual_user");

        testLockedUser();
        testWrongUsername();
        testWrongPassword();
        testBothWrong();
        testEmptyUsername();
        testEmptyPassword();
        testBothEmpty();
    }

    public static WebDriver startBrowser() {
        Logger.getLogger("org.openqa.selenium.devtools").setLevel(Level.OFF);
        Logger.getLogger("org.openqa.selenium.chromium").setLevel(Level.OFF);
        System.setProperty("org.slf4j.simpleLogger.defaultLogLevel", "error");
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        return driver;
    }

    public static void testValidUser(String username) {
        WebDriver driver = startBrowser();

        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        if (driver.getCurrentUrl().contains("inventory.html")) {
            System.out.println("✅ Valid Login Passed for: " + username);
        } else {
            System.out.println("❌ Valid Login Failed for: " + username);
        }

        driver.quit();
    }

    public static void testLockedUser() {
        WebDriver driver = startBrowser();

        driver.findElement(By.id("user-name")).sendKeys("locked_out_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        String error = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();

        if (error.contains("locked out")) {
            System.out.println("✅ Locked User Test Passed");
        } else {
            System.out.println("❌ Locked User Test Failed");
        }

        driver.quit();
    }

    public static void testWrongUsername() {
        commonInvalidTest("wrong_user", "secret_sauce", "Wrong Username Test");
    }

    public static void testWrongPassword() {
        commonInvalidTest("standard_user", "wrong_pass", "Wrong Password Test");
    }

    public static void testBothWrong() {
        commonInvalidTest("wrong_user", "wrong_pass", "Both Wrong Test");
    }

    public static void testEmptyUsername() {
        commonInvalidTest("", "secret_sauce", "Empty Username Test");
    }

    public static void testEmptyPassword() {
        commonInvalidTest("standard_user", "", "Empty Password Test");
    }

    public static void testBothEmpty() {
        commonInvalidTest("", "", "Both Empty Test");
    }

    public static void commonInvalidTest(String user, String pass, String testName) {
        WebDriver driver = startBrowser();

        driver.findElement(By.id("user-name")).sendKeys(user);
        driver.findElement(By.id("password")).sendKeys(pass);
        driver.findElement(By.id("login-button")).click();

        if (driver.findElements(By.cssSelector("h3[data-test='error']")).size() > 0) {
            System.out.println("✅ " + testName + " Passed");
        } else {
            System.out.println("❌ " + testName + " Failed");
        }

        driver.quit();
    }
}