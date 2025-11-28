package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	//Locating the Webelemnts
	@FindBy(xpath="//input[@name='user_name']")
	private WebElement usernameTextField;
	
	@FindBy(name="user_password")
	private WebElement passwordTextField;
	
	@FindBy(xpath="//input[@type='submit']")
	private WebElement loginBtn;
	
	//Initializing the Webelements
	public LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	//public Getter methods
	
	

	public WebElement getUsernameTextField() {
		return usernameTextField;
	}

	public WebElement getPasswordTextField() {
		return passwordTextField;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}
	
	//Utilizing the webElements
		public void loginToApplication(String UN,String PWD)
		{
			getUsernameTextField().sendKeys(UN);
			getPasswordTextField().sendKeys(PWD);
			getLoginBtn().click();
		}
	
	
}
