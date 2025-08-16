
package page_objects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_Page2_PageFactory {

	WebDriver driver;

	/*
	 * public Login_Page2(WebDriver driver) { this.driver = driver; }
	 * 
	 * By txt_username = By.id("user-name"); By txt_password = By.id("password"); By
	 * btn_login = By.id("login-button"); By lbl_appLogo =
	 * By.className("product_label");
	 * 
	 * public void enterUsername(String u) {
	 * 
	 * driver.findElement(txt_username).sendKeys(u); }
	 * 
	 * public void enterPassword(String p) {
	 * driver.findElement(txt_password).sendKeys(p);
	 * 
	 * }
	 * 
	 * public void clickLogin() { driver.findElement(btn_login).click();
	 * 
	 * }
	 * 
	 * public boolean verifySuccessLogin() {
	 * 
	 * return driver.findElement(lbl_appLogo).isDisplayed(); }
	 */

	@FindBy(id = "user-name")
	WebElement txt_username;

	@FindBy(id = "password")
	WebElement txt_password;

	@FindBy(id = "login-button")
	WebElement btn_login;

	@FindBy(className = "product_label")
	WebElement lbl_status;

	public void enterUsername(String u) {
		txt_username.sendKeys(u);
	}

	public void enterPassword(String p) {
		txt_password.sendKeys(p);
	}

	public void clickLoginBtn() {
		btn_login.click();
	}

	public boolean verifyLoginSuccess() {
		return lbl_status.isDisplayed();
	}

	public Login_Page2_PageFactory(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

}
