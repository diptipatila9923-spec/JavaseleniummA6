package org.automation.genericUtilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import zmq.ZError.IOException;

public class ABC
{
	public static String getWorkbookCellvalue(String sheetName, int rowIndex,int cellIndex)
	{
		File file = new File(EXCEL_PATH);
		FileInputStream fis = null;
		
		Workbook wb = null;
		try
		{
			fis = new FileInputStream(file);
			wb = WorkbookFactory.create(fis);
			
		}
		catch(FileNotFoundException e)
		{
			e.printStackTrace();
			
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
		catch(EncryptedDocumentException e)
		{
			e.printStackTrace();
		}
		String value = wb.getSheet(sheetName).getRow(rowIndex).getCell(cellIndex).toString();
		
		
		
	}

}
