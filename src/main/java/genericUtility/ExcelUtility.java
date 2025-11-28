package genericUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;


/**
 * This is an utility class which deals with Excel file
 * @author Reema
 * @version 29-10-2025
 */

public class ExcelUtility
{
	
	/**This is a generic method to fetch data from Excel file
	 * 
	 * @param sheetName
	 * @param rowIndex
	 * @param cellIndex
	 * @return
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */

	public String getSingleCellDataFromExcel(String sheetName,int rowIndex,int cellIndex) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream("C:\\Users\\DELL\\Downloads\\Book1.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Cell c=wb.getSheet(sheetName).getRow(rowIndex).getCell(cellIndex);
		DataFormatter df=new DataFormatter();
		String value=df.formatCellValue(c);
		return value;
		
	}
	public ArrayList getMultipleCellDataFromExcel(String sheetName,int startRowIndex,int startCellIndex) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream(IPathUtility.excelPath);
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet(sheetName);
		int lastRowNo=sh.getLastRowNum();
		//System.out.println(lastRowNo);
		DataFormatter df=new DataFormatter();
		ArrayList<String> al=new ArrayList<String>();
		for(int i=startRowIndex;i<=lastRowNo;i++)
		{
			Row r=sh.getRow(i);
			int lastCellNo=r.getLastCellNum();
			for(int j=startCellIndex;j<=lastCellNo;j++)
			{
			Cell c=r.getCell(j);
			String value=df.formatCellValue(c);
			al.add(value);
			
			}
		
			
		}
		return al;
		
		
	}
	
	/**
	 * This is a generic method to write data to cell
	 * @param sheetName
	 * @param rowIndex
	 * @param cellIndex
	 * @param cellValue
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public void writeDataToExcel(String sheetName,int rowIndex,int cellIndex,String cellValue) throws EncryptedDocumentException, IOException
	{
		
	FileInputStream fis=new FileInputStream(IPathUtility.excelPath);
	Workbook wb=WorkbookFactory.create(fis);
	Cell c=wb.createSheet(sheetName).createRow(rowIndex).createCell(cellIndex);
	c.setCellValue(cellValue);
	FileOutputStream fos=new FileOutputStream("C:\\Users\\DELL\\Downloads\\Book1.xlsx");
	wb.write(fos);
	
	}
	

	
	
}
