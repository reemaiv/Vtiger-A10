package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepo.CreatingNewOrganizationsPage;
import objectRepo.HomePage;
import objectRepo.OrganizationsPage;

public class TC_006 extends BaseClass
{
	
	@Test(groups= {"Smoke"})
	
	public void ORG_003() throws EncryptedDocumentException, IOException, InterruptedException
	{
		HomePage hp=new HomePage(driver);
		hp.clickOnOrganizationsMenu();
		OrganizationsPage org=new OrganizationsPage(driver);
		org.clickOnCreateNewOrganizationIcon();
		
		String orgName=eUtil.getSingleCellDataFromExcel("Organisations", 7, 1);
		String website=eUtil.getSingleCellDataFromExcel("Organisations", 7, 2);
		String phone=eUtil.getSingleCellDataFromExcel("Organisations", 7, 3);
		String email=eUtil.getSingleCellDataFromExcel("Organisations", 7, 4);
		String shippingCity=eUtil.getSingleCellDataFromExcel("Organisations", 7, 5);
		String shippingState=eUtil.getSingleCellDataFromExcel("Organisations", 7, 6);
		String shippingCountry=eUtil.getSingleCellDataFromExcel("Organisations", 7, 7);
		
		int randNum=jUtil.generateRandomNumber(10000);
		CreatingNewOrganizationsPage cnop=new CreatingNewOrganizationsPage(driver);
		cnop.createNewOrganization(orgName+randNum, website,phone,email,shippingCity,shippingState,shippingCountry);
		Thread.sleep(10000);
				
}
	public void m2()
	{
		System.out.println("hellooooo.....");
	}
}

