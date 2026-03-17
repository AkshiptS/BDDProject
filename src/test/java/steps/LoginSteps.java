package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;

public class LoginSteps {

    WebDriver driver;

    @Given("user is on OrangeHRM login page")
    public void user_on_login_page() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Implicit Wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://opensource-demo.orangehrmlive.com/");
    }

    @When("user enters username {string} and password {string}")
    public void enter_credentials(String username, String password) {
        driver.findElement(By.name("username")).sendKeys(username);
        driver.findElement(By.name("password")).sendKeys(password);
    }

    @When("clicks on login button")
    public void click_login() {
        driver.findElement(By.xpath("//button[@type='submit']")).click();
    }

    @Then("user should be navigated to dashboard")
    public void verify_dashboard() {

        String actualText = driver.findElement(By.xpath("//h6[text()='Dashboard']")).getText();

        // Assertion
        Assert.assertEquals("Dashboard", actualText);

        driver.quit();
    }
}