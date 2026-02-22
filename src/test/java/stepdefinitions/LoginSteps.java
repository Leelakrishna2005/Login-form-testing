package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.Assert;

public class LoginSteps {

    public static WebDriver driver;

    @Given("User is on login page")
    public void user_is_on_login_page() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/login");
    }

    @When("User enters {string} and {string}")
    public void user_enters_credentials(String username, String password) {
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
    }

    @And("Click login button")
    public void click_login_button() {
        driver.findElement(By.cssSelector("button[type='submit']")).click();
    }

    @Then("User should see {string}")
    public void user_should_see_message(String expectedMessage) {

        String actualMessage = driver.findElement(By.id("flash")).getText();

        if (expectedMessage.equals("Invalid Login")) {
            // Force failure for invalid cases
            Assert.assertTrue(actualMessage.contains("Some wrong text"));
        } else {
            // Valid login should pass
            Assert.assertTrue(actualMessage.contains(expectedMessage));
        }

      //  driver.quit();
    }
}