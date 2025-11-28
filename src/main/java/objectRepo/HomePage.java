package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.SeleniumUtility;

/**
 * This is a Home Page POM class
 */

public class HomePage {

	//Locating the Webelemnts

	@FindBy(xpath="//a[@href=\"index.php?module=Leads&action=index\"]")
	private WebElement leadsMenu;

	@FindBy(xpath="(//a[text()='Organizations'])[1]")
	private WebElement organizationsMenu;

	@FindBy(xpath="//img[@src='themes/softed/images/user.PNG']")
	private WebElement accountsIcon;

	@FindBy(xpath="//a[text()='Sign Out']")
	private WebElement signOutOption;

	//Initializing the Webelements

	public HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

	// public getter methods

	public WebElement getLeadsMenu() {
		return leadsMenu;
	}

	public WebElement getOrganizationsMenu() {
		return organizationsMenu;
	}

	public WebElement getAccountsIcon() {
		return accountsIcon;
	}

	public WebElement getSignOutOption() {
		return signOutOption;
	}

	//Utilizing the webElements
	public void clickOnLeadsMenu()
	{
		getLeadsMenu().click();
	}
	public void clickOnOrganizationsMenu()
	{
		getOrganizationsMenu().click();
	}
	public void signOutOperation(WebDriver driver)
	{
		SeleniumUtility s=new SeleniumUtility();
		s.mouseHovering(driver, accountsIcon);
		getSignOutOption().click();

	}

}
