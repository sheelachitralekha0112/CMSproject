package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
//declaration
	@FindBy(name="user_name")
	private WebElement untbx;
	@FindBy(name="user_password")
	private WebElement pwtbx;
	@FindBy(id="submitButton")
	private WebElement lgbtn;
	
	//initialization
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	//utilization
	public WebElement getuntbx() {
		return untbx;
	}
	public WebElement getpwtbx() {
		return pwtbx;
    }
	public WebElement getlgbtn() {
		return lgbtn;
	}
	public void logintoCMS(WebDriver driver ,String username,String password) {
		LoginPage lp = new LoginPage(driver);
		lp.getuntbx().sendKeys(username);
		lp.getpwtbx().sendKeys(password);
		lp.getlgbtn().click();
	}
	
	
}
