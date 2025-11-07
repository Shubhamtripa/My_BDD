package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;

public class Search {
    public WebDriver driver;
    public String searchItem;

    @Given("Welcome page is displayed")
    public void welcome_page_is_displayed() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.get("https://demowebshop.tricentis.com/");
    }

    @When("user enters {string} in search text field")
    public void user_enters_in_search_text_field(String searchItem) {
        this.searchItem=searchItem;
        driver.findElement(By.id("small-searchterms")).sendKeys(searchItem, Keys.ENTER);
    }

    @Then("Search results must be displayed")
    public void search_results_must_be_displayed() {
        Assert.assertTrue(driver.findElement(By.id("Q")).getAttribute("value").contains(searchItem));
    }

}
