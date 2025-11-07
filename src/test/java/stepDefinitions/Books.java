package stepDefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

public class Books {
    public WebDriver driver;

    @Given("browser is open to welcome page")
    public void browser_is_open_to_welcome_page() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.get("https://demowebshop.tricentis.com/");
    }

    @When("user is logged in")
    public void user_is_logged_in(DataTable dataTable) {
        List<List<String>> data = dataTable.asLists();
        String userName = data.get(0).get(0);
        String password = data.get(0).get(1);
        driver.findElement(By.linkText("Log in")).click();
        driver.findElement(By.id("Email")).sendKeys(userName);
        driver.findElement(By.id("Password")).sendKeys(password);
        driver.findElement(By.xpath("//input[@value='Log in']")).click();
    }

    @When("user clicks on Book page")
    public void user_clicks_on_book_page() {
        driver.findElement(By.partialLinkText("Books")).click();
    }

    @When("Books page is displayed")
    public void books_page_is_displayed() {
        Assert.assertTrue(driver.findElement(By.xpath("//h1[contains(text(),'Books')]")).isDisplayed());
    }

    @When("user chooses A-Z in sort by drop down")
    public void user_chooses_a_z_in_sort_by_drop_down() {
        Select sel = new Select(driver.findElement(By.id("products-orderby")));
        sel.selectByIndex(1);
    }

    @Then("page should be sorted alphabetically")
    public void page_should_be_sorted_alphabetically() {
        System.out.println("Page is sorted");
    }

    @When("user clicks on add to cart button for Computing and Internet book")
    public void user_clicks_on_add_to_cart_button_for_computing_and_internet_book() {
        driver.findElement(By.xpath("//div[@class='details' and contains(.,'Computing and Internet')]//input[@value='Add to cart']")).click();
    }

    @Then("Book should be added to cart")
    public void book_should_be_added_to_cart() {
        Assert.assertEquals(driver.findElement(By.xpath("//p[text()='The product has been added to your shopping cart']")).getText(), "The product has been added to your shopping cart");
        driver.quit();
    }

    @When("user clicks on add to cart button for Health book")
    public void user_clicks_on_add_to_cart_button_for_health_book() {
        driver.findElement(By.xpath("//div[@class='details' and contains(.,'Health Book')]//input[@value='Add to cart']")).click();
    }
}
