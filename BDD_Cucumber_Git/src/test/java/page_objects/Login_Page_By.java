
package page_objects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Login_Page_By {

	WebDriver driver;

	public Login_Page_By(WebDriver driver) {
		this.driver = driver;
	}

	By txt_username = By.id("user-name");
	By txt_password = By.id("password");
	By btn_login = By.id("login-button");
	By lbl_appLogo = By.className("product_label");

	public void enterUsername(String u) {

		driver.findElement(txt_username).sendKeys(u);
	}

	public void enterPassword(String p) {
		driver.findElement(txt_password).sendKeys(p);

	}

	public void clickLogin() {
		driver.findElement(btn_login).click();

	}

	public boolean verifySuccessLogin() {

		return driver.findElement(lbl_appLogo).isDisplayed();
	}

}
