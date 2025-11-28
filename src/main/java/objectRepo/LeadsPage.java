package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
/**
 * This is a lead page POM class
 */
public class LeadsPage {
	
	//Locating the Webelemnts
	
	
			@FindBy(xpath="//img[@title='Create Lead...']")
			private WebElement createNewLeadIcon;
	
	
	//Initializing the Webelements
	
			public LeadsPage(WebDriver driver)
			{
				PageFactory.initElements(driver, this);
			}

			
	// public getter methods
			
			public WebElement getCreateNewLeadIcon() {
				return createNewLeadIcon;
			}
	
	//Utilizing the webElements
			public void clickOnCreateNewLeadIcon()
			{
				getCreateNewLeadIcon().click();
			}
	
	
	
	

}
