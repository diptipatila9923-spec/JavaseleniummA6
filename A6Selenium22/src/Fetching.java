import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class Fetching
{
	public static void main(String[] args) throws IOException 
	{
		File file = new File(".\\TestData\\DWS.priperties");
		FileInputStream fis = new FileInputStream(file);
		Properties prop = new Properties();
		prop.load(fis);
		System.out.println("url");
		System.out.println("email");
		System.out.println("password");
		System.out.println("browser");
		
		
		
	}

}
