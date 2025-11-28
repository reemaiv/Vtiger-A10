package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.SeleniumUtility;

public class CreatingNewOrganizationsPage {
	
	@FindBy(xpath="//input[@name='accountname']")
	private WebElement organizationNameTextfield;
	
	@FindBy(xpath="//input[@name='website']")
	private WebElement websiteTextfield;
	
	@FindBy(xpath="//input[@name='employees']")
	private WebElement employeesTextfield;
	
	@FindBy(xpath="//select[@name='industry']")
	private WebElement industryDropdown;
	
	@FindBy(xpath="//input[@name='phone']")
	private WebElement phoneTextfield;;
	
	@FindBy(xpath="//input[@name='email1']")
	private WebElement emailTextfield;
	
	@FindBy(xpath="//input[@name='ship_city']")
	private WebElement shippingCityTextfield;
	
	@FindBy(xpath="//input[@name='ship_state']")
	private WebElement shippingStateTextfield;
	
	@FindBy(xpath="//input[@name='ship_country']")
	private WebElement shippingCountryTextfield;
	
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
	private WebElement saveButton;
	
	
	

	public CreatingNewOrganizationsPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}




	public WebElement getOrganizationNameTextfield() {
		return organizationNameTextfield;
	}




	public WebElement getWebsiteTextfield() {
		return websiteTextfield;
	}




	public WebElement getEmployeesTextfield() {
		return employeesTextfield;
	}




	public WebElement getIndustryDropdown() {
		return industryDropdown;
	}




	public WebElement getPhoneTextfield() {
		return phoneTextfield;
	}




	public WebElement getEmailTextfield() {
		return emailTextfield;
	}




	public WebElement getShippingCityTextfield() {
		return shippingCityTextfield;
	}




	public WebElement getShippingStateTextfield() {
		return shippingStateTextfield;
	}




	public WebElement getShippingCountryTextfield() {
		return shippingCountryTextfield;
	}




	public WebElement getSaveButton() {
		return saveButton;
	}
	
	
	
	public void createNewOrganization(String orgName,String website,String noOfEmplpyees)
	{
		getOrganizationNameTextfield().sendKeys(orgName);
		getWebsiteTextfield().sendKeys(website);
		getEmployeesTextfield().sendKeys(noOfEmplpyees);
		getSaveButton().click();
	}

	
	public void createNewOrganization(String orgName,String website,String industry,String phone)
	{
		getOrganizationNameTextfield().sendKeys(orgName);
		getWebsiteTextfield().sendKeys(website);
		SeleniumUtility s=new SeleniumUtility();
	    s.selectoptionByValue(industryDropdown,industry);
		getPhoneTextfield().sendKeys(phone);
		getSaveButton().click();
	}
	
	public void createNewOrganization(String orgName,String website,String phone,String email,String shippingCity,String shippingState,String shippingCountry)
	{
		getOrganizationNameTextfield().sendKeys(orgName);
		getWebsiteTextfield().sendKeys(website);
		getPhoneTextfield().sendKeys(phone);
		getEmailTextfield().sendKeys(email);
		getShippingCityTextfield().sendKeys(shippingCity);
		getShippingStateTextfield().sendKeys(shippingState); 
		getShippingCountryTextfield().sendKeys(shippingCountry);
		getSaveButton().click();
	
	
}

}
