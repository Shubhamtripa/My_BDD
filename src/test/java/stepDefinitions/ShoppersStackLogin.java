package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;

public class ShoppersStackLogin {
    public WebDriver driver;


    @Given("Browser is open and URL navigated")
    public void browser_is_open_and_url_navigated() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.get("https://shoppersstack.com/");
    }

    @Given("Login page will be displayed")
    public void login_page_will_be_displayed() {
        driver.findElement(By.id("loginBtn")).click();
    }
    @Given("Shopper Login is displayed")
    public void shopper_login_is_displayed() {
        Assert.assertTrue(driver.findElement(By.xpath("//strong[text()='Shopper']")).isDisplayed());
    }
    @When("User enters {string} and {string}")
    public void user_enters_and(String userName, String password) {
        driver.findElement(By.id("Email")).sendKeys(userName);
        driver.findElement(By.id("Password")).sendKeys(password);
    }
    @When("clicks on login button")
    public void clicks_on_login_button() {
        driver.findElement(By.id("Login")).click();
    }
    @Then("Shopper should be successfully logged in")
    public void shopper_should_be_successfully_logged_in() {
        Assert.assertTrue(driver.findElement(By.xpath("//h3[text()='Hello, ']")).isDisplayed());
    }
    @Then("browser must be close")
    public void browser_must_be_close() {
        driver.quit();
    }
    @Given("Merchant Login is displayed")
    public void merchant_login_is_displayed() {
        driver.findElement(By.xpath("//button[text()='Merchant Login']")).click();
        Assert.assertTrue(driver.findElement(By.xpath("//strong[text()='Merchant']")).isDisplayed());
    }
    @Then("Merchant should be successfully logged in")
    public void merchant_should_be_successfully_logged_in() {
        System.out.println("Merchant");
    }
    @Given("Admin Login is displayed")
    public void admin_login_is_displayed() {
        driver.findElement(By.xpath("//button[text()='Admin Login']")).click();
        Assert.assertTrue(driver.findElement(By.xpath("//strong[text()='Admin']")).isDisplayed());
    }
    @Then("Admin should be successfully logged in")
    public void admin_should_be_successfully_logged_in() {
        Assert.assertTrue(driver.findElement(By.xpath("//button[text()='Approved Merchant']")).isDisplayed());
    }
}
