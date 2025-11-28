package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepo.CreatingNewOrganizationsPage;
import objectRepo.HomePage;
import objectRepo.OrganizationsPage;

public class TC_005 extends BaseClass
{



@Test(groups= {"Regression"})

	public void ORG_002() throws EncryptedDocumentException, IOException, InterruptedException
	{
		HomePage hp=new HomePage(driver);
		hp.clickOnOrganizationsMenu();
		OrganizationsPage org=new OrganizationsPage(driver);
		org.clickOnCreateNewOrganizationIcon();
		
		String orgName=eUtil.getSingleCellDataFromExcel("Organisations", 4, 1);
		String website=eUtil.getSingleCellDataFromExcel("Organisations", 4, 2);
		String industry=eUtil.getSingleCellDataFromExcel("Organisations", 4, 3);
		String phone=eUtil.getSingleCellDataFromExcel("Organisations", 4, 4);
		int randNum=jUtil.generateRandomNumber(10000);
		CreatingNewOrganizationsPage cnop=new CreatingNewOrganizationsPage(driver);
		cnop.createNewOrganization(orgName+randNum, website,industry,phone);
		Thread.sleep(10000);
				
			
		
	}
}
