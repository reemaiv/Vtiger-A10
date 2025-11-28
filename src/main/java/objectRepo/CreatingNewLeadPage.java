package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.SeleniumUtility;

public class CreatingNewLeadPage {

	@FindBy(xpath="//input[@name='firstname']")
	private WebElement firstNameTextfield;
	
	@FindBy(xpath="//input[@name='lastname']")
	private WebElement lastNameTextfield;
	
	@FindBy(xpath="//input[@name='company']")
	private WebElement companyTextfield;
	
	@FindBy(xpath="//input[@name='designation']")
	private WebElement titleTextfield;
	
	@FindBy(xpath="//select[@name='leadsource']")
	private WebElement leadsourceDropdown;
	
	
	@FindBy(xpath="//input[@name='mobile']")
	private WebElement mobileTextfield;
	
		
	
	@FindBy(xpath="//input[@name='noofemployees']")
	private WebElement noOfEmployeesTextfield;
	
	@FindBy(xpath="//input[@name='city']")
	private WebElement cityTextfield;
	
	@FindBy(xpath="//input[@name='state']")
	private WebElement stateTextfield;
	
	@FindBy(xpath="//input[@name='country']")
	private WebElement countryTextfield;
	
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
	private WebElement saveButton;
	
	
	
	
	public CreatingNewLeadPage (WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}




	public WebElement getFirstNameTextfield() {
		return firstNameTextfield;
	}




	public WebElement getLastNameTextfield() {
		return lastNameTextfield;
	}




	public WebElement getCompanyTextfield() {
		return companyTextfield;
	}




	public WebElement getTitleTextfield() {
		return titleTextfield;
	}




	public WebElement getLeadsourceDropdown() {
		return leadsourceDropdown;
	}




	public WebElement getMobileTextfield() {
		return mobileTextfield;
	}




	public WebElement getNoOfEmployeesTextfield() {
		return noOfEmployeesTextfield;
	}




	public WebElement getCityTextfield() {
		return cityTextfield;
	}




	public WebElement getStateTextfield() {
		return stateTextfield;
	}




	public WebElement getCountryTextfield() {
		return countryTextfield;
	}




	public WebElement getSaveButton() {
		return saveButton;
	}
	
	
	
	public void createNewLead(String fName,String lName,String company)
	{	
		
	    getFirstNameTextfield().sendKeys(fName);
		getLastNameTextfield().sendKeys(lName);
		getCompanyTextfield().sendKeys(company);
		getSaveButton().click();
	}
	
	
	public void createNewLead(String lName,String company,String title,String leadSource,String mobile)
	{
		
	    SeleniumUtility s=new SeleniumUtility();
	    
	    getLastNameTextfield().sendKeys(lName);
		getCompanyTextfield().sendKeys(company);
		getTitleTextfield().sendKeys(title);
		
		s.selectoptionByValue(getLeadsourceDropdown(),leadSource );
		getMobileTextfield().sendKeys(mobile);
		getSaveButton().click();
		
	}
		
	public void createNewLead(String lName,String company,String title,String noOfEmployees,String mobile,String city,String state,String country)
	{
		getLastNameTextfield().sendKeys(lName);
		getCompanyTextfield().sendKeys(company);
		getTitleTextfield().sendKeys(title);
		
		getNoOfEmployeesTextfield().sendKeys(noOfEmployees);
		getMobileTextfield().sendKeys(mobile);
		getCityTextfield().sendKeys(city);
		getStateTextfield().sendKeys(state);
		getCountryTextfield().sendKeys(country);
		getSaveButton().click();
		
		
		
		
	}
	

	
	
	
}
