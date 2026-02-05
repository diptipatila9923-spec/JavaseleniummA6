package org.automation.genericUtilities;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

import com.google.common.collect.Table.Cell;


public class FetchingDataFromExcel 
{
	public static void main(String[] args)
	{
		File file = new File("./TestDate/DWS.xlsx");
		FileInputStream fis = new FileInputStream(file);
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sheet = wb.getSheet("Register");
		Row row = sheet.getRow(1);
		Cell cell = row.getCell(3);
		System.out.println(cell.toString());
		
	}

} 
