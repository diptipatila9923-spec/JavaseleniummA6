package org.automation.dataProvider;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class DataProvider2 {
	
		@DataProvider(name="invalidcreds")
		public String invalidLogincreds()
		{
			FileInputStream fis = new FileInputStream("./TestDate/DWS.xlsx");
			Workbook wb =  WorkbookFactory.create(fis);
			Sheet sheet= wb.getSheet("invalidcreads");
	        int rowCount = sheet .getPhysicalNumberOfRows()-1;
	        System.out.println(rowCount);
	       int cellCount = sheet.getRow(1).getPhysicalNumberOfCells();
	       System.out.println(cellCount);
	      String [] []data = new String [rowCount] [cellCount];
	      
	      for(int i = 1;i<rowCount; i++)
	      {
	    	  for(int j=0;j<cellCount;j++)
	    	  {
	    		  creds [i-1][j] =sheet.getRow(i).getCell(j).toString();
	    	  }
	      }
	      returns creds;
		}
		public void invalidLogin(String email,String password)
}
