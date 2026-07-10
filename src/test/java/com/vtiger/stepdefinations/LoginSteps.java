package com.vtiger.stepdefinations;

import com.vtiger.pages.HomePage;
import com.vtiger.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class LoginSteps {
    public WebDriver driver;
    public LoginPage lp;
    public HomePage hp;
    @Given("user should be on login page")
    public void user_should_be_on_login_page() {
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("http://localhost:100/index.php");
        lp =new LoginPage(driver);
        hp= new HomePage(driver);


    }
    @When("user enters valid credentials and click on login button")
    public void user_enters_valid_credentials_and_click_on_login_button()
    {
        lp.login("admin","admin");

    }
    @Then("user should be navigated to home page")
    public void user_should_be_navigated_to_home_page()
    {
        hp.VerifyHome();

    }
    @Then("user can see the logout link on home page")
    public void user_can_see_the_logout_link_on_home_page()
    {
        hp.VerifyLogout();
    }

    @When("user enters invalid credentials and click on login button")
    public void user_enters_invalid_credentials_and_click_on_login_button()
    {
        lp.login("admin121","admin4564");
    }
    @Then("user should be login page")
    public void user_should_be_login_page() {
        lp.verifyLogin();

    }
    @Then("user can see the error message")
    public void user_can_see_the_error_message() {
        lp.VerifyErrorMsg();
    }
}
