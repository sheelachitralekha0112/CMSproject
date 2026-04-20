package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.clientmanagamentsystem.genericlibrary.Seleniumutility;

public class OrganizationPage {
	@FindBy(xpath = "//img[@title='Create Organization...']")
	private WebElement plusion;
	
	@FindBy(name = "accountname") 
	private WebElement orgname;

	@FindBy(id = "email1")
	private WebElement email;
	
	@FindBy(name = "industry")
	private WebElement industrydrop;
	
	@FindBy(name = "accounttype")
	private WebElement typedrop;
	
	@FindBy(name = "assigntype")
	private WebElement radiogroup;
	
	@FindBy(name = "bill_street")
    private WebElement billaddress;
	
	@FindBy(name = "ship_street")
	private WebElement shipaddress;
	
	@FindBy(name = "bill_city")
	private WebElement billcity;
	
	@FindBy(id = "ship_city")
	private WebElement shipcity;
	
	@FindBy(id = "bill_state")
	private WebElement billstate;
	
	@FindBy(id = "ship_state")
	private WebElement shipstate;
	
	@FindBy(id = "bill_country")
	private WebElement billcountry;
	
	@FindBy(id = "ship_country")
	private WebElement shipcountry;
	
	@FindBy(name = "description")
	private WebElement desp;
	
	@FindBy(name = "button")
	private WebElement savebtn;
	
	public WebElement getSavebtn() {
		return savebtn;
	}

	public WebElement getPlusion() {
		return plusion;
	}
	

	public WebElement getShipcity() {
		return shipcity;
	}


	public WebElement getOrgname() {
		return orgname;
	}

	public WebElement getEmail() {
		return email;
	}

	public WebElement getIndustrydrop() {
		return industrydrop;
	}

	public WebElement getTypedrop() {
		return typedrop;
	}

	public WebElement getRadiogroup() {
		return radiogroup;
	}

	public WebElement getBilladdress() {
		return billaddress;
	}

	public WebElement getShipaddress() {
		return shipaddress;
	}

	public WebElement getBillcity() {
		return billcity;
	}

	public WebElement getBillstate() {
		return billstate;
	}

	public WebElement getShipstate() {
		return shipstate;
	}

	public WebElement getBillcountry() {
		return billcountry;
	}

	public WebElement getShipcountry() {
		return shipcountry;
	}

	public WebElement getDesp() {
		return desp;
	}

	public OrganizationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
    
	public WebElement getPlusicon() {
		return plusion;
		
	}
	 public void createorganization(WebDriver driver,String orgname,String email,String billaddress,String shipaddress,String billcity, String shipcity,String billcountry, String shipcountry,String billstate,String shipstate, String desp) {
		   OrganizationPage op = new OrganizationPage(driver);
		   op.getOrgname().sendKeys(orgname);
		   op.getEmail().sendKeys(email);
	       op.getBilladdress().sendKeys(billaddress);
	       op.getShipaddress().sendKeys(shipaddress);
	       op.getBillcity().sendKeys(billcity); 
	       op.getShipcity().sendKeys(shipcity);
	       op.getBillstate().sendKeys(billstate);
	       op.getShipstate().sendKeys(shipstate);
	       op.getBillcountry().sendKeys(billcountry);
	       op.getShipcountry().sendKeys(shipcountry);
	       op.getDesp().sendKeys(desp);      
}

	 

	 }
