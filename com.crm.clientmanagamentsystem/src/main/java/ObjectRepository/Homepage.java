package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	private WebElement Profile;
	
	@FindBy(xpath = "//a[text()='Sign Out']")
	private WebElement signoutlink;
	
	@FindBy(linkText = "Calendar")
	private WebElement calendarlink;
	
	public WebElement getCalendarlink() {
		return calendarlink;
	}
	public WebElement getLeadslink() {
		return leadslink;
	}
	public WebElement getOrganizations() {
		return organizations;
	}
	public WebDriver getContactselement() {
		return contactselement;
	}
	public WebDriver getOpportunitieslink() {
		return Opportunitieslink;
	}
	@FindBy(xpath = "//a[text()='Leads']/parent::td[@class='tabUnSelected']']")
	private WebElement leadslink;
	
	@FindBy(xpath = "//a[text()='Organizations']/parent::td[@class='tabUnSelected']")
	private WebElement organizations;
	
	@FindBy(xpath = "//a[text()='Contacts']")
	private WebDriver contactselement;
	
	@FindBy(xpath = "//a[text()='Opportunities']/parent::td[@class='tabUnSelected']")
	private WebDriver Opportunitieslink;
	
	public Homepage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public WebElement getProfile() {
		return Profile;
	}
	public WebElement getSignoutlink() {
		return signoutlink;
		
	}
	
	}

