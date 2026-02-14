package com.genericUtilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
		
		//this code had issue with reading numeric data from excel 
		//public String toReadDataFromExcelFile(String sheetName,int rowno,int cellno) throws Throwable
		//{
			//FileInputStream fis=new FileInputStream("./src/test/resources/NinzaExcelData.xlsx");
			//Workbook wb=WorkbookFactory.create(fis);
			//String data = wb.getSheet(sheetName).getRow(rowno).getCell(cellno).getStringCellValue();
			//return data;
			
			//DataFormatter formatter = new DataFormatter();
		  //  return formatter.formatCellValue(cellno);
		//}
		
		//this chatgpt helped to convert the numeric and read 
		public String toReadDataFromExcelFile(String sheetName, int rowno, int cellno) throws Throwable {

	        FileInputStream fis = new FileInputStream("./src/test/resources/NinzaExcelData.xlsx");
	        Workbook wb = WorkbookFactory.create(fis);

	        Sheet sh = wb.getSheet(sheetName); //sheet is interface u have to import 
	        Row row = sh.getRow(rowno);
	        Cell cell = row.getCell(cellno);

	        DataFormatter formatter = new DataFormatter();
	        String data = formatter.formatCellValue(cell);

	        wb.close();
	        return data;
	    }
		
		public int toGetRowCount(String sheetName) throws Throwable
		{
			FileInputStream fis=new FileInputStream("./src/test/resources/NinzaExcelData.xlsx");
			Workbook wb=WorkbookFactory.create(fis);
			int rowCount=wb.getSheet(sheetName).getLastRowNum();
			return rowCount;
		}

}

