package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepo.CreatingNewLeadPage;
import objectRepo.CreatingNewOrganizationsPage;
import objectRepo.HomePage;
import objectRepo.LeadsPage;
import objectRepo.OrganizationsPage;

public class TC_004  extends BaseClass
{
	
	@Test(groups= {"Regression","Sanity"})
	
	public void ORG_001() throws EncryptedDocumentException, IOException, InterruptedException
	{
		HomePage hp=new HomePage(driver);
		hp.clickOnOrganizationsMenu();
		OrganizationsPage org=new OrganizationsPage(driver);
		org.clickOnCreateNewOrganizationIcon();
		
		String orgName=eUtil.getSingleCellDataFromExcel("Organisations", 1, 1);
		String website=eUtil.getSingleCellDataFromExcel("Organisations", 1, 2);
		String employees=eUtil.getSingleCellDataFromExcel("Organisations", 1, 3);
		int randNum=jUtil.generateRandomNumber(10000);
		CreatingNewOrganizationsPage cnop=new CreatingNewOrganizationsPage(driver);
		cnop.createNewOrganization(orgName+randNum, website, employees);
		Thread.sleep(10000);
				
			
		
	}

}
