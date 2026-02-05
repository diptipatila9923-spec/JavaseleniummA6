package org.automation.genericUtilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;
/**
 * The class flib is mainly used to interact with the file and fetch the test data
 * needed for Automating application
 * 
 */

public class Flib 
/**
 * This method accepts the kay and it will fetch the value of the respective key
 * in the given properties file
 * @param key [String]
 */
{
	public static String getPropertyValue(String key)
	{
		File file = new File("./TestDate/DWS.properties");
		FileInputStream fis = null;
		try
		{
			fis = new FileInputStream(file);
			
		}
		catch(FileNotFoundException e)
		{
			e.printStackTrace();
			
		}
		Properties prop = new Properties();
		try
		{
			prop.load(fis);
			
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
		String value = prop.getProperty(key);
		return value;
	}

	public static String getworkbookCellValue(String sheetName) {
		// TODO Auto-generated method stub
		return null;
	}

	public static String geworkbookCellValue(String sheetName, int i, int j) {
		// TODO Auto-generated method stub
		return null;
	}

}
