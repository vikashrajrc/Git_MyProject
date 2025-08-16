/*
 * package step_definitions;
 * 
 * import org.openqa.selenium.WebDriver; import
 * org.openqa.selenium.chrome.ChromeDriver; import
 * org.openqa.selenium.chrome.ChromeOptions; import org.testng.Assert;
 * 
 * import io.cucumber.java.en.Given; import io.cucumber.java.en.Then; import
 * io.cucumber.java.en.When; import page_objects.Login_Page_By;
 * 
 * public class Login_Steps2_PageFactory {
 * 
 * // Create a instance of ChromeOptions class ChromeOptions options = new
 * ChromeOptions();
 * 
 * WebDriver driver = new ChromeDriver(options);
 * 
 * Login_Page_By loginPage = new Login_Page_By(driver);
 * 
 * @Given("User is on the saucedemo site") public void
 * user_is_on_the_saucedemo_site() { driver.manage().window().maximize();
 * 
 * driver.get("https://www.saucedemo.com/v1/");
 * 
 * }
 	* 
 * 
 * @When("User enters valid credentials") public void
 * user_enters_valid_credentials() { loginPage.enterUsername("standard_user");
 * loginPage.enterPassword("secret_sauce"); }
 * 
 * 
 * @When("User enters valid credentials {string} and {string}") public void
 * user_enters_valid_credentials_and(String username, String password) {
 * loginPage.enterUsername(username); loginPage.enterPassword(password); }
 * 
 * @When("User clicks on the login button") public void
 * user_clicks_on_the_login_button() { loginPage.clickLogin(); }
 * 
 * @Then("User should be logged in the saucedemo app") public void
 * user_should_be_logged_in_the_saucedemo_app() {
 * 
 * Assert.assertTrue(loginPage.verifySuccessLogin());
 * 
 * }
 * 
 * @Then("Close the browser") public void Close_the_browser() { driver.quit(); }
 * 
 * }
 */
package step_definitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import page_objects.Login_Page2_PageFactory;

public class Login_Steps2_PageFactory {

	ChromeOptions options = new ChromeOptions();
	WebDriver driver = new ChromeDriver(options);

	Login_Page2_PageFactory obj_pagefactory = new Login_Page2_PageFactory(driver);

	@Given("User is on the saucedemo site")
	public void user_is_on_the_saucedemo_site() {
		driver.get("https://www.saucedemo.com/v1/");

	}

	@When("User enters valid credentials {string} and {string}")
	public void user_enters_valid_credentials_and(String user, String pass) {
		obj_pagefactory.enterUsername(user);
		obj_pagefactory.enterPassword(pass);
	}

	@When("User clicks on the login button")
	public void user_clicks_on_the_login_button() {
		obj_pagefactory.clickLoginBtn();
	}

	@Then("User should be logged in the saucedemo app")
	public void user_should_be_logged_in_the_saucedemo_app() {

		Assert.assertTrue(obj_pagefactory.verifyLoginSuccess());
	}

	@Then("Close the browser")
	public void close_the_browser() {
		driver.quit();
	}

}