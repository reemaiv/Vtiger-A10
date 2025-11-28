package Practice;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import genericUtility.ExcelUtility;

public class FetchingMultipleDataFromExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
		//FileInputStream fis=new FileInputStream("C:\\Users\\DELL\\Downloads\\Book1.xlsx");
		//Workbook wb=WorkbookFactory.create(fis);
		//Sheet sh=wb.getSheet("Insects");
		//int lastRowNo=sh.getLastRowNum();
		//System.out.println(lastRowNo);
		//DataFormatter df=new DataFormatter();
		//for(int i=0;i<=lastRowNo;i++)
		//{
		//	Row r=sh.getRow(i);
		//	int lastCellNo=r.getLastCellNum();
		//	for(int j=0;j<=lastCellNo;j++)
		//	{
		//	Cell c=r.getCell(j);
		//	String value=df.formatCellValue(c);
		//	System.out.print(value+ " ");
			
			//}
			//System.out.println();
			
		//}
		ExcelUtility eu=new ExcelUtility();
		ArrayList<String> result=eu.getMultipleCellDataFromExcel("Insects",1,0);
		for(String r:result)
				
		System.out.println(r+" ");
		
		
		//ArrayList result1=eu.getMultipleCellDataFromExcel("Animal");
		

	}

}
