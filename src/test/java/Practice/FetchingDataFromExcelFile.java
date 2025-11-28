
package Practice;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import genericUtility.ExcelUtility;

public class FetchingDataFromExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
		//FileInputStream fis=new FileInputStream("C:\\Users\\DELL\\Downloads\\Book1.xlsx");
		//Workbook wb=WorkbookFactory.create(fis);
	//	Sheet sh=wb.getSheet("Animal");
	//	Row r=sh.getRow(5);
	//	Cell c=r.getCell(1);
		//String value=c.getStringCellValue();
		//Double value=c.getNumericCellValue();
	//	Boolean value=c.getBooleanCellValue();
	//	System.out.println(value);
		
		ExcelUtility eu=new ExcelUtility();
		String result=eu.getSingleCellDataFromExcel("Animal",0,2);
		String result1=eu.getSingleCellDataFromExcel("Fish",3,1);
		System.out.println(result);
		System.out.println(result1);
		
		
		

	}

}
