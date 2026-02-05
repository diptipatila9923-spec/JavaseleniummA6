import java.sql.Driver;

import org.automation.genericUtilities.Flib;

public class TC_BuyProduct {

	
	
	
	
	
	
	
	
	
	
	
	
	
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	String city =Flib.getworkbookCellValue("buyProductCreds",1,0);
	String address1 = Flib.getworkbookCellValue("buyProductCreds",1,1);
	String pincode =Flib.getworkbookCellValue("buyProductCreds",1,2);
	String contact = Flib.getworkbookCellValue("buyProductCreds",1,3);
	
	
	int rn = Flib.generateRandomNo();
	
	System.out.println(pincode);
	
	
	new CheckoutPage cop = new CheckoutPage(Driver);
	cop.buyProduct(city, address1, pincode);
	
}









public void buyProduct(String city,String address1,String pincode,String phoneNo)
{
	selectUtility su = new SelectUtility();
	try
	{
		if(billingAddressNewAddressDD.isDisplayed())
		{
			su.selectByVisibleTextMethod(billingAddressNewAddressDD,"New Address");
		}
	}
	catch(Exception e)
	{
		sy.selectByVisibleTextMethod(billingAddressCountryDD,"India");
	}
	}