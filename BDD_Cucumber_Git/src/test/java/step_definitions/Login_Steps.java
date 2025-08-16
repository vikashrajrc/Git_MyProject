/*
 * package step_definitions;
 * 
 * import org.openqa.selenium.By; import org.openqa.selenium.WebDriver; import
 * org.openqa.selenium.chrome.ChromeDriver; import org.testng.Assert;
 * 
 * import io.cucumber.java.en.Given; import io.cucumber.java.en.Then; import
 * io.cucumber.java.en.When;
 * 
 * public class Login_Steps {
 * 
 * static WebDriver driver = new ChromeDriver();
 * 
 * @Given("User is on the saucedemo site") public void
 * user_is_on_the_saucedemo_site() { driver.manage().window().maximize();
 * 
 * driver.get("https://www.saucedemo.com/v1/");
 * 
 * }
 * 
 * @When("User enters valid credentials") public void
 * user_enters_valid_credentials() {
 * driver.findElement(By.id("user-name")).sendKeys("standard_user");
 * driver.findElement(By.id("password")).sendKeys("secret_sauce"); }
 * 
 * @When("User clicks on the login button") public void
 * user_clicks_on_the_login_button() {
 * driver.findElement(By.id("login-button")).click(); }
 * 
 * @Then("User should be logged in the saucedemo app") public void
 * user_should_be_logged_in_the_saucedemo_app() { boolean status =
 * driver.findElement(By.className("product_label")).isDisplayed();
 * Assert.assertTrue(status);
 * 
 * }
 * 
 * @Then("Close the browser") public void Close_the_browser() { driver.quit(); }
 * 
 * }
 */