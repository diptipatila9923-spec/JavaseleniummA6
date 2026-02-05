import java.io.FileInputStream;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class flib {

	
	
	
	
	   
	
}
	public static void getNumericCellValueMethod(String sheetName, int rowno, int cellNo)
	{
		FileInputStream fis = new FileInputStream(EXCEL_PATH);
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sheet = wb.getSheet(sheetName);
		Row row = sheet.getRow(rowNo);
		Cell cell = row.getCell(cellNo);
		double data = cell.getNumericCellValue();
		
		int data1 = (int) data;
		String value = String.valueOf(data);
		return value;
		
		
	}
	public int generateRandomNo()
	{
		Random randon = new Random();
		int rn = random.nextInt(1000, 9999);
		return rn;
		
	}
}

