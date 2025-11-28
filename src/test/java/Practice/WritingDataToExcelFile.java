package Practice;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import genericUtility.ExcelUtility;

public class WritingDataToExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
  		// TODO Auto-generated method stub
		//FileInputStream fis=new FileInputStream("C:\\Users\\DELL\\Downloads\\Book1.xlsx");
		//Workbook wb=WorkbookFactory.create(fis);
		//try
		//{
		//Cell c=wb.createSheet("Trees1").createRow(2).createCell(4);
		//c.setCellValue("Dragon Fly");
	//	}
		//catch(Exception e)
		//{
			//Cell c=wb.createSheet("Trees1").createRow(2).createCell(4);
		//}
		//FileOutputStream fos=new FileOutputStream("C:\\Users\\DELL\\Downloads\\Book1.xlsx");
		//wb.write(fos);
		
				
		ExcelUtility eu=new ExcelUtility();
		eu.writeDataToExcel("choclate",1,2,"KitKat");

	}

}
